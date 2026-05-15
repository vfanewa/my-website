1. 项目概况 (Project Overview)
目标：构建一个包含个人简介、项目展示和技术博客的响应式个人主页 。  
背景：本网页为算法基础课程大作业，核心是展示 AI Agent 辅助编程的协作过程 。  
核心功能：个人信息展示、项目陈列、技术博客列表及正文页 。

2.开发指令 (Development Commands)
本地预览：使用 Python 内置服务器 python -m http.server 8000。
版本管理：使用 Git 进行管理，每完成一个功能模块（如：完成 Header 编写）需提交一次 Commit 。  
代码规范检查：所有 HTML/CSS 需符合 W3C 标准，确保在 Chrome、Edge 和 Safari 中显示一致 。

3. 技术栈与设计规范 (Tech Stack & Design)
技术栈：HTML5, Tailwind CSS (CDN 引入), 原生 JavaScript。
视觉风格：
    采用学术简约风，主色建议为米黄色。
    响应式布局：必须适配手机、平板和桌面端（使用 Tailwind 的 md: 和 lg: 前缀） 。
目录结构：
/index.html：主页。
/blog/：存放博客 Markdown 或 HTML 文件 。  
/assets/：存放图片 (/images) 和样式表 (/css)。
/projects/存放一些项目

4. 验收清单 (Acceptance Checklist)   
首页是否包含个人介绍、学习方向和博客入口？   
页面在移动端是否会出现布局错位？   
博客页面是否能从首页直接跳转？   
是否已通过 Git 记录了完整的开发迭代过程？