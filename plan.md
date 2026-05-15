分阶段实施步骤
阶段 1：骨架与全局样式

新建 index.html：<!DOCTYPE html>、语义化标签（header、main、section、footer）。
通过 CDN 引入 Tailwind；在 <body> 上设米黄背景（如 bg-stone-50 / 自定义浅米色）与深色文字，统一 max-w-* + mx-auto + px-4 控制阅读宽度。

阶段 2：首页区块（内容与导航）
Header：站点标题、导航链接（关于 / 方向 / 博客 / 项目），移动端用 flex 换行或简单汉堡（原生 JS 可选）。
个人基本介绍：一段简介 + 可选头像（assets/images/）。
学习方向 / 兴趣：列表或两列卡片（grid，md:grid-cols-2）。
博客入口：醒目按钮或卡片，文字如「进入博客」，指向 blog/index.html；列表中第一条指向 blog/post1.html（满足「至少第一篇」）。
扩展区：论文列表、开源项目卡片，链接到 projects/index.html 或外部 GitHub（target="_blank" + rel="noopener"）。

阶段 3：博客子站
blog/index.html：文章列表（至少一篇），每条条目标题链到对应正文。
blog/post1.html：第一篇正文（标题、日期、正文段落），风格与首页一致（同一套 Tailwind 类或共用简单页头页脚）。

阶段 4：项目/论文页
projects/index.html：条目含标题、一句话说明、链接（仓库或 PDF 占位说明）。

阶段 5：响应式与浏览器自检
用手机宽度、平板、lg 桌面各测一遍；检查图片 max-w-full、避免横向溢出。
在 Chrome、Edge 各打开一次；若有 Mac/Safari 再测（与 claude.md 一致）。

阶段 6：Git 与提交节奏（课程要求）
初始化仓库后按模块提交，例如：feat: add header and hero、feat: add blog section and links、feat: add first blog post、feat: projects page、style: responsive tweaks。


验收自查（对照 claude.md 第 4 节 + 作业条）
首页是否同时包含：个人介绍、学习/方向、博客入口（且能到第一篇）？
缩小窗口时是否无严重错位、文字是否仍易读？
从首页到 blog/post1.html 是否一次点击可达（或经博客列表再点一次）？
所有站内链接是否为相对路径、离线用 python -m http.server 8000 可完整点通？