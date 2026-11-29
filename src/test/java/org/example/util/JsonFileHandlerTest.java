package org.example.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.example.Book;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

@DisplayName("JsonFileHandler单元测试")
class JsonFileHandlerTest {

    @TempDir
    File tempDir;

    @Test
    @DisplayName("JF-001: 列表写入后读回内容一致（往返序列化）")
    void writeThenRead_RoundTrip_ReturnsSameList() throws IOException {
        List<Book> books = List.of(
                new Book("B001", "Java编程思想", "Bruce Eckel", 2007, 99.0, "A-1-2"),
                new Book("B002", "红楼梦", "曹雪芹", 2008, 68.0, "B-2-1"));
        String filePath = new File(tempDir, "roundtrip.json").getAbsolutePath();

        JsonFileHandler.writeListToJson(books, filePath);
        List<Book> result = JsonFileHandler.readListFromJson(filePath,
                new TypeToken<List<Book>>() {
                }.getType());

        assertEquals(2, result.size());
        assertEquals("B001", result.get(0).getBookId());
        assertEquals("Java编程思想", result.get(0).getTitle());
        assertEquals("B002", result.get(1).getBookId());
    }

    @Test
    @DisplayName("JF-002: 文件不存在时读取返回空列表")
    void read_FileNotExists_ReturnsEmptyList() throws IOException {
        String filePath = new File(tempDir, "not_exists.json").getAbsolutePath();

        List<Book> result = JsonFileHandler.readListFromJson(filePath,
                new TypeToken<List<Book>>() {
                }.getType());

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("JF-003: 空列表写入后读回为空列表")
    void writeThenRead_EmptyList_ReturnsEmptyList() throws IOException {
        String filePath = new File(tempDir, "empty.json").getAbsolutePath();

        JsonFileHandler.writeListToJson(new ArrayList<>(), filePath);
        List<Book> result = JsonFileHandler.readListFromJson(filePath,
                new TypeToken<List<Book>>() {
                }.getType());

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("JF-004: 文件内容非法JSON时抛出JsonSyntaxException")
    void read_InvalidJson_ThrowsException() throws IOException {
        File file = new File(tempDir, "invalid.json");
        Files.writeString(file.toPath(), "{ not valid json !!");

        assertThrows(JsonSyntaxException.class, () -> JsonFileHandler.readListFromJson(
                file.getAbsolutePath(), new TypeToken<List<Book>>() {
                }.getType()));
    }
}
