package org.example.util;

import org.example.Book;

import java.util.ArrayList;
import java.util.List;

/**
 * 图书数据校验器
 * 用于校验图书对象的合法性，确保数据符合业务规则
 */
public class BookValidator {
    /**
     * 校验图书对象，返回所有校验错误信息
     * @param book 图书对象
     * @return 错误信息列表，若为空则表示校验通过
     */
    public List<String> validate(Book book) {
        List<String> errors = new ArrayList<>();
        // 校验图书编号
        if (book.getBookId() == null || book.getBookId().trim().isEmpty()) {
            errors.add("图书编号不能为空");
        }
        // 校验书名
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            errors.add("书名不能为空");
        } else if (book.getTitle().length() > 100) {
            errors.add("书名不能超过100个字符");
        }
        // 校验价格
        if (book.getPrice() < 0) {
            errors.add("价格不能为负数");
        }
        // 校验出版年份（如果不为空）
        if (book.getPublishYear() != null && (book.getPublishYear() < 1000 || book.getPublishYear() > 2100)) {
            errors.add("出版年份必须在1000-2100之间");
        }
        return errors;
    }

    /**
     * 判断图书对象是否有效
     * @param book 图书对象
     * @return 是否有效
     */
    public boolean isValid(Book book) {
        return validate(book).isEmpty();
    }
}