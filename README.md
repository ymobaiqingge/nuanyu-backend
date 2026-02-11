# Nuanyu Backend

基于 Spring Boot 3.x + Sa-Token + MyBatis-Plus 的用户认证系统。

## 项目结构

```
nuanyu-backend/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── nuanyu/
│       │           ├── NuanyuApplication.java          # 启动类
│       │           ├── common/
│       │           │   └── Result.java                  # 统一返回结果
│       │           ├── config/
│       │           │   ├── CorsConfig.java              # 跨域配置
│       │           │   ├── GlobalExceptionHandler.java  # 全局异常处理
│       │           │   └── SaTokenConfig.java           # Sa-Token配置
│       │           ├── controller/
│       │           │   └── UserController.java          # 用户控制器
│       │           ├── dto/
│       │           │   ├── LoginDTO.java                # 登录DTO
│       │           │   ├── RegisterDTO.java             # 注册DTO
│       │           │   └── UserInfoDTO.java             # 用户信息DTO
│       │           ├── entity/
│       │           │   └── User.java                    # 用户实体
│       │           ├── mapper/
│       │           │   └── UserMapper.java              # 用户Mapper
│       │           └── service/
│       │               ├── UserService.java             # 用户服务接口
│       │               └── impl/
│       │                   └── UserServiceImpl.java     # 用户服务实现
│       └── resources/
│           └── application.yml                          # 配置文件
├── Dockerfile                                           # Docker构建文件
├── docker-compose.yml                                   # Docker Compose配置
├── init.sql                                             # 数据库初始化脚本
├── pom.xml                                              # Maven配置
└── README.md                                            # 项目说明
```

## 技术栈

- Java 21
- Spring Boot 3.2.5
- Sa-Token 1.37.0（登录认证）
- MyBatis-Plus 3.5.6（ORM框架）
- MySQL 8.0
- Maven

## API接口

| 接口 | 方法 | 描述 | 需要登录 |
|------|------|------|----------|
| /api/user/register | POST | 用户注册 | 否 |
| /api/user/login | POST | 用户登录 | 否 |
| /api/user/info | GET | 获取用户信息 | 是 |
| /api/user/logout | POST | 退出登录 | 是 |

## 启动方式

### 方式一：本地启动（需安装Java 21和Maven）

1. 先执行数据库初始化脚本 `init.sql`

2. 进入项目目录：
```bash
cd ~/.openclaw/workspace/nuanyu-backend
```

3. 编译打包：
```bash
mvn clean package -DskipTests
```

4. 运行：
```bash
java -jar target/nuanyu-backend-1.0.0.jar
```

5. 访问地址：http://localhost:8080

### 方式二：Docker部署

1. 进入项目目录：
```bash
cd ~/.openclaw/workspace/nuanyu-backend
```

2. 构建并启动：
```bash
docker-compose up -d --build
```

3. 停止服务：
```bash
docker-compose down
```

## 接口调用示例

### 1. 注册
```bash
curl -X POST http://localhost:8080/api/user/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "123456",
    "nickname": "测试用户"
  }'
```

### 2. 登录
```bash
curl -X POST http://localhost:8080/api/user/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "123456"
  }'
```

响应示例：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "xxx-xxx-xxx",
    "tokenName": "satoken"
  }
}
```

### 3. 获取用户信息
```bash
curl -X GET http://localhost:8080/api/user/info \
  -H "satoken: xxx-xxx-xxx"
```

### 4. 退出登录
```bash
curl -X POST http://localhost:8080/api/user/logout \
  -H "satoken: xxx-xxx-xxx"
```

## 配置说明

数据库配置（application.yml）：
```yaml
spring:
  datasource:
    url: jdbc:mysql://170.106.143.246:3306/nuanyu?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: nuanyu
    password: nuanyu123
```

## CORS配置

已配置允许所有来源访问，方便前端开发。生产环境建议修改为具体的域名。
