# 图书管理系统（Book Manager）

基于 **Java 21 + Swing + Maven** 的桌面图书管理应用，采用「界面层 → 业务逻辑层 → 数据访问层」分层架构，数据以 JSON 文件持久化，并配有完整的 JUnit 5 单元测试套件。

## 功能特性

- **图书增删改查**：添加、更新、删除、按编号精确查询
- **多条件搜索**：支持按书名、作者、图书编号、出版年份模糊查询（不区分大小写）
- **表格展示与排序**：JTable 展示图书列表，点击列头排序，双击行加载到编辑表单
- **数据校验**：编号/书名非空、书名长度 ≤ 100、年份 1000–2100、价格非负
- **唯一性约束**：添加图书时检查编号重复，重复时给出明确错误提示
- **JSON 文件持久化**：所有变更实时写入 `data/books.json`，重启不丢数据
- **单元测试**：5 个测试类、59 个测试用例，通过率 100%

## 技术栈

| 类别 | 技术 |
| --- | --- |
| 语言 | Java 21 |
| 构建 | Maven |
| 界面 | Swing（JFrame / JTabbedPane / JTable） |
| 序列化 | Gson |
| 测试 | JUnit 5 (Jupiter) + Mockito |

## 快速开始

### 环境要求

- JDK 21+
- Maven 3.9+

### 构建与运行

```bash
# 编译 + 打包
mvn clean package

# 启动图形界面（需在项目根目录运行，数据文件为相对路径 data/books.json）
mvn exec:java -Dexec.mainClass=org.example.mainWindow
# 或直接运行打好的 jar
java -jar target/library-1.0-SNAPSHOT.jar
```

### 运行测试

```bash
mvn test
```

## 项目结构

```
library/
├── pom.xml                              # Maven 配置
├── data/
│   └── books.json                       # 图书数据文件（JSON 持久化）
├── docs/
│   ├── test-report.html                 # Surefire 测试报告（HTML）
│   └── screenshots/
│       └── test-report-full.png         # 测试结果截图
└── src/
    ├── main/java/org/example/
    │   ├── Book.java                    # 图书实体类
    │   ├── mainWindow.java              # Swing 主窗口（界面层）
    │   ├── Dao/
    │   │   ├── BookDao.java             # 数据访问接口
    │   │   ├── BookDaoJsonImpl.java     # JSON 文件实现
    │   │   ├── BookManager.java         # 业务逻辑层
    │   │   └── DataAccess.java
    │   └── util/
    │       ├── BookValidator.java       # 数据校验器
    │       └── JsonFileHandler.java     # JSON 读写工具
    └── test/java/org/example/
        ├── BookTest.java                # 实体类测试（11 用例）
        ├── Dao/
        │   ├── BookDaoJsonImplTest.java # DAO 测试（17 用例）
        │   └── BookManagerTest.java     # 业务层测试，Mockito（14 用例）
        └── util/
            ├── BookValidatorTest.java   # 校验器测试（13 用例）
            └── JsonFileHandlerTest.java # JSON 工具测试（4 用例）
```

## 测试说明

### 覆盖范围

| 测试类 | 目标 | 用例数 | 说明 |
| --- | --- | --- | --- |
| `BookTest` | `Book` 实体 | 11 | 构造器、价格钳制、equals/hashCode 契约 |
| `BookDaoJsonImplTest` | 数据访问层 | 17 | 增删改查、模糊查询、持久化往返，使用临时文件隔离 |
| `BookManagerTest` | 业务逻辑层 | 14 | 参数校验、异常路径，使用 Mockito 验证 DAO 调用 |
| `BookValidatorTest` | 校验器 | 13 | 各字段边界值、组合错误 |
| `JsonFileHandlerTest` | JSON 工具 | 4 | 序列化往返、文件缺失、非法 JSON |

### 测试结果

最新一次完整运行：**59 个测试全部通过，0 失败，0 错误，成功率 100%**（2026-11-29）。

![Surefire 测试报告](docs/screenshots/test-report-full.png)

控制台输出摘要：

```
[INFO] Running org.example.BookTest
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0 -- in org.example.BookTest
[INFO] Running org.example.Dao.BookDaoJsonImplTest
[INFO] Tests run: 17, Failures: 0, Errors: 0, Skipped: 0 -- in org.example.Dao.BookDaoJsonImplTest
[INFO] Running org.example.Dao.BookManagerTest
[INFO] Tests run: 14, Failures: 0, Errors: 0, Skipped: 0 -- in org.example.Dao.BookManagerTest
[INFO] Running org.example.util.BookValidatorTest
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0 -- in org.example.util.BookValidatorTest
[INFO] Running org.example.util.JsonFileHandlerTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0 -- in org.example.util.JsonFileHandlerTest
[INFO] Tests run: 59, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

完整的 HTML 测试报告见 [docs/test-report.html](docs/test-report.html)。

## 架构说明

```
┌─────────────────────────────┐
│ 界面层 mainWindow (Swing)   │   只负责展示与交互
├─────────────────────────────┤
│ 业务层 BookManager          │   参数校验、业务规则（构造注入 BookDao）
├─────────────────────────────┤
│ 数据层 BookDaoJsonImpl      │   JSON 读写、内存缓存（实现 BookDao 接口）
└─────────────────────────────┘
```

- **依赖注入**：`BookManager` 通过构造函数注入 `BookDao`，测试中可替换为 Mockito mock
- **单一职责**：校验逻辑独立于 `BookValidator`，JSON 读写独立于 `JsonFileHandler`

## 已知问题

1. **负价格校验分支不可达**：`Book` 实体在构造器和 `setPrice` 中会把负数价格钳制为 0，导致 `BookValidator` 中「价格不能为负数」的规则在正常流程下永远不触发，对应测试用例 BV-008 因此被注释保留（这是防御式校验与实体层钳制策略重叠导致的）。
2. **数据文件依赖工作目录**：`data/books.json` 使用相对路径，从其他目录启动 jar 会在新目录下创建空数据文件，导致「找不到数据」。运行 GUI 时请确保工作目录为项目根目录。
3. **导出功能未完成**：`mainWindow` 中的 `exportData()` 及对应按钮已被注释，尚未实现。
4. **GUI 层无自动化测试**：Swing 界面交互未纳入单元测试（UI 测试成本高），测试集中在实体、DAO、业务层与工具类。
5. **测试时的无害警告**：运行 `BookManagerTest` 时 Mockito 的 ByteBuddy 会在控制台打印动态 agent 加载警告，不影响测试结果。

## 更新日志

- **v1.1**（2026-11-29）：新增 `JsonFileHandlerTest`（4 用例），测试总数 55 → 59；修复表格排序后「删除选中」与「双击加载表单」误操作错误行的问题（视图行索引未转换为模型行索引）。
- **v1.0**：初始版本，完整的图书管理功能与单元测试套件。
