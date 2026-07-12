package org.example.util;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * JSON文件处理工具类
 * 提供泛型方法用于将对象列表序列化到JSON文件或从JSON文件反序列化
 */
public class JsonFileHandler {
    /** Gson实例，配置为格式化输出 */
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * 将任意对象列表写入指定路径的JSON文件
     * 
     * @param list     对象列表
     * @param filePath 文件路径
     * @throws IOException 文件写入异常
     */
    public static <T> void writeListToJson(List<T> list, String filePath) throws IOException {
        String json = gson.toJson(list);
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(json);
        }
    }

    /**
     * 从指定路径读取JSON文件并转换为对象列表
     * 
     * @param filePath 文件路径
     * @param type     泛型类型（使用TypeToken获取）
     * @return 对象列表，若文件不存在则返回空列表
     * @throws IOException 文件读取异常
     */
    public static <T> List<T> readListFromJson(String filePath, Type type) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (FileReader reader = new FileReader(file)) {
            List<T> list = gson.fromJson(reader, type);
            return list == null ? new ArrayList<>() : list;
        }
    }
}