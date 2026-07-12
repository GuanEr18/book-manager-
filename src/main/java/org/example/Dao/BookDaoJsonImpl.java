package org.example.Dao;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.example.Book;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

/**
 * BookDao接口的JSON文件实现类
 * 使用Gson库将图书数据序列化到JSON文件，或从JSON文件反序列化
 */
public class BookDaoJsonImpl implements BookDao {
    /** 默认数据文件路径 */
    private static final String DEFAULT_FILE_PATH = "data/books.json";
    /** List<Book>的泛型类型，用于Gson反序列化 */
    private static final Type BOOK_LIST_TYPE = new TypeToken<List<Book>>() {
    }.getType();
    /** Gson实例，配置为格式化输出 */
    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();
    /** 当前数据文件路径 */
    private String filePath = DEFAULT_FILE_PATH;
    /** 内存缓存的图书列表 */
    private List<Book> bookCache = new ArrayList<>();

    /**
     * 默认构造函数，使用默认文件路径初始化
     */
    public BookDaoJsonImpl() {
        loadData(DEFAULT_FILE_PATH);
    }

    /**
     * 带文件路径的构造函数
     * @param filePath 数据文件路径
     */
    public BookDaoJsonImpl(String filePath) {
        this.filePath = filePath;
        loadData(filePath);
    }

    /**
     * 从指定文件加载数据到内存缓存
     * @param source 文件路径
     * @return 是否加载成功
     */
    @Override
    public boolean loadData(String source) {
        this.filePath = source;
        File file = new File(source);
        // 文件不存在时返回空列表
        if (!file.exists()) {
            bookCache = new ArrayList<>();
            return true;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            List<Book> books = gson.fromJson(reader, BOOK_LIST_TYPE);
            bookCache = books == null ? new ArrayList<>() : books;
            return true;
        } catch (IOException e) {
            bookCache = new ArrayList<>();
            return false;
        }
    }

    /**
     * 将内存缓存的数据保存到指定文件
     * @param destination 文件路径
     * @return 是否保存成功
     */
    @Override
    public boolean saveData(String destination) {
        File file = new File(destination);
        // 确保父目录存在
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            gson.toJson(bookCache, writer);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * 添加图书，先检查编号唯一性
     * @param book 图书对象
     * @return 添加成功的图书对象
     * @throws IllegalArgumentException 若图书编号已存在
     */
    @Override
    public Book addBook(Book book) {
        if (findBookById(book.getBookId()).isPresent()) {
            throw new IllegalArgumentException("图书编号 " + book.getBookId() + " 已存在");
        }
        bookCache.add(book);
        saveData(filePath);
        return book;
    }

    /**
     * 根据图书编号删除图书
     * @param bookId 图书编号
     * @return 是否删除成功
     */
    @Override
    public boolean deleteBook(String bookId) {
        boolean removed = bookCache.removeIf(book -> bookId.equals(book.getBookId()));
        if (removed) {
            saveData(filePath);
        }
        return removed;
    }

    /**
     * 更新图书信息
     * @param book 包含更新信息的图书对象
     * @return 更新成功的图书对象
     * @throws IllegalArgumentException 若未找到指定图书
     */
    @Override
    public Book updateBook(Book book) {
        Optional<Book> existing = findBookById(book.getBookId());
        if (!existing.isPresent()) {
            throw new IllegalArgumentException("未找到图书编号为 " + book.getBookId() + " 的图书");
        }
        int index = bookCache.indexOf(existing.get());
        bookCache.set(index, book);
        saveData(filePath);
        return book;
    }

    /**
     * 根据图书编号查询图书
     * @param id 图书编号
     * @return 图书对象（可能为空）
     */
    @Override
    public Optional<Book> findBookById(String id) {
        return bookCache.stream()
                .filter(book -> id.equals(book.getBookId()))
                .findFirst();
    }

    /**
     * 根据书名模糊查询图书（不区分大小写）
     * @param title 书名关键词
     * @return 匹配的图书列表
     */
    @Override
    public List<Book> findBooksByTitle(String title) {
        if (title == null || title.isEmpty()) {
            return new ArrayList<>();
        }
        String lowerTitle = title.toLowerCase();
        return bookCache.stream()
                .filter(book -> book.getTitle() != null && book.getTitle().toLowerCase().contains(lowerTitle))
                .toList();
    }

    /**
     * 根据作者模糊查询图书（不区分大小写）
     * @param author 作者关键词
     * @return 匹配的图书列表
     */
    @Override
    public List<Book> findBooksByAuthor(String author) {
        if (author == null || author.isEmpty()) {
            return new ArrayList<>();
        }
        String lowerAuthor = author.toLowerCase();
        return bookCache.stream()
                .filter(book -> book.getAuthor() != null && book.getAuthor().toLowerCase().contains(lowerAuthor))
                .toList();
    }

    /**
     * 根据出版年份查询图书
     * @param year 出版年份
     * @return 匹配的图书列表
     */
    @Override
    public List<Book> findBooksByYear(Integer year) {
        if (year == null) {
            return new ArrayList<>();
        }
        return bookCache.stream()
            .filter(book -> year.equals(book.getPublishYear()))
            .toList();
    }

    /**
     * 按多条件组合查询图书（支持模糊匹配）
     * @param conditions 查询条件Map，支持的key：bookId, title, author, publishYear
     * @return 匹配的图书列表
     */
    @Override
    public List<Book> queryBooks(Map<String, Object> conditions) {
        if (conditions == null || conditions.isEmpty()) {
            return getAllBooks();
        }
        return bookCache.stream()
            .filter(book -> {
                for (Map.Entry<String, Object> entry : conditions.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null)
                        continue;
                    String lowerValue = value.toString().toLowerCase();
                    boolean match = switch (key.toLowerCase()) {
                        case "bookid", "id" ->
                            book.getBookId() != null && book.getBookId().toLowerCase().contains(lowerValue);
                        case "title" -> book.getTitle() != null && book.getTitle().toLowerCase().contains(lowerValue);
                        case "author" ->
                            book.getAuthor() != null && book.getAuthor().toLowerCase().contains(lowerValue);
                        case "publishyear", "year" ->
                            book.getPublishYear() != null && book.getPublishYear().toString().contains(lowerValue);
                        default -> true;
                    };
                    if (!match) return false;
                }
                return true;
            })
            .toList();//收集后的书进入list
    }

    /**
     * 获取所有图书的副本
     * @return 所有图书列表
     */
    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(bookCache);
    }
}