package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.views.List
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/** 设置页：账号与安全、新消息通知、隐私、通用、帮助与反馈、关于微信等静态行。 */
@Page("WeChatSettingsPage", supportInLocal = true)
internal class SettingsPage : Pager() {

    override fun body(): ViewBuilder {
        val ctx = this
        return {
            navBar(ctx, "设置").invoke(this)
            List {
                attr {
                    flex(1f)
                    backgroundColor(WX_BG)
                }
                menuRow(ctx, "账号与安全", onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "账号与安全", desc = "微信号、手机号、密码、登录设备管理（演示页面）")
                }).invoke(this)
                menuRow(ctx, "新消息通知", onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "新消息通知", desc = "接收新消息通知、声音、振动（演示页面）")
                }).invoke(this)
                menuRow(ctx, "隐私", onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "隐私", desc = "通讯录、朋友圈权限管理（演示页面）")
                }).invoke(this)
                sectionGap().invoke(this)
                menuRow(ctx, "通用", onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "通用", desc = "语言、字体大小、存储空间（演示页面）")
                }).invoke(this)
                menuRow(ctx, "帮助与反馈", onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "帮助与反馈", desc = "常见问题、意见反馈（演示页面）")
                }).invoke(this)
                menuRow(ctx, "关于微信", onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "关于微信", desc = "微信 8.0.60（演示版本）")
                }).invoke(this)
                sectionGap().invoke(this)
                View {
                    attr {
                        height(56f)
                        backgroundColor(Color.WHITE)
                        allCenter()
                    }
                    event {
                        click {
                            openWeChatPage(ctx, "WeChatSimplePage", title = "退出登录", desc = "演示页面，未接入账号系统")
                        }
                    }
                    Text {
                        attr {
                            text("退出登录")
                            fontSize(16f)
                            color(WX_RED)
                        }
                    }
                }
            }
        }
    }
}
