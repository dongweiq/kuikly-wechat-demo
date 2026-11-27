package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/** 个人资料页：头像、名字、微信号、地区、个性签名，全部是写死的数据。 */
@Page("WeChatProfilePage", supportInLocal = true)
internal class ProfilePage : Pager() {

    override fun body(): ViewBuilder {
        val ctx = this
        return {
            navBar(ctx, "个人信息").invoke(this)
            View {
                attr {
                    flexDirectionColumn()
                    backgroundColor(WX_BG)
                    flex(1f)
                }
                View {
                    attr {
                        height(72f)
                        flexDirectionRow()
                        alignItemsCenter()
                        backgroundColor(Color.WHITE)
                        paddingLeft(16f)
                        paddingRight(16f)
                    }
                    Text {
                        attr {
                            flex(1f)
                            text("头像")
                            fontSize(16f)
                            color(WX_DARK_TEXT)
                        }
                    }
                    avatarBlock(WeChatData.myName, 0xFF07C160, 56f).invoke(this)
                    Text {
                        attr {
                            text(">")
                            fontSize(16f)
                            color(Color(0xFFC7C7CC))
                            marginLeft(12f)
                        }
                    }
                }
                sectionGap().invoke(this)
                menuRow(ctx, "名字", sub = WeChatData.myName, onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "名字", desc = "名字一年只能改一次（演示页面）")
                }).invoke(this)
                menuRow(ctx, "微信号", sub = WeChatData.myWechatId, onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "微信号", desc = "微信号一年只能改一次（演示页面）")
                }).invoke(this)
                menuRow(ctx, "地区", sub = WeChatData.myRegion, onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "地区", desc = "选择你的地区（演示页面）")
                }).invoke(this)
                menuRow(ctx, "个性签名", sub = WeChatData.mySign, onClick = {
                    openWeChatPage(ctx, "WeChatSimplePage", title = "个性签名", desc = "写一句介绍自己的话（演示页面）")
                }).invoke(this)
            }
        }
    }
}
