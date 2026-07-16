# 后端运行说明

## 技术栈

Spring Boot 4、Spring Security、JWT、MyBatis、MySQL 8。

## 启动

推荐直接执行：

```powershell
docker compose up --build
```

本地 Maven 启动时，先准备 MySQL，再设置环境变量：

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/touhou_gallery?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai&createDatabaseIfNotExist=true"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="你的密码"
.\mvnw.cmd spring-boot:run
```

## RESTful API

| 方法 | 地址 | 说明 | 鉴权 |
|---|---|---|---|
| POST | `/api/auth/register` | 注册 | 否 |
| POST | `/api/auth/login` | 登录并返回 JWT | 否 |
| GET | `/api/characters` | 人物列表 | 是 |
| GET | `/api/characters/{id}` | 人物详情 | 是 |
| GET | `/api/characters/favorites` | 我的收藏 | 是 |
| POST | `/api/characters/{id}/favorite` | 收藏 | 是 |
| DELETE | `/api/characters/{id}/favorite` | 取消收藏 | 是 |
| GET | `/api/users/me` | 当前用户 | 是 |

请求头：`Authorization: Bearer <token>`。

所有响应统一为：

```json
{"success": true, "message": "ok", "data": {}}
```
