#Book Mnager(图书管理系统)
> 基于java的建议图书管理系统，支持图书的增改删查，用json文件存储
## 项目介绍
本项目是一个练手项目，相信也可以帮助到跟我一样java才学了一个学期还没有做过项目工作的同学。我的项目一开始是跟着学校提供的网站给的示范代码写的，所以部分功能上的分层做的并不清晰。
我会在暑假修改后继续上传改版。
##

```text
src/main/java/org/example/
├── Book.java              # 图书实体类
├── Dao/                   # 数据访问层
│   ├── BookDao.java       # DAO 接口
│   ├── BookDaoJsonImpl.java # JSON 实现类
│   └── BookManager.java   # 业务逻辑层
├── util/                  # 工具类
│   ├── BookValidator.java # 数据校验
│   └── JsonFileHandler.java # JSON 文件读写
└── mainWindow.java        # 程序入口
```
## 🚀 快速开始
### 1. 克隆项目
```bash
git clone https://github.com/GuanEr18/book-manager-.git
cd book-manager-
