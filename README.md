# 东方人物音画展示系统（重构版）

本目录保留原 Eclipse/ADT 工程 `final1/`，并新增两个可独立运行的现代工程：

- `android-app/`：Java + XML 原生 Android 客户端，共 5 个功能页面。
- `server/`：Spring Boot + MyBatis + MySQL RESTful 后端。

## 功能对应

1. 登录页：调用后端登录接口，保存 JWT，不在本地保存明文密码。
2. 注册页：完成账号、昵称和密码校验，数据持久化至 MySQL。
3. 人物列表页：通过 Retrofit/OkHttp 获取人物、图片和音乐元数据。
4. 人物详情页：展示人物介绍、加载图片、在线播放音乐并支持收藏。
5. 个人中心页：查询当前用户信息与收藏列表，支持退出登录。

## 快速启动

### 1. 启动后端与 MySQL

```powershell
cd server
docker compose up --build
```

后端默认地址：`http://localhost:8080`，接口文档见 [server/README.md](server/README.md)。

### 2. 启动 Android 客户端

使用 Android Studio 打开 `android-app/`，同步后运行。模拟器默认访问
`http://10.0.2.2:8080/`。真机调试时，请在 `android-app/app/build.gradle`
中把 `API_BASE_URL` 改为电脑所在局域网 IP。

## 演示账号

- 账号：`demo`
- 密码：`demo123`

也可在注册页创建新用户。

