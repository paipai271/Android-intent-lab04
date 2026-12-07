# 实验四 Android Intent

移动软件开发课程实验工程，围绕 Android **Intent（意图）** 完成两个实验：系统图片选择与预览、隐式 Intent 调用系统应用。

## 一、实验目的

### 实验一：Photo Picker 图片选择与预览

- 理解跨应用 Activity 的启动与交互
- 理解系统图片选择器与隐式 Intent 的关联
- 掌握 Activity 返回结果的基本机制
- 理解 URI 与媒体资源访问的关系
- 了解 Android 的媒体访问隐私保护机制

### 实验二：使用隐式 Intent 调用系统应用

- 理解隐式 Intent 的匹配机制
- 理解 Action、Data、Category 和 MIME Type 的作用
- 掌握应用间交互的基本方式
- 理解目标应用缺失时的异常处理

## 二、开发环境与技术栈

| 项目 | 说明 |
| --- | --- |
| 开发语言 | Java |
| 包名 | `com.example.test4` |
| Android Gradle 插件 | AGP 9.3.0 |
| Gradle | 9.5.0 |
| minSdk / targetSdk / compileSdk | 24 / 37 / 37 |
| JDK | JBR 25（JetBrains Runtime 25.0.2） |
| 主要依赖 | appcompat、material、constraintlayout、activity-ktx |
| 返回结果机制 | Activity Result API（`registerForActivityResult`） |

## 三、工程结构

```
app/src/main/
├── AndroidManifest.xml                 # 页面注册与 <queries> 包可见性声明
├── java/com/example/test4/
│   ├── MainActivity.java                # 实验入口页，跳转两个实验页面
│   ├── PhotoPickerActivity.java         # 实验一：图片选择与预览
│   └── ToolboxActivity.java             # 实验二：隐式 Intent 工具箱
└── res/
    ├── layout/
    │   ├── activity_main.xml            # 入口页布局
    │   ├── activity_photo_picker.xml    # 图片选择页布局
    │   └── activity_toolbox.xml          # 工具箱页布局
    └── values/
        └── strings.xml                  # 页面标题与按钮文案
```

## 四、功能实现

### 1. 入口页 `MainActivity`

工程采用入口页 + 两个独立实验页面的组织方式：

- 按钮「实验一：图片选择与预览」跳转 `PhotoPickerActivity`
- 按钮「实验二：Intent 工具箱」跳转 `ToolboxActivity`

<p align="center">
  <img src="screenshots/entry.png" width="240" alt="应用入口页" />
</p>

### 2. 实验一：图片选择与预览（`PhotoPickerActivity`）

**界面流程**

1. 进入页面后标题为「图片选择」，中间显示占位文字「暂无图片」，按钮为「选择图片」。
2. 点击按钮调起系统图片选择器。
3. 选中图片后返回本页面，在 `ImageView` 中显示该图片，占位文字消失，按钮变为「重新选择」。
4. 再次点击可重新选择，预览内容被新图片替换。

| 初始状态（暂无图片） | 系统图片选择器 | 选图后预览（重新选择） |
| --- | --- | --- |
| <img src="screenshots/picker_empty.png" width="200" alt="图片选择初始状态" /> | <img src="screenshots/picker_selector.png" width="200" alt="系统图片选择器" /> | <img src="screenshots/picker_preview.png" width="200" alt="选图后预览" /> |

**实现要点**

- 使用 Activity Result API 的 `GetContent` 契约，以 `image/*` 类型启动系统选择器，通过回调拿到图片 `Uri`。
- 直接通过 `Uri` 将图片设置到 `ImageView`，不申请存储权限，遵循 Android 媒体访问隐私保护机制。

### 3. 实验二：隐式 Intent 工具箱（`ToolboxActivity`）

页面标题为「Intent 工具箱」，共 7 个按钮，全部使用隐式 Intent（Action + Data/URI + MIME Type），不指定目标包名：

| 按钮 | Intent 构成 | 预期效果 |
| --- | --- | --- |
| 打开网页 | `ACTION_VIEW` + `https` 网址 | 访问指定网址的网页 |
| 打开拨号界面 | `ACTION_DIAL` + `tel:` | 填入指定电话号码，只打开拨号盘，不直接拨打 |
| 编辑短信 | `ACTION_SENDTO` + `smsto:`，预填收件人与正文 | 进入短信编辑界面，不直接发送 |
| 打开地图 | `ACTION_VIEW` + `geo:` 地址查询 | 搜索指定地址的位置 |
| 编辑邮件 | `ACTION_SENDTO` + `mailto:`，预填收件人、主题、正文 | 进入邮件编辑界面 |
| 分享文本 | `ACTION_SEND` + `text/plain`，系统分享面板 | 打开系统分享界面分享文本 |
| 打开系统设置 | `Settings.ACTION_SETTINGS` | 进入设备系统设置页面 |

| 工具箱主页面 | 拨号界面（已填号码，未拨出） |
| --- | --- |
| <img src="screenshots/toolbox.png" width="200" alt="Intent 工具箱主页面" /> | <img src="screenshots/toolbox_dial.png" width="200" alt="拨号界面" /> |

**异常处理**

- 每个操作直接 `startActivity`，捕获 `ActivityNotFoundException`；当设备上没有可处理该 Intent 的应用时，弹出 Toast「没有可处理该操作的应用」，避免应用崩溃。
- `AndroidManifest.xml` 中通过 `<queries>` 声明网页、拨号、短信、邮件、地图、分享等需要可见的 Intent，适配 Android 11（API 30）及以上的包可见性限制。

## 五、运行说明

### 在 Android Studio 中运行

1. 用 Android Studio 打开工程 `D:\Project\Android\test4`，等待 Gradle 同步完成。
2. 确认 **Settings → Build, Execution, Deployment → Build Tools → Gradle** 中的 **Gradle JDK** 为 `jbr-25`（JetBrains Runtime 25.0.2）。
3. 连接模拟器或开启 USB 调试的真机，点击 Run 安装并启动应用。

### 命令行打包

在工程根目录执行（需将 JAVA_HOME 指向 JBR 25）：

```powershell
$env:JAVA_HOME="D:\app\Android\Android studio\jbr"
.\gradlew.bat :app:assembleDebug
```

生成的 APK 位于：

```
app/build/outputs/apk/debug/app-debug.apk
```

## 六、验证清单

- [x] 入口页两个按钮可分别进入实验一、实验二页面
- [x] 实验一：初始显示「暂无图片」，选图后显示预览，按钮变为「重新选择」，再次选图可替换预览
- [x] 实验二：打开网页进入浏览器
- [x] 实验二：拨号界面已填号码但不直接拨出
- [x] 实验二：短信界面已预填收件人与内容但不直接发送
- [x] 实验二：地图搜索指定地址
- [x] 实验二：邮件已预填收件人、主题、正文
- [x] 实验二：弹出系统分享面板
- [x] 实验二：进入系统设置页面
- [x] 缺少对应应用时弹出「没有可处理该操作的应用」提示，不崩溃

## 七、补充说明

- 实验二中的网址、电话号码、地址、邮件收件人、主题与正文为占位数据，集中在 `ToolboxActivity.java` 中，可按需要修改。
- 地图、邮件、短信、浏览器能否打开，取决于设备是否安装了对应应用；未安装时按异常处理逻辑给出提示。
