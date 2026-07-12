package org.example;

/**
 * 图书实体类，用于表示图书的基本信息
 * 包含图书编号、书名、作者、出版年份、价格、存放位置等属性
 */
public class Book {
    /** 图书编号，主键，非空，唯一 */
    private String bookId;
    /** 书名，非空，最大长度100 */
    private String title;
    /** 作者，可空 */
    private String author;
    /** 出版年份，可空 */
    private Integer publishYear;
    /** 价格（元），≥0，默认0.0 */
    private double price = 0.0;
    /** 存放位置（书架号），可空 */
    private String location;

    /**
     * 无参构造函数，用于JSON反序列化
     */
    public Book() {
    }

    /**
     * 带参构造函数，用于创建图书对象
     * @param bookId 图书编号
     * @param title 书名
     * @param author 作者
     * @param publishYear 出版年份
     * @param price 价格
     * @param location 存放位置
     */
    public Book(String bookId, String title, String author, Integer publishYear, double price, String location) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
        this.price = price >= 0 ? price : 0.0;
        this.location = location;
    }

    /**
     * 获取图书编号
     * @return 图书编号
     */
    public String getBookId() {
        return bookId;
    }

    /**
     * 设置图书编号
     * @param bookId 图书编号
     */
    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    /**
     * 获取书名
     * @return 书名
     */
    public String getTitle() {
        return title;
    }

    /**
     * 设置书名
     * @param title 书名
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * 获取作者
     * @return 作者
     */
    public String getAuthor() {
        return author;
    }

    /**
     * 设置作者
     * @param author 作者
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * 获取出版年份
     * @return 出版年份
     */
    public Integer getPublishYear() {
        return publishYear;
    }

    /**
     * 设置出版年份
     * @param publishYear 出版年份
     */
    public void setPublishYear(Integer publishYear) {
        this.publishYear = publishYear;
    }

    /**
     * 获取价格
     * @return 价格
     */
    public double getPrice() {
        return price;
    }

    /**
     * 设置价格，若小于0则默认为0.0
     * @param price 价格
     */
    public void setPrice(double price) {
        this.price = price >= 0 ? price : 0.0;
    }

    /**
     * 获取存放位置
     * @return 存放位置
     */
    public String getLocation() {
        return location;
    }

    /**
     * 设置存放位置
     * @param location 存放位置
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * 判断两个图书对象是否相等，基于图书编号比较
     * @param o 比较对象
     * @return 是否相等
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Book book = (Book) o;
        return bookId != null && bookId.equals(book.bookId);
    }

    /**
     * 获取图书对象的哈希码，基于图书编号计算
     * @return 哈希码
     */
    @Override
    public int hashCode() {
        return bookId != null ? bookId.hashCode() : 0;
    }
}