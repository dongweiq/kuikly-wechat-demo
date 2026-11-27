package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.directives.vif
import com.tencent.kuikly.core.views.List
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/**
 * 微信主界面的 4 个 Tab 内容。每个函数返回一个 ViewBuilder，
 * 由 HelloPage 里的 PageList 以 invoke(this) 的方式挂成一页，
 * 写法同官方 demo AppTabPage 的 tabBar()。
 */

/** 微信 Tab：顶栏（微信 / 搜索框 / + 号）+ 会话列表。 */
internal fun chatTab(ctx: HelloPage): ViewBuilder {
    return {
        View {
            attr {
                width(ctx.pagerData.pageViewWidth)
                flexDirectionColumn()
                backgroundColor(Color.WHITE)
            }
            View {
                attr {
                    height(48f)
                    flexDirectionRow()
                    alignItemsCenter()
                    paddingLeft(16f)
                    paddingRight(16f)
                    backgroundColor(Color(0xFFF7F7F7))
                }
                Text {
                    attr {
                        flex(1f)
                        text("微信")
                        fontSize(18f)
                        fontWeightBold()
                        color(Color.BLACK)
                    }
                }
                View {
                    attr {
                        width(110f)
                        height(30f)
                        borderRadius(15f)
                        backgroundColor(Color(0xFFEDEDED))
                        allCenter()
                    }
                    event {
                        click {
                            openWeChatPage(
                                ctx, "WeChatSimplePage",
                                title = "搜索", desc = "搜索聊天记录、联系人、朋友圈（演示页面）"
                            )
                        }
                    }
                    Text {
                        attr {
                            text("🔍 搜索")
                            fontSize(13f)
                            color(WX_GRAY_TEXT)
                        }
                    }
                }
                Text {
                    attr {
                        text("+")
                        fontSize(26f)
                        color(Color.BLACK)
                        marginLeft(16f)
                    }
                    event {
                        click {
                            openWeChatPage(
                                ctx, "WeChatSimplePage",
                                title = "添加朋友", desc = "通过微信号、手机号添加朋友（演示页面）"
                            )
                        }
                    }
                }
            }
            List {
                attr {
                    flex(1f)
                }
                for (chat in WeChatData.chats) {
                    View {
                        attr {
                            flexDirectionColumn()
                        }
                        View {
                            attr {
                                height(68f)
                                flexDirectionRow()
                                alignItemsCenter()
                                paddingLeft(12f)
                                paddingRight(12f)
                                backgroundColor(Color.WHITE)
                            }
                            event {
                                click {
                                    openWeChatPage(ctx, "WeChatChatPage", name = chat.name)
                                }
                            }
                            avatarBlock(chat.name, chat.color, 48f).invoke(this)
                            View {
                                attr {
                                    flex(1f)
                                    marginLeft(12f)
                                    flexDirectionColumn()
                                }
                                Text {
                                    attr {
                                        text(chat.name)
                                        fontSize(16f)
                                        color(WX_DARK_TEXT)
                                    }
                                }
                                Text {
                                    attr {
                                        text(chat.lastMsg)
                                        fontSize(14f)
                                        color(WX_GRAY_TEXT)
                                        lines(1)
                                        marginTop(4f)
                                    }
                                }
                            }
                            View {
                                attr {
                                    flexDirectionColumn()
                                    alignItemsFlexEnd()
                                }
                                Text {
                                    attr {
                                        text(chat.time)
                                        fontSize(12f)
                                        color(WX_GRAY_TEXT)
                                    }
                                }
                                vif({ chat.unread > 0 }) {
                                    View {
                                        attr {
                                            size(18f, 18f)
                                            borderRadius(9f)
                                            backgroundColor(WX_RED)
                                            allCenter()
                                            marginTop(4f)
                                        }
                                        Text {
                                            attr {
                                                text(chat.unread.toString())
                                                fontSize(11f)
                                                color(Color.WHITE)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        dividerLine(72f).invoke(this)
                    }
                }
            }
        }
    }
}

/** 通讯录 Tab：搜索框 + 新的朋友 / 群聊 / 标签 / 公众号 + 按字母分组的联系人。 */
internal fun contactsTab(ctx: HelloPage): ViewBuilder {
    return {
        View {
            attr {
                width(ctx.pagerData.pageViewWidth)
                flexDirectionColumn()
                backgroundColor(Color.WHITE)
            }
            View {
                attr {
                    margin(8f)
                    height(34f)
                    borderRadius(6f)
                    backgroundColor(Color(0xFFEDEDED))
                    allCenter()
                }
                Text {
                    attr {
                        text("🔍 搜索")
                        fontSize(14f)
                        color(WX_GRAY_TEXT)
                    }
                }
            }
            List {
                attr {
                    flex(1f)
                    backgroundColor(Color.WHITE)
                }
                contactFuncRow(ctx, "＋", 0xFF07C160, "新的朋友", "新的朋友请求（演示页面）").invoke(this)
                contactFuncRow(ctx, "👥", 0xFF5B8DEF, "群聊", "加入的群聊列表（演示页面）").invoke(this)
                contactFuncRow(ctx, "🏷", 0xFFF0A030, "标签", "给联系人分组打标签（演示页面）").invoke(this)
                contactFuncRow(ctx, "📢", 0xFF26A69A, "公众号", "关注的公众号（演示页面）").invoke(this)
                sectionGap().invoke(this)
                val grouped = WeChatData.contacts.sortedBy { it.group }.groupBy { it.group }
                for ((letter, list) in grouped) {
                    View {
                        attr {
                            height(28f)
                            flexDirectionRow()
                            alignItemsCenter()
                            paddingLeft(16f)
                            backgroundColor(WX_BG)
                        }
                        Text {
                            attr {
                                text(letter)
                                fontSize(14f)
                                color(WX_GRAY_TEXT)
                            }
                        }
                    }
                    for (contact in list) {
                        View {
                            attr {
                                height(56f)
                                flexDirectionRow()
                                alignItemsCenter()
                                paddingLeft(12f)
                                paddingRight(12f)
                                backgroundColor(Color.WHITE)
                            }
                            event {
                                click {
                                    openWeChatPage(ctx, "WeChatContactPage", name = contact.name)
                                }
                            }
                            avatarBlock(contact.name, contact.color, 40f).invoke(this)
                            Text {
                                attr {
                                    text(contact.name)
                                    fontSize(16f)
                                    color(WX_DARK_TEXT)
                                    marginLeft(12f)
                                }
                            }
                        }
                        dividerLine(64f).invoke(this)
                    }
                }
            }
        }
    }
}

private fun contactFuncRow(ctx: HelloPage, glyph: String, color: Long, title: String, desc: String): ViewBuilder {
    return {
        View {
            attr {
                height(56f)
                flexDirectionRow()
                alignItemsCenter()
                paddingLeft(12f)
                paddingRight(12f)
                backgroundColor(Color.WHITE)
            }
            event {
                click {
                    openWeChatPage(ctx, "WeChatSimplePage", title = title, desc = desc)
                }
            }
            View {
                attr {
                    size(40f, 40f)
                    borderRadius(6f)
                    backgroundColor(Color(color))
                    allCenter()
                }
                Text {
                    attr {
                        text(glyph)
                        fontSize(20f)
                        color(Color.WHITE)
                    }
                }
            }
            Text {
                attr {
                    text(title)
                    fontSize(16f)
                    color(WX_DARK_TEXT)
                    marginLeft(12f)
                    flex(1f)
                }
            }
            Text {
                attr {
                    text(">")
                    fontSize(16f)
                    color(Color(0xFFC7C7CC))
                }
            }
        }
    }
}

/** 发现 Tab：朋友圈 / 扫一扫 / 摇一摇 / 搜一搜 / 看一看 / 小程序 / 视频号 / 游戏。 */
internal fun discoverTab(ctx: HelloPage): ViewBuilder {
    return {
        View {
            attr {
                width(ctx.pagerData.pageViewWidth)
                flexDirectionColumn()
                backgroundColor(WX_BG)
            }
            View {
                attr {
                    height(48f)
                    flexDirectionRow()
                    alignItemsCenter()
                    paddingLeft(16f)
                    backgroundColor(Color(0xFFF7F7F7))
                }
                Text {
                    attr {
                        text("发现")
                        fontSize(18f)
                        fontWeightBold()
                        color(Color.BLACK)
                    }
                }
            }
            List {
                attr {
                    flex(1f)
                    backgroundColor(WX_BG)
                }
                discoverRow(ctx, "朋", 0xFF07C160, "朋友圈", "WeChatMomentsPage", "").invoke(this)
                sectionGap().invoke(this)
                discoverRow(ctx, "扫", 0xFF5B8DEF, "扫一扫", "WeChatSimplePage", "扫码、扫封面（演示页面）").invoke(this)
                discoverRow(ctx, "摇", 0xFF5B8DEF, "摇一摇", "WeChatSimplePage", "摇一摇找人、听歌（演示页面）").invoke(this)
                sectionGap().invoke(this)
                discoverRow(ctx, "搜", 0xFF26A69A, "搜一搜", "WeChatSimplePage", "搜文章、视频、朋友圈（演示页面）").invoke(this)
                discoverRow(ctx, "看", 0xFF26A69A, "看一看", "WeChatSimplePage", "好友在看的文章（演示页面）").invoke(this)
                sectionGap().invoke(this)
                discoverRow(ctx, "小", 0xFF7C4DFF, "小程序", "WeChatSimplePage", "最近使用的小程序（演示页面）").invoke(this)
                sectionGap().invoke(this)
                discoverRow(ctx, "视", 0xFFEF5350, "视频号", "WeChatSimplePage", "好友点赞的视频（演示页面）").invoke(this)
                discoverRow(ctx, "游", 0xFFF0A030, "游戏", "WeChatSimplePage", "小游戏中心（演示页面）").invoke(this)
            }
        }
    }
}

private fun discoverRow(ctx: HelloPage, glyph: String, color: Long, title: String, pageName: String, desc: String): ViewBuilder {
    return {
        View {
            attr {
                height(56f)
                flexDirectionRow()
                alignItemsCenter()
                paddingLeft(12f)
                paddingRight(12f)
                backgroundColor(Color.WHITE)
            }
            event {
                click {
                    if (pageName == "WeChatMomentsPage") {
                        openWeChatPage(ctx, pageName)
                    } else {
                        openWeChatPage(ctx, pageName, title = title, desc = desc)
                    }
                }
            }
            View {
                attr {
                    size(28f, 28f)
                    borderRadius(6f)
                    backgroundColor(Color(color))
                    allCenter()
                }
                Text {
                    attr {
                        text(glyph)
                        fontSize(15f)
                        color(Color.WHITE)
                    }
                }
            }
            Text {
                attr {
                    text(title)
                    fontSize(16f)
                    color(WX_DARK_TEXT)
                    marginLeft(12f)
                    flex(1f)
                }
            }
            Text {
                attr {
                    text(">")
                    fontSize(16f)
                    color(Color(0xFFC7C7CC))
                }
            }
        }
    }
}

/** 我 Tab：头像 + 名字 + 微信号，服务 / 收藏 / 相册 / 卡包 / 表情 / 设置。 */
internal fun meTab(ctx: HelloPage): ViewBuilder {
    return {
        View {
            attr {
                width(ctx.pagerData.pageViewWidth)
                flexDirectionColumn()
                backgroundColor(WX_BG)
            }
            View {
                attr {
                    flexDirectionRow()
                    alignItemsCenter()
                    backgroundColor(Color.WHITE)
                    padding(16f)
                    marginTop(8f)
                }
                event {
                    click {
                        openWeChatPage(ctx, "WeChatProfilePage")
                    }
                }
                avatarBlock(WeChatData.myName, 0xFF07C160, 64f).invoke(this)
                View {
                    attr {
                        flex(1f)
                        marginLeft(16f)
                        flexDirectionColumn()
                    }
                    Text {
                        attr {
                            text(WeChatData.myName)
                            fontSize(18f)
                            fontWeightBold()
                            color(WX_DARK_TEXT)
                        }
                    }
                    Text {
                        attr {
                            text("微信号：" + WeChatData.myWechatId)
                            fontSize(14f)
                            color(WX_GRAY_TEXT)
                            marginTop(6f)
                        }
                    }
                }
                Text {
                    attr {
                        text(">")
                        fontSize(18f)
                        color(Color(0xFFC7C7CC))
                    }
                }
            }
            sectionGap().invoke(this)
            menuRow(ctx, "服务", onClick = {
                openWeChatPage(ctx, "WeChatSimplePage", title = "服务", desc = "钱包、收付款、城市服务（演示页面）")
            }).invoke(this)
            sectionGap().invoke(this)
            menuRow(ctx, "收藏", onClick = {
                openWeChatPage(ctx, "WeChatSimplePage", title = "收藏", desc = "收藏的文章、图片、文件（演示页面）")
            }).invoke(this)
            menuRow(ctx, "相册", onClick = {
                openWeChatPage(ctx, "WeChatSimplePage", title = "相册", desc = "我的朋友圈相册（演示页面）")
            }).invoke(this)
            menuRow(ctx, "卡包", onClick = {
                openWeChatPage(ctx, "WeChatSimplePage", title = "卡包", desc = "会员卡、优惠券（演示页面）")
            }).invoke(this)
            menuRow(ctx, "表情", onClick = {
                openWeChatPage(ctx, "WeChatSimplePage", title = "表情", desc = "我的表情包（演示页面）")
            }).invoke(this)
            sectionGap().invoke(this)
            menuRow(ctx, "设置", onClick = {
                openWeChatPage(ctx, "WeChatSettingsPage")
            }).invoke(this)
        }
    }
}
