# kuikly-wechat-demo — 微信 Demo（KuiklyUI）

用腾讯 KuiklyUI 做的微信 Demo：UI 与业务逻辑一份 Kotlin 代码，跑在
Android / iOS / 鸿蒙三端。数据全是写死的固定数据，只做展示，没有后端、
没有登录，打开就是微信主界面。

## 有什么页面

底部 4 个 Tab，点底栏切换：

- **微信**：8 条会话（头像、名字、最后一条消息、时间、未读角标），点进去是聊天页（消息气泡、输入框，发消息本地追加显示）
- **通讯录**：新的朋友 / 群聊 / 标签 / 公众号 + 按字母分组的 11 位联系人，点进去是联系人详情
- **发现**：朋友圈 / 扫一扫 / 摇一摇 / 搜一搜 / 小程序等行，朋友圈页完整做了（3 条动态、点赞评论）
- **我**：头像、名字、微信号，钱包 / 收藏 / 相册 / 设置等行，设置页和个人资料页都做了

## 工程结构

```
kuikly-wechat-demo/                   # KuiklyUI 官方仓库为底，demo 模块换成微信 Demo
├── demo/                            # ★ 业务代码模块：所有页面都写在这里
│   └── src/commonMain/kotlin/com/tencent/kuikly/demo/pages/
│       ├── HelloPage.kt            # ★ 入口页（注册名 "router"，里面是 4 个 Tab 的容器）
│       ├── WeChatData.kt           # 写死的会话、联系人、朋友圈数据
│       ├── WeChatWidgets.kt        # 头像、会话行等共用组件
│       ├── WeChatTabs.kt           # 4 个 Tab 页
│       ├── ChatPage.kt             # 聊天页
│       ├── ContactDetailPage.kt    # 联系人详情页
│       ├── MomentsPage.kt          # 朋友圈页
│       ├── SettingsPage.kt         # 设置页
│       ├── ProfilePage.kt          # 个人资料页
│       └── SimplePage.kt           # 其余行的静态占位页
├── core/                            # KuiklyUI 框架核心（别动）
├── core-render-android/             # Android 渲染器（别动）
├── core-render-ios/                 # iOS 渲染器（别动）
├── core-render-ohos/                # 鸿蒙渲染器（别动）
├── compose/                         # Compose DSL（别动）
├── androidApp/                      # ★ Android 壳：包名、启动 Activity
├── iosApp/                          # ★ iOS 壳：Xcode 工程 + Podfile
├── ohosApp/                         # ★ 鸿蒙壳：DevEco Studio 工程
└── .github/workflows/ios-build.yml  # ★ GitHub Actions：编 iOS 模拟器版
```

三个壳（androidApp / iosApp / ohosApp）没有改过，都是官方原样。
包名还是官方 Demo 的 `com.tencent.kuikly.android.demo`，正式做产品时再改。

## 页面在哪改

- 改数据：`WeChatData.kt`（会话、联系人、朋友圈都是写死在这里的）
- 改页面：在 `pages/` 目录改对应的 `XxxPage.kt`，新页面照着写，类上加
  `@Page("页面名")` 注解，KSP 会自动把它注册进各端入口。入口页固定叫
  `"router"` 才能被三个壳默认打开，所以 HelloPage 注册的是
  `@Page("router", supportInLocal = true)`。

## Android 构建（在 Phoenix 服务器上）

服务器已有环境：JDK 17、Android SDK、Gradle（见 `~/kmp-env/env.sh`）。

```bash
ssh phoenix-us
source ~/kmp-env/env.sh
cd ~/kmp-env/kuikly/honghe-app
./gradlew :androidApp:assembleDebug
```

产物：`androidApp/build/outputs/apk/debug/androidApp-debug.apk`（22M）。

注意：到 Phoenix 的 SSH 会话约 270 秒会被断开，但服务器上的进程不会死。
构建时间长时，用 nohup 后台跑并写日志，再用短命令看日志、查 APK，
不要挂着一个 SSH 会话等构建跑完：

