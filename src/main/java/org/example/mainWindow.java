package org.example;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import org.example.Dao.BookDaoJsonImpl;
import org.example.Dao.BookManager;

/**
 * 图书管理系统主窗口
 * 提供图书的增删改查操作界面，包含表格展示和表单编辑功能
 */
public class mainWindow extends JFrame {
    /** 图书业务管理器 */
    private BookManager bookManager;
    /** 表格数据模型 */
    private DefaultTableModel tableModel;
    /** 表格组件 */
    private JTable booktable;
    /** 搜索类型下拉框 */
    private JComboBox<String> searchtypecombo;
    /** 搜索输入框 */
    private JTextField searchfield;
    /** 图书编号输入框 */
    private JTextField txtbookid;
    /** 书名输入框 */
    private JTextField txttitle;
    /** 作者输入框 */
    private JTextField txtauthor;
    /** 出版年份输入框 */
    private JTextField txtpublishyear;
    /** 价格输入框 */
    private JTextField txtprice;
    /** 存放位置输入框 */
    private JTextField txtlocation;

    /**
     * 主窗口构造函数
     * 初始化界面和数据
     */
    public mainWindow() {
        bookManager = new BookManager(new BookDaoJsonImpl());
        initUI();
    }

    /**
     * 初始化用户界面
     */
    private void initUI() {
        setTitle("图书管理系统");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createSearchPanel(), BorderLayout.NORTH);
        add(createTabbedPane(), BorderLayout.CENTER);

