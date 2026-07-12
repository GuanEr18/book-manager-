package org.example.Dao;

import org.example.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@DisplayName("BookManager单元测试")
class BookManagerTest {

    @Mock
    private BookDao bookDao;

    private BookManager bookManager;

    private Book validBook;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        bookManager = new BookManager(bookDao);
        validBook = new Book("B001", "Java编程思想", "Bruce Eckel", 2007, 99.0, "A-1-2");
    }

    @Test
    @DisplayName("BM-001: 添加图书时book为null抛出异常")
    void addBook_BookIsNull_ThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.addBook(null);
        });
        
        assertEquals("图书对象不能为null", exception.getMessage());
        verify(bookDao, never()).addBook(any());
    }

    @Test
    @DisplayName("BM-002: 添加图书时bookId为null抛出异常")
    void addBook_BookIdIsNull_ThrowsException() {
        Book book = new Book(null, "书名", "作者", 2007, 99.0, "A-1-2");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.addBook(book);
        });
        
        assertEquals("图书编号不能为空", exception.getMessage());
        verify(bookDao, never()).addBook(any());
    }

    @Test
    @DisplayName("BM-003: 添加图书时bookId为空字符串抛出异常")
    void addBook_BookIdIsEmpty_ThrowsException() {
        Book book = new Book("", "书名", "作者", 2007, 99.0, "A-1-2");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.addBook(book);
        });
        
        assertEquals("图书编号不能为空", exception.getMessage());
        verify(bookDao, never()).addBook(any());
    }

    @Test
    @DisplayName("BM-004: 添加图书时bookId为全空格抛出异常")
    void addBook_BookIdIsBlank_ThrowsException() {
        Book book = new Book("   ", "书名", "作者", 2007, 99.0, "A-1-2");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.addBook(book);
        });
        
        assertEquals("图书编号不能为空", exception.getMessage());
        verify(bookDao, never()).addBook(any());
    }

    @Test
    @DisplayName("BM-005: 添加图书时title为null抛出异常")
    void addBook_TitleIsNull_ThrowsException() {
        Book book = new Book("B001", null, "作者", 2007, 99.0, "A-1-2");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.addBook(book);
        });
        
        assertEquals("书名不能为空", exception.getMessage());
        verify(bookDao, never()).addBook(any());
    }

    @Test
    @DisplayName("BM-006: 添加图书时title为空字符串抛出异常")
    void addBook_TitleIsEmpty_ThrowsException() {
        Book book = new Book("B001", "", "作者", 2007, 99.0, "A-1-2");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.addBook(book);
        });
        
        assertEquals("书名不能为空", exception.getMessage());
        verify(bookDao, never()).addBook(any());
    }

    @Test
    @DisplayName("BM-007: 添加图书时title为全空格抛出异常")
    void addBook_TitleIsBlank_ThrowsException() {
        Book book = new Book("B001", "   ", "作者", 2007, 99.0, "A-1-2");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.addBook(book);
        });
        
        assertEquals("书名不能为空", exception.getMessage());
        verify(bookDao, never()).addBook(any());
    }

    @Test
    @DisplayName("BM-008: 添加图书成功时调用bookDao.addBook")
    void addBook_ValidBook_CallsDaoAddBook() {
        when(bookDao.addBook(any(Book.class))).thenReturn(validBook);
        
        Book result = bookManager.addBook(validBook);
        
        assertNotNull(result);
        assertEquals("B001", result.getBookId());
        verify(bookDao, times(1)).addBook(validBook);
    }

    @Test
    @DisplayName("BM-009: 更新图书时book为null抛出异常")
    void updateBook_BookIsNull_ThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.updateBook(null);
        });
        
        assertEquals("图书对象不能为null", exception.getMessage());
        verify(bookDao, never()).updateBook(any());
    }

    @Test
    @DisplayName("BM-010: 更新图书时bookId为空抛出异常")
    void updateBook_BookIdIsEmpty_ThrowsException() {
        Book book = new Book("", "书名", "作者", 2007, 99.0, "A-1-2");
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            bookManager.updateBook(book);
        });
        
        assertEquals("图书编号不能为空", exception.getMessage());
        verify(bookDao, never()).updateBook(any());
    }

    @Test
    @DisplayName("BM-011: 更新图书成功时调用bookDao.updateBook")
    void updateBook_ValidBook_CallsDaoUpdateBook() {
        when(bookDao.updateBook(any(Book.class))).thenReturn(validBook);
        
        Book result = bookManager.updateBook(validBook);
        
        assertNotNull(result);
        verify(bookDao, times(1)).updateBook(validBook);
    }

    @Test
    @DisplayName("BM-012: 删除图书时调用bookDao.deleteBook")
    void deleteBook_CallsDaoDeleteBook() {
        when(bookDao.deleteBook("B001")).thenReturn(true);
        
        boolean result = bookManager.deleteBook("B001");
        
        assertTrue(result);
        verify(bookDao, times(1)).deleteBook("B001");
    }

    @Test
    @DisplayName("BM-013: 根据ID查询图书时调用bookDao.findBookById")
    void findBookById_CallsDaoFindBookById() {
        when(bookDao.findBookById("B001")).thenReturn(java.util.Optional.of(validBook));
        
        java.util.Optional<Book> result = bookManager.findBookById("B001");
        
        assertTrue(result.isPresent());
        assertEquals("B001", result.get().getBookId());
        verify(bookDao, times(1)).findBookById("B001");
    }

    @Test
    @DisplayName("BM-014: 获取所有图书时调用bookDao.getAllBooks")
    void getAllBooks_CallsDaoGetAllBooks() {
        java.util.List<Book> books = java.util.Arrays.asList(validBook);
        when(bookDao.getAllBooks()).thenReturn(books);
        
        java.util.List<Book> result = bookManager.getAllBooks();
        
        assertEquals(1, result.size());
        verify(bookDao, times(1)).getAllBooks();
    }
}