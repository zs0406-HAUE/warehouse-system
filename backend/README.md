# 仓库管理系统 后端

基于 SpringBoot 2.7.18 + MyBatis + MySQL 的仓库管理系统后端。

## 技术栈

- JDK 1.8
- SpringBoot 2.7.18
- MyBatis (mybatis-spring-boot-starter 2.3.1)
- MySQL 8.x (mysql-connector-java 8.0.33)
- Hutool 5.8.25（可选工具包）

## 从零启动步骤

### 1. 创建数据库并执行建表脚本

确保本地 MySQL 已启动，然后执行 `sql/warehouse.sql`：

```bash
mysql -u root -p < ../sql/warehouse.sql
```

或者用 Navicat / DataGrip 等工具直接打开 `sql/warehouse.sql` 运行。

脚本会自动创建 `warehouse_db` 数据库、全部 5 张表，并插入初始测试数据。

### 2. 修改数据库连接配置

打开 `src/main/resources/application.yml`，把数据库用户名密码改成你自己的：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/warehouse_db?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&useSSL=false
    username: root        # 改成你的 MySQL 用户名
    password: 123456      # 改成你的 MySQL 密码
```

### 3. 启动项目

在 `backend/` 目录下执行：

```bash
mvn spring-boot:run
```

### 4. 访问

启动成功后访问： http://localhost:8080

## 默认测试账号

| 用户名   | 密码     | 角色   |
|----------|----------|--------|
| admin    | 123456   | admin  |
| zhangsan | 123456   | user   |

## 接口清单（统一前缀 /api，返回 Result）

统一返回格式：

```json
{ "code": 200, "msg": "success", "data": ... }
```

### 登录

| 方法 | 路径         | 说明 |
|------|--------------|------|
| POST | /api/login   | 登录，入参 {username, password}，返回用户信息 |

### 用户管理

| 方法   | 路径              | 说明 |
|--------|-------------------|------|
| GET    | /api/user/list    | 用户列表 |
| POST   | /api/user         | 新增用户 |
| PUT    | /api/user         | 更新用户 |
| DELETE | /api/user/{id}    | 删除用户 |

### 商品管理

| 方法   | 路径                  | 说明 |
|--------|-----------------------|------|
| GET    | /api/product/list     | 商品列表 |
| GET    | /api/product/{id}    | 根据ID查询商品 |
| POST   | /api/product          | 新增商品 |
| PUT    | /api/product          | 更新商品 |
| DELETE | /api/product/{id}     | 删除商品 |

### 库存管理

| 方法   | 路径                      | 说明 |
|--------|---------------------------|------|
| GET    | /api/inventory/list       | 库存列表（联表查商品名） |

### 入库管理

| 方法   | 路径                  | 说明 |
|--------|-----------------------|------|
| GET    | /api/inStock/list     | 入库记录列表 |
| POST   | /api/inStock          | 新增入库（自动加库存，事务） |

### 出库管理

| 方法   | 路径                  | 说明 |
|--------|-----------------------|------|
| GET    | /api/outStock/list    | 出库记录列表 |
| POST   | /api/outStock         | 新增出库（先检查库存，不足返回 code 500 msg "库存不足"，事务） |

## 目录结构

```
backend/
├── pom.xml
├── README.md
└── src/main/
    ├── java/com/warehouse/
    │   ├── WarehouseApplication.java
    │   ├── common/         # 统一返回 Result、跨域 CorsConfig
    │   ├── entity/         # 实体类
    │   ├── mapper/         # Mapper 接口
    │   ├── service/        # Service 接口
    │   │   └── impl/       # Service 实现
    │   └── controller/     # 控制器
    └── resources/
        ├── application.yml
        └── mapper/         # MyBatis Mapper XML
```
