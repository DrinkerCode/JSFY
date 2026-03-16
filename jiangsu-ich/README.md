# 江苏非遗小程序

基于 SpringBoot + Uniapp + MySQL 的江苏非物质文化遗产展示与管理小程序。

## 项目结构

```
jiangsu-ich/
├── backend/                    # 后端 SpringBoot 项目
│   ├── src/main/java/com/ich/
│   │   ├── IchApplication.java     # 启动类
│   │   ├── config/                 # 配置类
│   │   │   └── MybatisPlusConfig.java
│   │   ├── controller/             # 控制器
│   │   │   ├── IchProjectController.java
│   │   │   └── Result.java
│   │   ├── entity/                 # 实体类
│   │   │   ├── IchProject.java
│   │   │   └── CityStatistic.java
│   │   ├── mapper/                 # Mapper 接口
│   │   │   └── IchProjectMapper.java
│   │   ├── service/                # 服务层
│   │   │   ├── IchProjectService.java
│   │   │   └── impl/
│   │   │       └── IchProjectServiceImpl.java
│   │   └── ...
│   ├── src/main/resources/
│   │   ├── application.yml         # 配置文件
│   │   └── schema.sql              # 数据库脚本
│   └── pom.xml                     # Maven 配置
│
└── frontend/                   # 前端 Uniapp 项目
    ├── pages/
    │   ├── index/              # 首页（列表展示）
    │   ├── detail/             # 详情页
    │   ├── stats/              # 数据可视化页
    │   └── admin/              # 管理后台
    │       ├── list.vue        # 数据列表
    │       └── edit.vue        # 编辑页面
    ├── utils/
    │   └── request.js          # 请求封装
    ├── static/                 # 静态资源
    ├── pages.json              # 页面配置
    └── manifest.json           # 应用配置
```

## 技术栈

### 后端
- **Spring Boot 2.7.18** - 快速开发框架
- **MyBatis Plus 3.5.3.1** - ORM 持久层框架
- **MySQL 8.0** - 关系型数据库
- **Lombok** - 简化代码

### 前端
- **Uniapp** - 跨平台开发框架
- **SCSS** - CSS 预处理器
- **水墨风格 UI** - 传统文化视觉设计

## 功能特性

### 小程序端
1. **首页展示**
   - 水墨风格头部设计
   - 地市筛选（江苏 13 地市）
   - 搜索功能
   - 下拉刷新、上拉加载

2. **非遗详情**
   - 项目基本信息
   - 图文详情
   - 传承人信息
   - 地理位置展示

3. **数据可视化**
   - 各地市非遗数量分布（柱状图）
   - 保护级别分布统计
   - 非遗类别分布

4. **数据管理**
   - 增删改查功能
   - 分页列表展示
   - 表单编辑

### 后端 API
- `GET /api/ich/page` - 分页查询
- `GET /api/ich/{id}` - 根据 ID 查询
- `POST /api/ich` - 新增
- `PUT /api/ich` - 更新
- `DELETE /api/ich/{id}` - 删除
- `GET /api/ich/city/stats` - 地市统计
- `GET /api/ich/category/stats` - 类别统计
- `GET /api/ich/map/data` - 地图数据
- `GET /api/ich/cities` - 地市列表

## 快速开始

### 1. 数据库配置

```bash
# 创建数据库并导入数据
mysql -u root -p < backend/src/main/resources/schema.sql
```

### 2. 后端启动

```bash
cd backend
# 修改 application.yml 中的数据库配置
mvn spring-boot:run
```

### 3. 前端运行

```bash
# 使用 HBuilderX 打开 frontend 目录
# 或使用命令行（需安装 uni-app CLI）
npm install
npm run dev:mp-weixin  # 微信小程序
npm run dev:h5         # H5
```

## 配置说明

### 数据库配置 (application.yml)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/jiangsu_ich?...
    username: root
    password: your_password
```

### 接口地址配置 (frontend/utils/request.js)
```javascript
const BASE_URL = 'http://localhost:8080'
// 生产环境请修改为实际域名
```

## 数据示例

项目内置了江苏 13 地市的代表性非遗项目数据，包括：
- 南京市：金陵刻经、南京云锦、秦淮灯会
- 苏州市：昆曲、苏绣、宋锦、评弹
- 无锡市：惠山泥人、宜兴紫砂
- 扬州市：扬州剪纸、扬州漆器、富春茶点
- 等其他地市共 30+ 项非遗数据

## 设计风格

整体采用**水墨风格**设计：
- 主色调：墨黑 (#2c3e50)、宣纸白 (#f5f5f0)
- 辅助色：印泥红 (#c0392b)
- 设计元素：渐变墨色、传统纹样意境

## 注意事项

1. 首次运行请先执行 SQL 脚本初始化数据库
2. 确保 MySQL 服务已启动
3. 前后端端口默认分别为 8080 和小程序默认端口
4. 图片资源可自行替换到 static 目录

## License

MIT