        refreshTable();
    }

    /**
     * 创建搜索面板
     * 
     * @return 搜索面板
     */
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        panel.setBackground(new Color(240, 245, 255));

        searchtypecombo = new JComboBox<>(new String[] { "书名", "作者", "图书编号", "出版年份" });
        searchtypecombo.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        searchtypecombo.setPreferredSize(new Dimension(120, 40));

        searchfield = new JTextField();
        searchfield.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        searchfield.setPreferredSize(new Dimension(400, 40));
        searchfield.setToolTipText("请输入搜索关键词");

        JButton searchBtn = new JButton("搜索");
        searchBtn.setFont(new Font("微软雅黑", Font.BOLD, 16));
        searchBtn.setPreferredSize(new Dimension(100, 40));
        searchBtn.setBackground(new Color(59, 130, 246));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setBorderPainted(false);
        searchBtn.setFocusPainted(false);

        JButton resetBtn = new JButton("重置");
        resetBtn.setFont(new Font("微软雅黑", Font.BOLD, 16));
        resetBtn.setPreferredSize(new Dimension(100, 40));
        resetBtn.setBackground(new Color(107, 114, 128));
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setBorderPainted(false);
        resetBtn.setFocusPainted(false);

        searchBtn.addActionListener(e -> performSearch());
        resetBtn.addActionListener(e -> resetSearch());

        panel.add(searchtypecombo);
        panel.add(searchfield);
        panel.add(searchBtn);
        panel.add(resetBtn);

        return panel;
    }

    /**
     * 创建选项卡面板
     * 
     * @return 选项卡面板
     */
    private JTabbedPane createTabbedPane() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("微软雅黑", Font.BOLD, 14));

        tabbedPane.addTab("图书列表", createBookListPanel());
        tabbedPane.addTab("添加/编辑", createFormPanel());

        return tabbedPane;
    }

    /**
     * 创建图书列表面板
     * 
     * @return 图书列表面板
     */
    private JPanel createBookListPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columnNames = { "图书编号", "书名", "作者", "出版年份", "价格", "存放位置" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        booktable = new JTable(tableModel);
        booktable.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        booktable.setRowHeight(30);
        booktable.getTableHeader().setFont(new Font("微软雅黑", Font.BOLD, 14));
        booktable.getTableHeader().setBackground(new Color(59, 130, 246));
        booktable.getTableHeader().setForeground(Color.WHITE);

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        booktable.setRowSorter(sorter);

        booktable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int viewRow = booktable.getSelectedRow();
                    if (viewRow >= 0) {
                        // 表格排序后视图行与模型行不一致，需转换后再取数据
                        loadBookToForm(booktable.convertRowIndexToModel(viewRow));
                        JTabbedPane tabbedPane = (JTabbedPane) getContentPane().getComponent(1);
                        tabbedPane.setSelectedIndex(1);
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(booktable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton deleteBtn = new JButton("删除选中");
        deleteBtn.setFont(new Font("微软雅黑", Font.BOLD, 14));
        deleteBtn.setPreferredSize(new Dimension(120, 35));
        deleteBtn.setBackground(new Color(239, 68, 68));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setBorderPainted(false);

        // JButton exportBtn = new JButton("导出数据");
        // exportBtn.setFont(new Font("微软雅黑", Font.BOLD, 14));
        // exportBtn.setPreferredSize(new Dimension(120, 35));
        // exportBtn.setBackground(new Color(34, 197, 94));
        // exportBtn.setForeground(Color.WHITE);
        // exportBtn.setBorderPainted(false);

        deleteBtn.addActionListener(e -> deleteSelectedBook());
        // exportBtn.addActionListener(e -> exportData());

        buttonPanel.add(deleteBtn);
        // buttonPanel.add(exportBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * 创建表单面板
     * 
     * @return 表单面板
     */
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("图书编号："), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtbookid = new JTextField();
        txtbookid.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        txtbookid.setPreferredSize(new Dimension(300, 35));
        panel.add(txtbookid, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("书名："), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txttitle = new JTextField();
        txttitle.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        txttitle.setPreferredSize(new Dimension(300, 35));
        panel.add(txttitle, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("作者："), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtauthor = new JTextField();
        txtauthor.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        txtauthor.setPreferredSize(new Dimension(300, 35));
        panel.add(txtauthor, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("出版年份："), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtpublishyear = new JTextField();
        txtpublishyear.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        txtpublishyear.setPreferredSize(new Dimension(300, 35));
        txtpublishyear.setToolTipText("请输入四位数年份，如：2024");
        panel.add(txtpublishyear, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("价格："), gbc);
        gbc.gridx = 1;
        panel.add(txtprice = new JTextField(), gbc);
        txtprice.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        txtprice.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 2;
        panel.add(new JLabel("元"), gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(new JLabel("存放位置："), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        txtlocation = new JTextField();
        txtlocation.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        txtlocation.setPreferredSize(new Dimension(300, 35));
        panel.add(txtlocation, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton addBtn = new JButton("添加");
        addBtn.setFont(new Font("微软雅黑", Font.BOLD, 16));
        addBtn.setPreferredSize(new Dimension(120, 40));
        addBtn.setBackground(new Color(59, 130, 246));
        addBtn.setForeground(Color.WHITE);
        addBtn.setBorderPainted(false);

        JButton updateBtn = new JButton("更新");
        updateBtn.setFont(new Font("微软雅黑", Font.BOLD, 16));
        updateBtn.setPreferredSize(new Dimension(120, 40));
        updateBtn.setBackground(new Color(34, 197, 94));
        updateBtn.setForeground(Color.WHITE);
        updateBtn.setBorderPainted(false);

        JButton clearBtn = new JButton("清空");
        clearBtn.setFont(new Font("微软雅黑", Font.BOLD, 16));
        clearBtn.setPreferredSize(new Dimension(120, 40));
        clearBtn.setBackground(new Color(107, 114, 128));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setBorderPainted(false);

        addBtn.addActionListener(e -> addBook());
        updateBtn.addActionListener(e -> updateBook());
        clearBtn.addActionListener(e -> clearForm());

        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(clearBtn);
        panel.add(btnPanel, gbc);

        return panel;
    }

    /**
     * 刷新表格数据
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Book> books = bookManager.getAllBooks();
        for (Book book : books) {
            Object[] row = {
                    book.getBookId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublishYear(),
                    book.getPrice(),
                    book.getLocation()
            };
            tableModel.addRow(row);
        }
    }

    /**
     * 执行搜索操作
     */
    private void performSearch() {
        String keyword = searchfield.getText().trim();
        if (keyword.isEmpty()) {
            refreshTable();
            return;
        }

        String type = (String) searchtypecombo.getSelectedItem();
        Map<String, Object> conditions = new HashMap<>();

        switch (type) {
            case "书名":
                conditions.put("title", keyword);
                break;
            case "作者":
                conditions.put("author", keyword);
                break;
            case "图书编号":
                conditions.put("bookId", keyword);
                break;
            case "出版年份":
                try {
                    conditions.put("publishYear", Integer.parseInt(keyword));
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "请输入有效的年份数字", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                break;
        }

        List<Book> books = bookManager.queryBooks(conditions);
        tableModel.setRowCount(0);
        for (Book book : books) {
            Object[] row = {
                    book.getBookId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublishYear(),
                    book.getPrice(),
                    book.getLocation()
            };
            tableModel.addRow(row);
        }
    }

    /**
     * 重置搜索条件
     */
    private void resetSearch() {
        searchfield.setText("");
        refreshTable();
    }

    /**
     * 添加图书
     */
    private void addBook() {
        try {
            Book book = createBookFromForm();
            bookManager.addBook(book);
            JOptionPane.showMessageDialog(this, "图书添加成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            refreshTable();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 更新图书
     */
    private void updateBook() {
        try {
            Book book = createBookFromForm();
            bookManager.updateBook(book);
            JOptionPane.showMessageDialog(this, "图书更新成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            refreshTable();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 删除选中的图书
     */
    private void deleteSelectedBook() {
        int viewRow = booktable.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(this, "请先选中要删除的图书", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 表格排序后视图行与模型行不一致，需转换后再取数据
        String bookId = (String) tableModel.getValueAt(booktable.convertRowIndexToModel(viewRow), 0);
        int confirm = JOptionPane.showConfirmDialog(this, "确定要删除图书编号为 " + bookId + " 的图书吗？", "确认删除",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            bookManager.deleteBook(bookId);
            JOptionPane.showMessageDialog(this, "图书删除成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        }
    }

    /**
     * 导出数据
     */
    // private void exportData() {
    // JFileChooser fileChooser = new JFileChooser();
    // fileChooser.setDialogTitle("导出数据");
    // fileChooser.setSelectedFile(new File("books_export.json"));
    // int result = fileChooser.showSaveDialog(this);
    // if (result == JFileChooser.APPROVE_OPTION) {
    // File file = fileChooser.getSelectedFile();
    // boolean success = new BookDaoJsonImpl().saveData(file.getAbsolutePath());
    // if (success) {
    // JOptionPane.showMessageDialog(this, "数据导出成功！", "成功",
    // JOptionPane.INFORMATION_MESSAGE);
    // } else {
    // JOptionPane.showMessageDialog(this, "数据导出失败！", "错误",
    // JOptionPane.ERROR_MESSAGE);
    // }
    // }
    // }

    /**
     * 将表格中选中的图书加载到表单
     * 
     * @param row 表格行索引
     */
    private void loadBookToForm(int row) {
        txtbookid.setText((String) tableModel.getValueAt(row, 0));
        txttitle.setText((String) tableModel.getValueAt(row, 1));
        txtauthor.setText((String) tableModel.getValueAt(row, 2));

        Object yearObj = tableModel.getValueAt(row, 3);
        txtpublishyear.setText(yearObj != null ? yearObj.toString() : "");

        txtprice.setText(String.valueOf(tableModel.getValueAt(row, 4)));
        txtlocation.setText((String) tableModel.getValueAt(row, 5));
    }

    /**
     * 从表单创建图书对象
     * 
     * @return 图书对象
     */
    private Book createBookFromForm() {
        String bookId = txtbookid.getText().trim();
        String title = txttitle.getText().trim();
        String author = txtauthor.getText().trim();

        Integer publishYear = null;
        if (!txtpublishyear.getText().trim().isEmpty()) {
            try {
                publishYear = Integer.parseInt(txtpublishyear.getText().trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("出版年份必须是有效的数字");
            }
        }

        double price = 0.0;
        if (!txtprice.getText().trim().isEmpty()) {
            try {
                price = Double.parseDouble(txtprice.getText().trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("价格必须是有效的数字");
            }
        }

        String location = txtlocation.getText().trim();

        return new Book(bookId, title, author, publishYear, price, location);
    }

    /**
     * 清空表单
     */
    private void clearForm() {
        txtbookid.setText("");
        txttitle.setText("");
        txtauthor.setText("");
        txtpublishyear.setText("");
        txtprice.setText("");
        txtlocation.setText("");
        txtbookid.requestFocus();
    }

    /**
     * 主方法，启动应用程序
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new mainWindow().setVisible(true);
        });
    }
}