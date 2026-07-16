-- Sample data for library management system
INSERT INTO books (title, author, isbn, publisher, publish_year, total_copies, available_copies, category, description)
VALUES
('深入理解Java虚拟机', '周志明', '9787111641247', '机械工业出版社', 2021, 3, 3, 'Java', 'Java虚拟机核心原理与最佳实践'),
('Spring实战', 'Craig Walls', '9787115581217', '人民邮电出版社', 2022, 2, 2, 'Java', 'Spring框架开发指南'),
('数据结构与算法分析', 'Mark Allen Weiss', '9787111553199', '机械工业出版社', 2020, 2, 2, '数据结构', '数据结构和算法经典教材'),
('计算机网络：自顶向下方法', 'James Kurose', '9787111648086', '机械工业出版社', 2021, 2, 2, '计算机网络', '经典计算机网络教材'),
('数据库系统概念', 'Abraham Silberschatz', '9787111556626', '机械工业出版社', 2020, 2, 2, '数据库', '数据库系统经典教材');

INSERT INTO patrons (name, phone, email) VALUES
('张三', '13800001111', 'zhangsan@example.com'),
('李四', '13800002222', 'lisi@example.com');
