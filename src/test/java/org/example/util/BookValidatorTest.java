package org.example.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.example.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("BookValidator单元测试")
class BookValidatorTest {

    private BookValidator validator;

    @BeforeEach
    void setUp() {
        validator = new BookValidator();
    }

    @Test
    @DisplayName("BV-001: bookId为null时校验失败")
    void validate_BookIdIsNull_ShouldReturnError() {
        Book book = new Book(null, "书名", "作者", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("图书编号不能为空"));
    }

    @Test
    @DisplayName("BV-002: bookId为空字符串时校验失败")
    void validate_BookIdIsEmpty_ShouldReturnError() {
        Book book = new Book("", "书名", "作者", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("图书编号不能为空"));
    }

    @Test
    @DisplayName("BV-003: bookId为全空格时校验失败")
    void validate_BookIdIsBlank_ShouldReturnError() {
        Book book = new Book("   ", "书名", "作者", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("图书编号不能为空"));
    }

    @Test
    @DisplayName("BV-004: title为null时校验失败")
    void validate_TitleIsNull_ShouldReturnError() {
        Book book = new Book("B001", null, "作者", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("书名不能为空"));
    }

    @Test
    @DisplayName("BV-005: title为空字符串时校验失败")
    void validate_TitleIsEmpty_ShouldReturnError() {
        Book book = new Book("B001", "", "作者", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("书名不能为空"));
    }

    @Test
    @DisplayName("BV-006: title为全空格时校验失败")
    void validate_TitleIsBlank_ShouldReturnError() {
        Book book = new Book("B001", "   ", "作者", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("书名不能为空"));
    }

    @Test
    @DisplayName("BV-007: title长度超过100时校验失败")
    void validate_TitleExceedsMaxLength_ShouldReturnError() {
        String longTitle = "A".repeat(101);
        Book book = new Book("B001", longTitle, "作者", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("书名不能超过100个字符"));
    }

    // @Test
    // @DisplayName("BV-008: price为负数时校验失败")
    // void validate_PriceIsNegative_ShouldReturnError() {
    //     Book book = new Book("B001", "书名", "作者", 2007, -1.0, "A-1-2");

    //     List<String> errors = validator.validate(book);

    //     assertEquals(1, errors.size());
    //     assertTrue(errors.contains("价格不能为负数"));
    // }

    @Test
    @DisplayName("BV-009: publishYear小于1000时校验失败")
    void validate_PublishYearBelowMin_ShouldReturnError() {
        Book book = new Book("B001", "书名", "作者", 999, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("出版年份必须在1000-2100之间"));
    }

    @Test
    @DisplayName("BV-010: publishYear大于2100时校验失败")
    void validate_PublishYearAboveMax_ShouldReturnError() {
        Book book = new Book("B001", "书名", "作者", 2101, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(1, errors.size());
        assertTrue(errors.contains("出版年份必须在1000-2100之间"));
    }

    @Test
    @DisplayName("BV-011: publishYear为null时校验通过")
    void validate_PublishYearIsNull_ShouldPass() {
        Book book = new Book("B001", "书名", "作者", null, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertTrue(errors.isEmpty());
    }

    @Test
    @DisplayName("BV-012: 所有字段都有效时校验通过")
    void validate_AllFieldsValid_ShouldPass() {
        Book book = new Book("B001", "Java编程思想", "Bruce Eckel", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertTrue(errors.isEmpty());
    }

    @Test
    @DisplayName("BV-013: 多个字段同时为空时校验失败")
    void validate_MultipleFieldsEmpty_ShouldReturnMultipleErrors() {
        Book book = new Book(null, null, "作者", 2007, 99.0, "A-1-2");

        List<String> errors = validator.validate(book);

        assertEquals(2, errors.size());
        assertTrue(errors.contains("图书编号不能为空"));
        assertTrue(errors.contains("书名不能为空"));
    }

    @Test
    @DisplayName("BV-014: isValid方法正确判断有效性")
    void isValid_ValidBook_ShouldReturnTrue() {
        Book validBook = new Book("B001", "书名", "作者", 2007, 99.0, "A-1-2");
        Book invalidBook = new Book(null, "书名", "作者", 2007, 99.0, "A-1-2");

        assertTrue(validator.isValid(validBook));
        assertFalse(validator.isValid(invalidBook));
    }
}