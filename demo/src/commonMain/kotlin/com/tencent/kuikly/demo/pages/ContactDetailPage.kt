package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/** 联系人详情页：头像、名字、微信号、地区；发消息进聊天页，其余行是静态页。 */
@Page("WeChatContactPage", supportInLocal = true)
internal class ContactDetailPage : Pager() {

    private var contactName: String = ""

    override fun created() {
        super.created()
        contactName = pageData.params.optString("name", "")
    }

    override fun body(): ViewBuilder {
        val ctx = this
        val contact = WeChatData.contactByName(ctx.contactName)
        val color = contact?.color ?: 0xFF07C160
        val wechatId = contact?.wechatId ?: ""
        val region = contact?.region ?: ""
        return {
            navBar(ctx, ctx.contactName).invoke(this)
            View {
                attr {
                    flexDirectionColumn()
                    alignItemsCenter()
                    backgroundColor(Color.WHITE)
                    paddingTop(24f)
                    paddingBottom(24f)
                }
                avatarBlock(ctx.contactName, color, 72f).invoke(this)
                Text {
                    attr {
                        text(ctx.contactName)
                        fontSize(20f)
                        fontWeightBold()
                        color(WX_DARK_TEXT)
                        marginTop(12f)
                    }
                }
                Text {
                    attr {
                        text("微信号：" + wechatId)
                        fontSize(14f)
                        color(WX_GRAY_TEXT)
                        marginTop(6f)
                    }
                }
                Text {
                    attr {
                        text("地区：" + region)
                        fontSize(14f)
                        color(WX_GRAY_TEXT)
                        marginTop(4f)
                    }
                }
            }
            sectionGap().invoke(this)
            menuRow(ctx, "设置备注和标签", onClick = {
                openWeChatPage(ctx, "WeChatSimplePage", title = "设置备注和标签", desc = "给这位联系人加备注、分组（演示页面）")
            }).invoke(this)
            menuRow(ctx, "朋友权限", onClick = {
                openWeChatPage(ctx, "WeChatSimplePage", title = "朋友权限", desc = "仅聊天、朋友圈权限设置（演示页面）")
            }).invoke(this)
            sectionGap().invoke(this)
            View {
                attr {
                    margin(16f)
                    height(48f)
                    borderRadius(8f)
                    backgroundColor(WX_GREEN)
                    allCenter()
                }
                event {
                    click {
                        openWeChatPage(ctx, "WeChatChatPage", name = ctx.contactName)
                    }
                }
                Text {
                    attr {
                        text("发消息")
                        color(Color.WHITE)
                        fontSize(17f)
                    }
                }
            }
            menuRow(ctx, "音视频通话", onClick = {
                openWeChatPage(ctx, "WeChatSimplePage", title = "音视频通话", desc = "语音 / 视频通话（演示页面，未接入通话）")
            }).invoke(this)
        }
    }
}
