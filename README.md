ManaMetalMod Open API (M3OAPI)
<img align="left" alt="Logo" src="img/icon.png" width="128" height="128">
---
[![](https://img.shields.io/badge/Java-8-orange?logo=CoffeeScript)](https://adoptium.net/zh-CN/temurin/releases?version=8)
[![](https://img.shields.io/badge/License-(Non--AI)%20MPL%20v2.0-red)](./LICENSE.txt)
[![](https://img.shields.io/badge/ManaMetalMod-8.0.0-blue)](https://mcmod.cn/class/1111/)
[![](https://www.jitpack.io/v/ManaMetalMod-Open-API/ManaMetalMod-Open-API.svg)](https://www.jitpack.io/#ManaMetalMod-Open-API/ManaMetalMod-Open-API)

## 项目

ManaMetalMod Open API（M3 OpenAPI，M3OAPI）是一个受 MamaMetalMod 官方支持的项目。此项目立项的目的是为能够使得开发者们通过分离式
API 来减少对 ManaMetalMod 原始 Jar 的访问。

## 包结构

M3OAPI 分为两个项目包，而开发者们能给接触到的为 API 包。  
这两个项目包共有三个应用层：API 层，中间层与实现层。

通常而言，开发者仅需关心 API 层提供的接口与核心实现，中间层将会提供实现必要的数据结构，魔术变量与魔术工厂。  
中间层除了会提供魔术工厂外，也会为开发者重新实现 M3 中的特殊数据，例如 M3 重新实现的 PotionEffect。  
非必要情况下，请开发者善用 GameRegistry 取得 M3 注册的常规资料。OAPI 不会完全重新照写 M3 常规资料。

### 运行过程图

![](./img/运行时关联图.png)

## 项目贡献

贡献文档施工中。  
[请阅读此文档](CONTRIBUTING.md)。

### 许可证定义

本项目的 API 项目包签署 Non-AI Mozilla Public License ver-2.0 分发，落实到文件。  
对于贡献者，您提交的代码范本可以由您重新签署与 MPL-2.0（非 Non-AI）兼容的许可证。  
对于开发者，无需直接包含本项目代码到您的代码中，OAPI 的 jar 文件将会捆绑 API 分发。

### 请求开通新的 API

请通过 Issues 提交一份新的 API 开通请求。我们会在合理范围内提供其实现。

## 使用 API

```groovy
repositories {
	maven { url "https://www.jitpack.io" }
}

dependencies {
  compileOnly("com.github.ManaMetalMod-Open-API:ManaMetalMod-Open-API:v0.0.0")
  
  // 可选：放置 OAPI Core，ManaMetalMod 与 Muya，runtimeOnly 即可
  // runtimeOnly("")
}
```

## 计划中支持

- [x] 客制化 M3 效果
- [ ] 客制化 M3 饰品
- [ ] 客制化 M3 NPC 商店的增加与删除
- [ ] 客制化 M3 NPC 商店类型的增加与删除
- [x] [Beta] 状态系统
- [ ] 工作台合成表的增加与删除
- [ ] M3 标签系统的增加与删除
- [ ] 地下城战利品
- [ ] Pineapple Tag 兼容