```bash
nohup ./gradlew :androidApp:assembleDebug > /tmp/wechat-demo-build.log 2>&1 &
tail -5 /tmp/wechat-demo-build.log
ls -lh androidApp/build/outputs/apk/debug/
```

## iOS：GitHub Actions 自动编

Phoenix 是 ARM64 Linux，Kotlin/Native 没有 linux-aarch64 宿主，iOS 构建在
服务器上编不过。推到 GitHub 后，`.github/workflows/ios-build.yml` 会在
macOS 机器上自动编模拟器版（不签名）：`pod install` → `xcodebuild`，
产物是 `iosApp.app`，在 Actions 的 Artifacts 里下载。

本地有 Mac 时也可以自己编：

```bash
cd iosApp
pod install
```

然后用 Xcode 打开 `iosApp.xcworkspace` 运行。注意：`pod install` 之前要先
跑 `./gradlew :demo:generateDummyFramework`（否则 podspec 会报错）；
若遇脚本读写文件权限报错，在 Xcode → Build Settings 里把
`User Script Sandboxing` 设为 `No`。

真机安装包（.ipa）需要苹果开发者账号签名，另走 archive + ExportOptions 流程。

## 鸿蒙：需要 DevEco Studio + 签名

鸿蒙也不是在 Phoenix 上构建。流程分两步：

1. 编鸿蒙跨端产物（.so）：在 **Mac 或 x86_64 电脑**上，在工程根目录执行
   仓库自带的脚本（基于 Kotlin 2.4.21-KBA-001，默认 Kotlin 2.1.21 配置不用动）：

   ```bash
   ./2.4.21_ohos_demo_build.sh
   ```

   它会跑 `:demo:linkSharedDebugSharedOhosArm64`，把产出的 `libshared.so`
   与 `libshared_api.h` 拷进 `ohosApp/entry/libs/arm64-v8a/` 与
   `ohosApp/entry/src/main/cpp/thirdparty/biz_entry/`。
   （老脚本 `./2.0_ohos_demo_build.sh` 是 Kotlin 2.0.21-KBA-010 的路线，
   新工程用 2.4.21 这条即可。）

2. 打包签名：在 DevEco Studio 5.1.0+（API Version ≥ 18）里打开 `ohosApp`
   目录，完成 sync，连接真机或启动鸿蒙模拟器，在
   `File -> Project Structure -> Signing Configs` 里做签名，再 Run `entry`。

   需要：DevEco Studio 5.1.0+、HarmonyOS SDK、hvigor + ohpm、
   HarmonyOS Next 5.0.0(12)+ 真机或模拟器、华为开发者账号（签名用）。

## 已知限制（先说清楚）

- Phoenix 是 ARM64 服务器：Android 端可完整构建；**iOS 与鸿蒙的 native
  编译（.framework / .so）在服务器上跑不了**，这是 Kotlin/Native 官方的
  宿主限制，不是环境配错了。iOS 走 GitHub Actions，鸿蒙走 Mac / x86_64 电脑。
- 默认 Kotlin 配置是 2.1.21（`settings.gradle.kts` 指向
  `build.2.1.21.gradle.kts`）；鸿蒙那条 2.4.21-KBA 线只在跑
  `2.4.21_ohos_demo_build.sh` 时才启用，平时不用动。
- 搜索框、+ 号、发现里除朋友圈外的行、我 Tab 的服务 / 收藏 / 相册等都只
  是静态占位页；Tab 只能点底栏切换，不能左右滑；Tab 图标是 emoji 字形，
  不是微信那种线条图标；没有登录；聊天里发的消息退出重进就没了，不保存。

## 下一步（按顺序）

1. 改包名 / 应用名：改 `androidApp` 的 applicationId 与 manifest、
   `iosApp` 的 Bundle ID、`ohosApp` 的 bundleName，三端保持一致。
2. 有苹果开发者账号后，打真机 .ipa；有鸿蒙真机 + 华为开发者账号后，
   按上文跑通鸿蒙签名打包。

上游文档：https://kuikly.tds.qq.com/QuickStart/hello-world.html
官方仓库：https://github.com/Tencent-TDS/KuiklyUI
