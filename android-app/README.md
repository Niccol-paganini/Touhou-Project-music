# Android 客户端

这是 Java + XML 编写的原生 Android 工程，包含以下 5 个 Activity：

1. `LoginActivity`：登录认证。
2. `RegisterActivity`：注册与表单校验。
3. `CharacterListActivity`：人物图鉴列表。
4. `CharacterDetailActivity`：立绘、介绍、音乐播放与收藏。
5. `ProfileActivity`：用户信息、收藏列表与退出登录。

网络层使用 Retrofit 声明 RESTful 接口，OkHttp 负责连接超时、日志及 JWT
请求头注入。服务端媒体地址通过 `MediaUrl` 统一转换，图片由 Glide 加载，音乐由
Android `MediaPlayer` 异步播放。

模拟器访问宿主机的默认地址是 `http://10.0.2.2:8080/`。如使用真机，请修改
`app/build.gradle` 中的 `API_BASE_URL`。

