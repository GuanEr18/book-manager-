package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Book实体类单元测试")
class BookTest {

    @Test
    @DisplayName("BK-001: 创建图书对象时字段正确设置")
    void constructor_WithAllFields_FieldsSetCorrectly() {
        Book book = new Book("B001", "Java编程思想", "Bruce Eckel", 2007, 99.0, "A-1-2");
        
        assertEquals("B001", book.getBookId());
        assertEquals("Java编程思想", book.getTitle());
        assertEquals("Bruce Eckel", book.getAuthor());
        assertEquals(2007, book.getPublishYear());
        assertEquals(99.0, book.getPrice(), 0.01);
        assertEquals("A-1-2", book.getLocation());
    }

    @Test
    @DisplayName("BK-002: 无参构造函数创建空对象")
    void constructor_NoArgs_CreatesEmptyObject() {
        Book book = new Book();
        
        assertNull(book.getBookId());
        assertNull(book.getTitle());
        assertNull(book.getAuthor());
        assertNull(book.getPublishYear());
        assertEquals(0.0, book.getPrice(), 0.01);
        assertNull(book.getLocation());
    }

    @Test
    @DisplayName("BK-003: 设置负价格时默认为0")
    void setPrice_NegativePrice_SetsToZero() {
        Book book = new Book();
        book.setPrice(-10.0);
        
        assertEquals(0.0, book.getPrice(), 0.01);
    }

    @Test
    @DisplayName("BK-004: 设置正常价格时正确设置")
    void setPrice_PositivePrice_SetsCorrectly() {
        Book book = new Book();
        book.setPrice(59.9);
        
        assertEquals(59.9, book.getPrice(), 0.01);
    }

    @Test
    @DisplayName("BK-005: 两个图书对象bookId相同则相等")
    void equals_SameBookId_ReturnsTrue() {
        Book book1 = new Book("B001", "书名1", "作者1", 2007, 99.0, "A-1-2");
        Book book2 = new Book("B001", "书名2", "作者2", 2020, 89.0, "B-2-3");
        
        assertEquals(book1, book2);
    }

    @Test
    @DisplayName("BK-006: 两个图书对象bookId不同则不相等")
    void equals_DifferentBookId_ReturnsFalse() {
        Book book1 = new Book("B001", "书名", "作者", 2007, 99.0, "A-1-2");
        Book book2 = new Book("B002", "书名", "作者", 2007, 99.0, "A-1-2");
        
        assertNotEquals(book1, book2);
    }

    @Test
    @DisplayName("BK-007: 图书对象与null比较返回false")
    void equals_NullObject_ReturnsFalse() {
        Book book = new Book("B001", "书名", "作者", 2007, 99.0, "A-1-2");
        
        assertNotEquals(null, book);
    }

    @Test
    @DisplayName("BK-008: 图书对象与自身比较返回true")
    void equals_SameObject_ReturnsTrue() {
        Book book = new Book("B001", "书名", "作者", 2007, 99.0, "A-1-2");
        
        assertEquals(book, book);
    }

    @Test
    @DisplayName("BK-009: 两个图书对象bookId相同则hashCode相同")
    void hashCode_SameBookId_ReturnsSameHashCode() {
        Book book1 = new Book("B001", "书名1", "作者1", 2007, 99.0, "A-1-2");
        Book book2 = new Book("B001", "书名2", "作者2", 2020, 89.0, "B-2-3");
        
        assertEquals(book1.hashCode(), book2.hashCode());
    }

    @Test
    @DisplayName("BK-010: bookId为null时hashCode为0")
    void hashCode_NullBookId_ReturnsZero() {
        Book book = new Book(null, "书名", "作者", 2007, 99.0, "A-1-2");
        
        assertEquals(0, book.hashCode());
    }

    @Test
    @DisplayName("BK-011: 设置和获取字段值正确")
    void gettersAndSetters_WorkCorrectly() {
        Book book = new Book();
        
        book.setBookId("B001");
        book.setTitle("测试书名");
        book.setAuthor("测试作者");
        book.setPublishYear(2024);
        book.setPrice(49.9);
        book.setLocation("C-3-4");
        
        assertEquals("B001", book.getBookId());
        assertEquals("测试书名", book.getTitle());
        assertEquals("测试作者", book.getAuthor());
        assertEquals(2024, book.getPublishYear());
        assertEquals(49.9, book.getPrice(), 0.01);
        assertEquals("C-3-4", book.getLocation());
    }
}