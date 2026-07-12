package org.example.Dao;

import org.example.Book;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("BookDaoJsonImpl单元测试")
class BookDaoJsonImplTest {

    private BookDaoJsonImpl bookDao;
    private String tempFilePath;
    private File tempFile;

    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() throws Exception {
        tempFile = File.createTempFile("test_books", ".json");
        tempFilePath = tempFile.getAbsolutePath();
        
        bookDao = new BookDaoJsonImpl(tempFilePath);
        
        book1 = new Book("B001", "Java编程思想", "Bruce Eckel", 2007, 99.0, "A-1-2");
        book2 = new Book("B002", "Python编程从入门到实践", "Eric Matthes", 2020, 89.0, "B-2-3");
    }

    @AfterEach
    void tearDown() {
        tempFile.delete();
    }

    @Test
    @DisplayName("BD-001: 新建Dao时文件不存在创建空缓存")
    void constructor_FileNotExists_CreatesEmptyCache() {
        assertEquals(0, bookDao.getAllBooks().size());
    }

    @Test
    @DisplayName("BD-002: 添加图书成功")
    void addBook_ValidBook_AddsSuccessfully() {
        Book result = bookDao.addBook(book1);
        
        assertNotNull(result);
        assertEquals("B001", result.getBookId());
        assertEquals(1, bookDao.getAllBooks().size());
    }

    @Test
    @DisplayName("BD-003: 添加图书编号重复抛出异常")
    void addBook_DuplicateBookId_ThrowsException() {
        bookDao.addBook(book1);
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookDao.addBook(book1);
        });
        
        assertTrue(exception.getMessage().contains("图书编号"));
        assertTrue(exception.getMessage().contains("已存在"));
    }

    @Test
    @DisplayName("BD-004: 根据ID查询图书存在")
    void findBookById_BookExists_ReturnsBook() {
        bookDao.addBook(book1);
        
        Optional<Book> result = bookDao.findBookById("B001");
        
        assertTrue(result.isPresent());
        assertEquals("Java编程思想", result.get().getTitle());
    }

    @Test
    @DisplayName("BD-005: 根据ID查询图书不存在返回空")
    void findBookById_BookNotExists_ReturnsEmpty() {
        Optional<Book> result = bookDao.findBookById("B999");
        
        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("BD-006: 删除图书成功")
    void deleteBook_BookExists_ReturnsTrue() {
        bookDao.addBook(book1);
        
        boolean result = bookDao.deleteBook("B001");
        
        assertTrue(result);
        assertEquals(0, bookDao.getAllBooks().size());
    }

    @Test
    @DisplayName("BD-007: 删除图书不存在返回false")
    void deleteBook_BookNotExists_ReturnsFalse() {
        boolean result = bookDao.deleteBook("B999");
        
        assertFalse(result);
    }

    @Test
    @DisplayName("BD-008: 更新图书成功")
    void updateBook_BookExists_UpdatesSuccessfully() {
        bookDao.addBook(book1);
        
        Book updatedBook = new Book("B001", "Java编程思想（第5版）", "Bruce Eckel", 2022, 129.0, "A-1-3");
        Book result = bookDao.updateBook(updatedBook);
        
        assertNotNull(result);
        assertEquals("Java编程思想（第5版）", result.getTitle());
        assertEquals(2022, result.getPublishYear());
        assertEquals(129.0, result.getPrice(), 0.01);
    }

    @Test
    @DisplayName("BD-009: 更新图书不存在抛出异常")
    void updateBook_BookNotExists_ThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookDao.updateBook(book1);
        });
        
        assertTrue(exception.getMessage().contains("未找到"));
    }

    @Test
    @DisplayName("BD-010: 根据书名模糊查询")
    void findBooksByTitle_TitleExists_ReturnsBooks() {
        bookDao.addBook(book1);
        bookDao.addBook(book2);
        
        List<Book> result = bookDao.findBooksByTitle("Java");
        
        assertEquals(1, result.size());
        assertEquals("B001", result.get(0).getBookId());
    }

    @Test
    @DisplayName("BD-011: 根据书名查询不区分大小写")
    void findBooksByTitle_CaseInsensitive_ReturnsBooks() {
        bookDao.addBook(book1);
        
        List<Book> result = bookDao.findBooksByTitle("java");
        
        assertEquals(1, result.size());
    }

    @Test
    @DisplayName("BD-012: 根据作者模糊查询")
    void findBooksByAuthor_AuthorExists_ReturnsBooks() {
        bookDao.addBook(book1);
        bookDao.addBook(book2);
        
        List<Book> result = bookDao.findBooksByAuthor("Bruce");
        
        assertEquals(1, result.size());
        assertEquals("B001", result.get(0).getBookId());
    }

    @Test
    @DisplayName("BD-013: 根据出版年份查询")
    void findBooksByYear_YearExists_ReturnsBooks() {
        bookDao.addBook(book1);
        bookDao.addBook(book2);
        
        List<Book> result = bookDao.findBooksByYear(2007);
        
        assertEquals(1, result.size());
        assertEquals("B001", result.get(0).getBookId());
    }

    @Test
    @DisplayName("BD-014: 多条件组合查询（书名+作者）")
    void queryBooks_MultipleConditions_ReturnsMatchingBooks() {
        bookDao.addBook(book1);
        bookDao.addBook(book2);
        
        Map<String, Object> conditions = Map.of("title", "Java", "author", "Bruce");
        List<Book> result = bookDao.queryBooks(conditions);
        
        assertEquals(1, result.size());
        assertEquals("B001", result.get(0).getBookId());
    }

    @Test
    @DisplayName("BD-015: 查询条件为空返回所有图书")
    void queryBooks_EmptyConditions_ReturnsAllBooks() {
        bookDao.addBook(book1);
        bookDao.addBook(book2);
        
        List<Book> result = bookDao.queryBooks(null);
        
        assertEquals(2, result.size());
    }

    @Test
    @DisplayName("BD-016: 获取所有图书返回副本")
    void getAllBooks_ReturnsCopy() {
        bookDao.addBook(book1);
        
        List<Book> books = bookDao.getAllBooks();
        books.clear();
        
        assertEquals(1, bookDao.getAllBooks().size());
    }

    @Test
    @DisplayName("BD-017: 数据持久化后重新加载仍存在")
    void saveAndLoad_DataPersists() {
        bookDao.addBook(book1);
        
        BookDaoJsonImpl newDao = new BookDaoJsonImpl(tempFilePath);
        List<Book> books = newDao.getAllBooks();
        
        assertEquals(1, books.size());
        assertEquals("B001", books.get(0).getBookId());
    }
}