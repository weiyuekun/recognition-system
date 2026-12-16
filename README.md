# 学生识别度考核管理系统（v0.1.0 框架版）

梧州学院《软件架构技术》课程设计作品，对应试卷**题目三：学生识别度考核管理系统**。

本版本**只搭框架、不含业务代码**，用于验证工程能编译、能部署、能访问，并练习把第一个版本提交到 GitHub。

## 一、技术栈（严格按课程要求）

| 层次 | 技术 | 版本 |
| --- | --- | --- |
| 运行框架 | Spring Framework（Spring MVC） | **6.2.19** |
| 持久层 | MyBatis | **3.3.0** |
| 视图层 | Thymeleaf（Spring 6 集成包） | 3.1.3 |
| 数据库 | MySQL | 8.0 |
| 连接池 | HikariCP | 5.1.0 |
| Web 容器 | Tomcat（Jakarta Servlet 6.0） | **10.1.34** |
| 构建工具 | Maven | 3.9 |
| 开发环境 | JDK 17 + IntelliJ IDEA | 17 |

两点说明，答辩时可能会被问到：

1. **没有使用 Spring Boot**。Spring Boot 只是脚手架，底层仍然是 Spring；本作品直接用 `spring-webmvc:6.2.19`，自己写 `WebAppInitializer` 注册 `DispatcherServlet`，版本完全可控、可见。
2. **没有引入 MyBatis-Spring 适配包**。MyBatis-Spring 3.x 要求 MyBatis 3.5.6 以上，与课程指定的 MyBatis 3.3.0 不匹配；因此在 `DataSourceConfig` 中用 MyBatis 原生的 `SqlSessionFactoryBuilder` 手工装配，版本关系干净。

## 二、项目结构

```
学生识别度考核管理系统v1
├── pom.xml                          war 打包，Spring 6.2.19 + MyBatis 3.3.0
├── sql/                             建表脚本目录（v0.2.0 才需要）
├── src/main/java/com/gxuwz/recognition
│   ├── config/AppConfig.java        Spring MVC 配置（注解驱动、组件扫描、Thymeleaf 视图）
│   ├── config/DataSourceConfig.java HikariCP 数据源 + MyBatis SqlSessionFactory
│   ├── web/WebAppInitializer.java   替代 web.xml 的启动入口，注册 DispatcherServlet
│   ├── controller/HomeController.java 首页（验证链路用）
│   ├── service/、service/impl/     业务层（空）
│   ├── mapper/                     数据访问层（空）
│   ├── entity/                     实体类（空）
│   ├── interceptor/                登录与权限拦截器（空）
│   ├── util/、vo/                  工具类、查询条件对象（空）
├── src/main/resources
│   ├── jdbc.properties             数据库连接参数（recognition_db）
│   └── mybatis-config.xml          MyBatis 全局配置（后续在此注册 Mapper XML）
└── src/main/webapp
    ├── WEB-INF/web.xml             部署描述（Servlet 由 Java 配置注册）
    ├── WEB-INF/views/index.html    Thymeleaf 首页模板
    └── static/css/app.css          样式
```

## 三、本地运行

前置条件：JDK 17、Maven、Tomcat **10.1 及以上**（本机：`F:\apache-tomcat-10.1.34`，端口 8083）。

> **注意**：不能用 Tomcat 9。Spring 6 使用 `jakarta.servlet` 包，Tomcat 9 还是 `javax.servlet`，部署会直接启动失败。

### 方式一：在 IDEA 里运行（日常开发用这个）

1. `文件 → 打开`，选项目根目录，等 Maven 依赖下载完。
2. `文件 → 项目结构`，`项目 SDK` 选 **17**（`F:\Java\jdk-17`）。
3. `运行 → 编辑配置` → `+` → **Tomcat 服务器 → 本地**。
4. `应用程序服务器` 点 `配置...`，选 `F:\apache-tomcat-10.1.34`。
5. `HTTP 端口` 填 **8083**（用 8080 也可以，二者当前都不冲突）。
6. `部署` 页签 → `+` → `工件` → **recognition:war exploded**；`应用程序上下文` 填 **`/recognition`**。
7. 运行，访问 `http://localhost:8083/recognition/`。

