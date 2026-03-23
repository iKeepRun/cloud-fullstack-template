# Taro Web Template

## 1. 项目概述

### 1.1 项目简介

本项目是基于 Taro 4.1.11 框架开发的多端统一解决方案模板，采用 React + TypeScript 技术栈。通过 Taro 框架，可以实现一次开发，多端运行（H5、小程序、React Native 等）。

### 1.2 技术架构

**核心技术栈：**

- **框架**：Taro 4.1.11（多端统一开发框架）
- **前端框架**：React 18.x
- **语言**：TypeScript 5.x
- **UI 组件库**：@tarojs/components
- **样式方案**：SASS/SCSS（CSS 预处理器）
- **构建工具**：Webpack 5.x
- **编译器**：Babel

**支持的运行环境：**

- H5 Web 应用
- 微信小程序
- 支付宝小程序
- 百度小程序
- QQ 小程序
- 京东小程序
- React Native
- 鸿蒙混合应用

### 1.3 功能特性

- 跨平台开发：支持 8 大主流平台
- TypeScript 支持：完整的类型定义
- HMR 热重载：开发环境实时预览
- 组件化开发：模块化、可复用
- SASS/SCSS：强大的 CSS 预处理器
- 统一配置管理：集中式项目配置
- 环境变量支持：development / test / production

## 2. 环境要求

### 2.1 必需环境

**Node.js 版本：**

- 推荐版本：18.x 或更高
- 最低版本：16.x

**包管理器：**

- npm 8.x 或更高版本（推荐）
- yarn 1.22.x 或更高版本
- pnpm 7.x 或更高版本

##

## 3. 安装与启动流程

### 3.1 环境搭建

**1. 安装 Node.js**

