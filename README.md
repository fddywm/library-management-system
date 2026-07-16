# Library Management System

基于 Spring Boot 的图书馆管理系统 REST API。

## 技术栈

- Java 21 + Spring Boot 3.4
- Spring Data JPA + H2 Database（内嵌，无需安装）
- RESTful API 设计
- Maven 构建

## 快速启动

### 前提条件
- JDK 21+
- Maven 3.8+

### 运行

```bash
mvn spring-boot:run
```

启动后访问：http://localhost:8080
H2 控制台：http://localhost:8080/h2-console

## API 接口

### 图书管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/books | 获取所有图书 |
| GET | /api/books/{id} | 根据ID获取图书 |
| POST | /api/books | 新增图书 |
| PUT | /api/books/{id} | 更新图书 |
| DELETE | /api/books/{id} | 删除图书 |
| GET | /api/books/search?title=xxx | 按标题搜索 |
| GET | /api/books/search?category=xxx | 按分类搜索 |

### 读者管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/patrons | 获取所有读者 |
| POST | /api/patrons | 新增读者 |
| PUT | /api/patrons/{id} | 更新读者信息 |

### 借还管理
| 方法 | 路径 | 说明 |
|------|------|------|
| GET | /api/borrows | 获取所有借阅记录 |
| GET | /api/borrows/patron/{id} | 查看某读者借阅记录 |
| POST | /api/borrows/borrow | 借书 |
| PUT | /api/borrows/return/{id} | 还书 |

## 数据模型

- Book（图书）：标题、作者、ISBN、总数量、可借数量、分类
- Patron（读者）：姓名、电话、邮箱
- BorrowRecord（借阅记录）：关联图书和读者，借书日期、应还日期、状态