> 部署说明：`应用程序上下文` 用什么，地址就是什么。想用 `/attend` 之类的短路径也行，但要和文档写的一致。

### 方式二：Maven 打包 + 部署到 Tomcat

```powershell
cd "C:\Users\1\Desktop\学生识别度考核管理系统v1"
mvn clean package
Copy-Item ".\target\recognition.war" "F:\apache-tomcat-10.1.34\webapps\" -Force

$env:JAVA_HOME="F:\Java\jdk-17"
cd F:\apache-tomcat-10.1.34
.\bin\catalina.bat run
```

访问 `http://localhost:8083/recognition/`（war 名决定上下文路径）。

### 端口与数据库

- IDEA 里跑：端口在 `编辑配置 → 服务器 → HTTP 端口` 改。
- 命令行跑：端口在 `F:\apache-tomcat-10.1.34\conf\server.xml` 的 `<Connector port="8083" ...>` 改（原文件备份为 `server.xml.bak`）。
- 数据库参数在 `src/main/resources/jdbc.properties`，默认 `recognition_db`、root/123456。本版不访问数据库，MySQL 没启动也能打开首页。

## 四、部署到 GitHub（第一次）

### 1. 新建仓库

GitHub 网页 → `New repository`，仓库名建议 `recognition-system`，Public，**不要**勾选自动生成 README / .gitignore。

### 2. 本地初始化提交

```powershell
cd "C:\Users\1\Desktop\学生识别度考核管理系统v1"
git init
git add .
git commit -m "v0.1.0 项目框架：Spring 6.2.19 + MyBatis 3.3.0 + Thymeleaf"
git branch -M main
```

### 3. 关联远程并推送

```powershell
git remote add origin https://github.com/你的用户名/recognition-system.git
git push -u origin main
```

GitHub 已不支持账号密码推送，需要 Personal Access Token（Settings → Developer settings → Personal access tokens → Tokens (classic)，勾 `repo`），把它当密码粘贴。

### 4. 打版本标签

```powershell
git tag -a v0.1.0 -m "第1版：项目框架"
git push origin v0.1.0
```

以后每完成一个功能重复一次：

```powershell
git add .
git commit -m "v0.2.0 数据库建表与登录权限"
git tag -a v0.2.0 -m "第2版：登录与权限"
git push origin main
git push origin v0.2.0
```

## 五、后续版本规划

| 版本 | 内容 |
| --- | --- |
| v0.1.0 | 项目框架（当前） |
| v0.2.0 | 数据库建表（部门、用户、学生、考核范围、任务、题目、答题记录），实体/Mapper，登录 + 角色权限拦截 |
| v0.3.0 | 部门管理、辅导员管理（系统管理员） |
| v0.4.0 | 学生库管理（静态信息 + 家庭情况、学业预警、心理关注、资助等动态信息，支持学工系统同步） |
| v0.5.0 | 考核范围设置、任务发布（抽取学生数量、考核时间、参与辅导员） |
| v0.6.0 | 在线考核：看图识人、自动计时、超时自动交卷、自动评分、二次登录续答 |
| v0.7.0 | 成绩管理（组合条件查询、导出） |
| v0.8.0 | 数据统计（分数段分布、名单导出） |
| v1.0.0 | 界面美化、联调、答辩演示版本 |

## 六、常见问题

- **启动报 `jakarta.servlet` 相关错误**：Tomcat 版本太低，必须 10.1+。
- **访问 404**：确认地址里的上下文（`/recognition`）与 IDEA 部署配置一致。
- **端口被占用**：先停掉占用进程，或改端口。
- **IDEA 不识别 Maven**：右键 `pom.xml` → `Maven` → `重新加载项目`。
- **中文乱码**：IDEA `设置 → 编辑器 → 文件编码` 全部设为 UTF-8。
