package org.example.Dao;

import org.example.Book;

import java.util.List;
import java.util.Map;

public interface DataAccess {
    boolean addBook(Book book);
    boolean deleteBook(String bookId);
    boolean updateBook(Book book);
    List<Book> queryBooks(Map<String, Object> conditions);
    List<Book> getAllBooks();
    boolean loadData(String source);
    boolean saveData(String destination);
}