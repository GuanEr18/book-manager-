package org.example.Dao;

import java.util.List;
import java.util.Optional;

import org.example.Book;

/**
 * 图书数据访问接口，定义图书数据的CRUD操作
 * 提供添加、删除、更新、查询等数据访问方法
 */
public interface BookDao {
    /**
     * 添加图书
     * @param book 图书对象
     * @return 添加成功的图书对象
     * @throws IllegalArgumentException 若图书编号已存在
     */
    Book addBook(Book book);

    /**
     * 更新图书
     * @param book 包含更新信息的图书对象
     * @return 更新成功的图书对象
     * @throws IllegalArgumentException 若未找到指定图书
     */
    Book updateBook(Book book);

    /**
     * 根据图书编号删除图书
     * @param bookId 图书编号
     * @return 是否删除成功
     */
    boolean deleteBook(String bookId);

    /**
     * 根据图书编号查询图书
     * @param id 图书编号
     * @return 图书对象（可能为空）
     */
    Optional<Book> findBookById(String id);

    /**
     * 根据书名模糊查询图书
     * @param title 书名关键词
     * @return 匹配的图书列表
     */
    List<Book> findBooksByTitle(String title);

    /**
     * 根据作者模糊查询图书
     * @param author 作者关键词
     * @return 匹配的图书列表
     */
    List<Book> findBooksByAuthor(String author);

    /**
     * 根据出版年份查询图书
     * @param year 出版年份
     * @return 匹配的图书列表
     */
    List<Book> findBooksByYear(Integer year);

    /**
     * 按多条件查询图书
     * @param conditions 查询条件Map，key为字段名，value为查询值
     * @return 匹配的图书列表
     */
    List<Book> queryBooks(java.util.Map<String, Object> conditions);

    /**
     * 获取所有图书
     * @return 所有图书列表
     */
    List<Book> getAllBooks();

    /**
     * 从文件加载数据
     * @param source 文件路径
     * @return 是否加载成功
     */
    boolean loadData(String source);

    /**
     * 保存数据到文件
     * @param destination 文件路径
     * @return 是否保存成功
     */
    boolean saveData(String destination);
}