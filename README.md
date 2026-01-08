## 一、项目说明

本项目使用SpringBoot4、MybatisPlus，
旨在通过简洁实用的方式整合最新技术栈，便于开发、调试与交付。
希望它能为你的学习和开发工作带来帮助与借鉴。 对于希望自己从零快速搭建项目框架的开发者
或者喜欢纯粹原生组件无过度封装的，特别适合本项目。克隆项目后可以快速配置并启动。

## 二、开发环境
- Java 21  # 使用了当前最新版本的springboot，建议java版本为21，不过使用17也不会报错
- Spring Boot 4.0.0
- MyBatis Plus 3.5.15
- MySQL 8.0.41 # 服务器上安装的mysql版本为5.7
- Redis 5.0.14.1
- Maven 3.9.6

## 三、本地开发环境搭建
### 1、数据库初始化
直接在mysql中执行sql目录下的 `admin_system_db.sql` 脚本即可创建所需的数据库表和几行初始数据；保证redis可用
### 2、后端环境搭建
- 安装JDK 21，并配置好环境变量
- 安装Maven 3.9.6，也可以使用idea中自带的maven
- 使用IDEA打开后端代码，等待依赖下载完成，或者手动点击maven的更新依赖按钮
- 修改 `src/main/resources/application-dev.yml` 中的Mysql、Redis连接配置为你本地的配置
- 运行 `com.manage.ManageApplication` 启动后端服务，默认端口8080

## 四、项目代码结构说明
### 1、后端代码结构

- ManageSystemApi             # 项目根目录，可以在此目录下执行mvn打包命令等
  - api          # 接口模块，主要存放Controller层代码
  - common       # 通用模块，主要存放公共的工具类、常量类、枚举类等
  - persistence  # 系统模块，主要存放实体类、Service类、Mapper接口、XML映射文件等
  - framework    # 框架模块，主要存放spring和其他依赖的相关配置，如安全配置、缓存配置等
  - logs         # 日志模块，存放日志配置文件
  - sql          # sql模块，存放数据库基础表脚本
  - .gitignore   # git忽略文件
  - README.md    # 项目说明文件
  - pom.xml      # maven项目配置文件

## 五、项目运行
### 1、启动后端服务
启动后端服务，默认端口8080
启动成功后，访问 `http://localhost:8080/swagger-ui.html` 即可查看接口文档
账号密码：admin/admin123