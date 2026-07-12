package org.example.Dao;

import org.example.Book;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 图书业务逻辑管理器
 * 负责图书业务逻辑的处理，包括数据校验和业务规则控制
 */
public class BookManager {
    /** 图书数据访问对象 */
    private final BookDao bookDao;

    /**
     * 构造函数，注入BookDao实现
     * @param bookDao 图书数据访问对象
     */
    public BookManager(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    /**
     * 添加图书，包含数据校验和唯一性检查
     * @param book 图书对象
     * @return 添加成功的图书对象
     * @throws IllegalArgumentException 若图书对象为空或图书编号为空或重复
     */
    public Book addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("图书对象不能为null");
        }
        if (book.getBookId() == null || book.getBookId().trim().isEmpty()) {
            throw new IllegalArgumentException("图书编号不能为空");
        }
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("书名不能为空");
        }
        return bookDao.addBook(book);
    }

    /**
     * 更新图书，包含数据校验
     * @param book 图书对象
     * @return 更新成功的图书对象
     * @throws IllegalArgumentException 若图书对象为空或图书编号为空
     */
    public Book updateBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("图书对象不能为null");
        }
        if (book.getBookId() == null || book.getBookId().trim().isEmpty()) {
            throw new IllegalArgumentException("图书编号不能为空");
        }
        return bookDao.updateBook(book);
    }

    /**
     * 根据图书编号删除图书
     * @param bookId 图书编号
     * @return 是否删除成功
     */
    public boolean deleteBook(String bookId) {
        return bookDao.deleteBook(bookId);
    }

    /**
     * 根据图书编号查询图书
     * @param bookId 图书编号
     * @return 图书对象（可能为空）
     */
    public Optional<Book> findBookById(String bookId) {
        return bookDao.findBookById(bookId);
    }

    /**
     * 根据书名模糊查询图书
     * @param title 书名关键词
     * @return 匹配的图书列表
     */
    public List<Book> findBooksByTitle(String title) {
        return bookDao.findBooksByTitle(title);
    }

    /**
     * 根据作者模糊查询图书
     * @param author 作者关键词
     * @return 匹配的图书列表
     */
    public List<Book> findBooksByAuthor(String author) {
        return bookDao.findBooksByAuthor(author);
    }

    /**
     * 根据出版年份查询图书
     * @param year 出版年份
     * @return 匹配的图书列表
     */
    public List<Book> findBooksByYear(Integer year) {
        return bookDao.findBooksByYear(year);
    }

    /**
     * 按多条件组合查询图书
     * @param conditions 查询条件Map
     * @return 匹配的图书列表
     */
    public List<Book> queryBooks(Map<String, Object> conditions) {
        return bookDao.queryBooks(conditions);
    }

    /**
     * 获取所有图书
     * @return 所有图书列表
     */
    public List<Book> getAllBooks() {
        return bookDao.getAllBooks();
    }
}