访问 [Node.js 官网](https://nodejs.org/) 下载并安装 18.x 或更高版本。

验证安装：

```bash
node --version
npm --version
```

**2. 配置淘宝镜像（可选，推荐国内用户）**

```bash
npm config set registry https://registry.npmmirror.com
```

### 3.2 依赖安装

```bash
# 进入项目目录
cd c:\Users\Administrator\Desktop\templates\web

# 安装依赖
npm install
```

### 3.3 开发环境配置

**环境变量文件：**

项目根目录包含三个环境配置文件：

- `.env.development` - 开发环境变量
- `.env.test` - 测试环境变量
- `.env.production` - 生产环境变量

### 3.3 SASS/SCSS 配置

本项目已配置 SASS/SCSS 作为样式方案。

**已安装的依赖包：**

- `sass` - SASS 编译器
- `sass-loader` - Webpack SASS 加载器

**使用方式：**

1. 创建 `.scss` 或 `.sass` 样式文件（如 `login.scss`）
2. 在组件中引入：`import './login.scss'`
3. 使用 SASS 特性（变量、嵌套、混合等）

**示例：**

```scss
// login.scss
$primary-color: #667eea;
$secondary-color: #764ba2;

.login-btn {
  background: linear-gradient(135deg, $primary-color 0%, $secondary-color 100%);
  
  &:active {
    transform: scale(0.98);
  }
}
```

**SASS 特性支持：**

- 变量定义和使用
- 选择器嵌套
- 父选择器引用 (&)
- 混合（Mixins）
- 函数（Functions）
- 运算
- 导入（@import）

### 3.5 启动命令

**开发环境启动：**

```bash
# 启动 H5 开发服务器（推荐）
npm run dev:h5

# 启动微信小程序开发模式
npm run dev:weapp

# 启动 React Native 开发模式
npm run dev:rn

# 启动其他平台开发模式
npm run dev:alipay   # 支付宝小程序
npm run dev:swan     # 百度小程序
npm run dev:tt       # 抖音小程序
npm run dev:qq       # QQ 小程序
npm run dev:jd       # 京东小程序
npm run dev:harmony-hybrid  # 鸿蒙混合应用
```

**生产环境构建：**

```bash
# 构建 H5 生产包
npm run build:h5

# 构建微信小程序包
npm run build:weapp

# 构建 React Native 包
npm run build:rn

# 构建其他平台包
npm run build:alipay
npm run build:swan
npm run build:tt
npm run build:qq
npm run build:jd
npm run build:harmony-hybrid
```

**H5 开发服务器默认地址：** <http://localhost:10086/>

### 3.5 开发工具配置

**微信小程序开发：**

需要下载并安装 [微信开发者工具](https://developers.weixin.qq.com/miniprogram/dev/devtools/download.html)，并在项目根目录配置编译后的 `dist` 目录。

**支付宝小程序开发：**

需要下载并安装 [支付宝开发者工具](https://opendocs.alipay.com/mini/ide/download)。

## 4. 模块结构说明

### 4.1 项目目录结构

```
# 启动 H5 开发服务器（推荐）
npm run dev:h5

# 启动微信小程序开发模式
npm run dev:weapp

# 启动 React Native 开发模式
npm run dev:rn

# 启动其他平台开发模式
npm run dev:alipay   # 支付宝小程序
npm run dev:swan     # 百度小程序
npm run dev:tt       # 抖音小程序
npm run dev:qq       # QQ 小程序
npm run dev:jd       # 京东小程序
npm run dev:harmony-hybrid  # 鸿蒙混合应用
```

### 3.6 开发工具配置

### 4. 模块结构说明

### 4.1 项目目录结构

#### 4.1.1 配置模块（config/）

**config/index.ts - 主配置文件**

功能：定义 Taro 编译平台、项目信息、输出路径等核心配置。

关键配置项：

- `projectName`：项目名称
- `date`：项目创建日期
- `designWidth`：设计稿宽度（默认 750）
- `deviceRatio`：设备比例映射
- `sourceRoot`：源码根目录（默认 `src`）
- `outputRoot`：输出根目录（根据平台动态设置）
- `framework`：使用的框架（默认 `react`）
- `compiler`：编译器类型（默认 `webpack5`）

平台特定配置：

- `mini`：小程序平台配置
- `h5`：H5 平台配置
- `rn`：React Native 平台配置

**config/dev.ts - 开发环境配置**

功能：定义开发环境的特定配置，如日志级别、调试选项等。

**config/prod.ts - 生产环境配置**

功能：定义生产环境的特定配置，如代码压缩、混淆选项，以及可选的打包分析工具配置。

#### 4.2.2 源码模块（src/）

**src/app.ts - 应用入口组件**

功能：应用根组件，包含应用生命周期函数和全局状态管理。

生命周期：

- `useLaunch`：应用启动时执行
- `useShow`：应用显示时执行
- `useHide`：应用隐藏时执行

**src/app.config.ts - 应用全局配置**

功能：定义应用的全局配置，包括页面路由、窗口样式等。

配置项：

- `pages`：页面路由列表
- `window`：全局窗口配置（导航栏、背景色等）
- `tabBar`：底部标签栏配置（可选）
- `networkTimeout`：网络超时配置（可选）
- `permission`：权限配置（可选）

**src/app.css - 应用全局样式**

功能：定义应用的全局样式，影响所有页面。

#### 4.1.3 页面模块（src/pages/）

**页面目录结构规范：**

```
# 构建 H5 生产包
npm run build:h5

# 构建微信小程序包
npm run build:weapp

# 构建 React Native 包
npm run build:rn

# 构建其他平台包
npm run build:alipay
npm run build:swan
npm run build:tt
npm run build:qq
npm run build:jd
npm run build:harmony-hybrid
```

**src/pages/index/index.tsx - 首页组件**

功能：首页主组件，展示页面内容。

**src/pages/index/index.config.ts - 首页配置**

功能：定义首页的页面配置，如导航栏标题等。

**src/pages/index/index.css - 首页样式**

功能：定义首页的样式。

### 4.2 配置文件详解

#### 4.2.1 package.json

**关键 scripts：**

- `dev:[platform]`：启动指定平台的开发模式
- `build:[platform]`：构建指定平台的生产包
- `prepare`：Git hooks 初始化
- `new`：创建新页面或组件

**依赖分类：**

- `dependencies`：运行时依赖（Taro 框架、React）
- `devDependencies`：开发依赖（TypeScript、Babel、Webpack）

#### 4.2.2 tsconfig.json

功能：TypeScript 编译配置文件，定义编译选项和路径解析。

关键配置：

- `compilerOptions.paths`：路径别名配置
- `compilerOptions.baseUrl`：基础路径
- `include`：需要编译的文件范围

#### 4.2.3 project.config.json

功能：Taro 项目配置文件，定义项目名称、平台配置等。

## 5. 文件组织规范

### 5.1 代码文件命名规范

**页面文件命名（必须遵循）：**

```
pages/
└── [pageName]/
    ├── [pageName].tsx       # React 组件文件
    ├── [pageName].config.ts # 页面配置（可选）
    └── [pageName].scss      # 页面样式
```

**组件文件命名：**

```
components/
└── [ComponentName]/
    ├── [ComponentName].tsx    # 组件文件
    ├── [ComponentName].scss   # 组件样式（可选）
    └── [ComponentName].config.ts  # 组件配置（可选）
```

**命名规则：**

- 页面目录：kebab-case 或 PascalCase（推荐 PascalCase）
- 组件文件：PascalCase（如 `UserCard.tsx`）
- 样式文件：与组件名一致（如 `UserCard.scss`）
- 工具函数：camelCase（如 `formatDate.ts`）
- 类型定义：PascalCase（如 `UserType.ts`）

### 5.2 目录存放规则

**源码目录（src/）：**

```
src/
├── pages/              # 页面组件
│   ├── index/
│   ├── user/
│   └── [pageName]/
├── components/         # 全局通用组件
│   ├── Button/
│   ├── Card/
│   └── [ComponentName]/
├── utils/              # 工具函数
│   ├── request.ts     # 网络请求
│   ├── storage.ts     # 本地存储
│   └── format.ts      # 格式化工具
├── services/           # 业务服务层
│   ├── user.ts
│   └── order.ts
├── stores/             # 状态管理（可选）
│   └── userStore.ts
├── constants/          # 常量定义
│   ├── api.ts
│   └── config.ts
├── types/             # 类型定义
│   ├── global.d.ts
│   └── [feature].d.ts
├── hooks/             # 自定义 Hooks
│   ├── useUser.ts
│   └── useRequest.ts
├── assets/            # 静态资源
│   ├── images/
│   └── fonts/
├── app.ts             # 应用入口
├── app.scss           # 全局样式
└── app.config.ts      # 全局配置
```

**配置目录（config/）：**

```
config/
├── index.ts           # 主配置文件
├── dev.ts             # 开发配置
├── prod.ts            # 生产配置
└── [platform].ts      # 平台特定配置（可选）
```

**输出目录（自动生成）：**

```
dist/                  # 编译输出目录
├── h5/               # H5 平台输出
├── mini/             # 小程序平台输出
└── rn/               # React Native 输出
```

### 5.3 代码组件集成节点

#### 5.3.1 页面组件集成

新建页面步骤：

1. 在 `src/pages/` 下创建页面目录
2. 创建 `页面名.tsx` 组件文件
3. 创建 `页面名.config.ts` 配置文件
4. 在 `src/app.config.ts` 的 `pages` 数组中添加路由

示例：

```typescript
// src/pages/user/user.tsx
import { View, Text } from '@tarojs/components'
import './user.scss'

export default function User() {
  return (
    <View className='user-container'>
      <Text>用户中心</Text>
    </View>
  )
}
```

```typescript
// src/pages/user/user.config.ts
export default definePageConfig({
  navigationBarTitleText: '用户中心'
})
```

```typescript
// src/app.config.ts
export default defineAppConfig({
  pages: [
    'pages/index/index',
    'pages/user/user'  // 添加新页面路由
  ],
  // ...
})
```

#### 5.3.2 全局组件集成

全局组件放在 `src/components/` 目录，在 `app.ts` 中引入并使用。

#### 5.3.3 样式集成

**全局样式：** 在 `src/app.scss` 中定义

**页面样式：** 在对应页面的 `页面名.scss` 文件中定义

**组件样式：** 在对应组件的 `组件名.scss` 文件中定义

### 5.4 配置集成规范

#### 5.4.1 应用配置（app.config.ts）

```typescript
// src/app.config.ts
export default defineAppConfig({
  pages: [
    // 页面路由列表
  ],
  window: {
    // 窗口配置
  },
  tabBar: {
    // 底部导航配置（可选）
  },
  networkTimeout: {
    // 网络超时配置（可选）
  }
})
```

#### 5.4.2 页面配置（\*.config.ts）

```typescript
// src/pages/index/index.config.ts
export default definePageConfig({
  navigationBarTitleText: '页面标题',
  navigationBarBackgroundColor: '#ffffff',
  enablePullDownRefresh: false,
  onReachBottomDistance: 50
})
```

#### 5.4.3 环境变量配置

环境变量必须以 `TARO_APP_` 前缀开头：

```typescript
// .env.development
TARO_APP_API_BASE_URL=http://localhost:8080/api
TARO_APP_ENV=development
```

在代码中使用：

```typescript
const baseUrl = process.env.TARO_APP_API_BASE_URL
```

## 6. 问题排查章节

### 6.1 常见问题及解决方案

#### 问题 1：npm install 安装失败

**症状：** 执行 `npm install` 时报错或卡住

**解决方案：**

```bash
# 清理 npm 缓存
npm cache clean --force

# 删除 node_modules 和 package-lock.json
rm -rf node_modules package-lock.json

# 重新安装（推荐使用淘宝镜像）
npm install --registry https://registry.npmmirror.com
```

#### 问题 2：H5 开发服务器启动失败

**症状：** 执行 `npm run dev:h5` 后报错或无法访问

**解决方案：**

```bash
# 检查端口占用
netstat -ano | findstr 10086

# 如端口被占用，可修改配置或关闭占用进程
# 或修改 config/index.ts 中的端口配置

# 确保依赖完整
npm install

# 清除缓存后重新启动
npm run dev:h5 -- --reset-cache
```

#### 问题 3：跨域问题

**症状：** H5 开发环境接口请求失败

**解决方案：**

在 `config/index.ts` 中配置代理：

```typescript
h5: {
  devServer: {
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        pathRewrite: {
          '^/api': ''
        }
      }
    }
  }
}
```

#### 问题 4：样式不生效

**症状：** 修改 CSS 文件后页面样式没有变化

**解决方案：**

- 检查选择器是否正确
- 确保样式文件已正确引入
- 清除浏览器缓存
- 重启开发服务器

#### 问题 5：TypeScript 类型错误

**症状：** TypeScript 编译报错

**解决方案：**

```bash
# 确保 tsconfig.json 配置正确
# 重启 IDE 的 TypeScript 服务
# 清理类型缓存
rm -rf node_modules/.cache
```

#### 问题 6：微信小程序无法真机调试

**症状：** 手机预览白屏或报错

**解决方案：**

- 确保微信开发者工具已开启调试模式
- 检查 appid 配置是否正确
- 确认域名白名单配置
- 查看控制台具体错误信息

#### 问题 7：热更新不生效

**症状：** 修改代码后页面未自动刷新

**解决方案：**

- 检查终端是否有编译错误
- 确认 webpack hot reload 配置
- 尝试手动刷新浏览器
- 重启开发服务器

### 6.2 性能优化建议

1. **开启持久化缓存**：在 `config/index.ts` 中设置 `cache: { enable: true }`
2. **使用 CSS Modules**：页面样式较多时可启用 CSS Modules 功能
3. **按需引入组件**：避免引入不必要的 @tarojs/components
4. **优化图片资源**：使用合适的图片格式和压缩工具
5. **合理使用环境变量**：避免在生产包中包含调试代码

### 6.3 调试技巧

**H5 调试：**

- 使用 Chrome DevTools
- 打开 React DevTools
- 查看 Network 面板检查接口请求

**小程序调试：**

- 使用微信开发者工具的调试器
- 查看 AppData 面板检查数据状态
- 使用 console.log 输出调试信息

### 6.4 更多帮助

- **官方文档**：<https://docs.taro.zone/>
- **GitHub Issues**：<https://github.com/nervjs/taro/issues>
- **社区论坛**：<https://taro.club/>

## 7. 更新日志

### v1.1.0 (2026-03-20)

- 移除 Tailwind CSS 4.x 相关依赖
- 删除 `tailwind.config.js` 和 `postcss.config.js` 配置文件
- 清空 `src/app.css` 中的 Tailwind 指令
- 将登录页样式从 CSS 迁移到 SCSS
- 更新项目文档，完全采用 SASS/SCSS 作为样式方案
- 保持原有的精美 UI 设计

### v1.0.2 (2026-03-20)

- 配置 SASS/SCSS 支持
- 安装 `sass` 和 `sass-loader` 依赖包
- 更新文档添加 SASS 使用说明

### v1.0.1 (2026-03-20)

- 集成 Tailwind CSS 4.x 样式框架
- 新增 `tailwind.config.js` 配置文件
- 新增 `postcss.config.js` 配置文件
- 更新 `src/app.css` 引入 Tailwind 指令

### v1.0.0 (2026-03-20)

- 初始化 Taro 项目模板
- 支持 H5、小程序、React Native 等多端开发
- 采用 React 18 + TypeScript 技术栈

