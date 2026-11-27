package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.base.ViewRef
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.reactive.handler.observable
import com.tencent.kuikly.core.reactive.handler.observableList
import com.tencent.kuikly.core.views.Input
import com.tencent.kuikly.core.views.InputView
import com.tencent.kuikly.core.views.List
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/**
 * 聊天页：对方 / 自己的消息气泡 + 底部输入框。
 * 消息数据是写死的；点发送只把输入追加到本地列表里显示，不联网。
 * 对方名字通过 openPage 的 params 传进来（key = "name"）。
 */
@Page("WeChatChatPage", supportInLocal = true)
internal class ChatPage : Pager() {

    private var chatName: String = "微信"
    private var messages by observableList<ChatMessage>()
    private var inputText: String by observable("")
    private var inputRef: ViewRef<InputView>? = null

    override fun created() {
        super.created()
        chatName = pageData.params.optString("name", "微信")
        messages.addAll(WeChatData.chatHistory(chatName))
    }

    override fun body(): ViewBuilder {
        val ctx = this
        return {
            navBar(ctx, ctx.chatName).invoke(this)
            List {
                attr {
                    flex(1f)
                    backgroundColor(Color(0xFFEDEDED))
                    padding(8f)
                }
                for (msg in ctx.messages) {
                    if (msg.fromMe) {
                        View {
                            attr {
                                flexDirectionRow()
                                justifyContentFlexEnd()
                                marginTop(8f)
                            }
                            View {
                                attr {
                                    marginRight(8f)
                                    backgroundColor(WX_BUBBLE_GREEN)
                                    borderRadius(8f)
                                    padding(10f)
                                    maxWidth(260f)
                                }
                                Text {
                                    attr {
                                        text(msg.text)
                                        fontSize(16f)
                                        color(Color.BLACK)
                                    }
                                }
                            }
                        }
                    } else {
                        View {
                            attr {
                                flexDirectionRow()
                                alignItemsFlexStart()
                                marginTop(8f)
                            }
                            avatarBlock(ctx.chatName, WeChatData.contactByName(ctx.chatName)?.color ?: 0xFF07C160, 36f).invoke(this)
                            View {
                                attr {
                                    marginLeft(8f)
                                    backgroundColor(Color.WHITE)
                                    borderRadius(8f)
                                    padding(10f)
                                    maxWidth(260f)
                                }
                                Text {
                                    attr {
                                        text(msg.text)
                                        fontSize(16f)
                                        color(Color.BLACK)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            View {
                attr {
                    flexDirectionRow()
                    alignItemsCenter()
                    backgroundColor(Color(0xFFF7F7F7))
                    padding(8f)
                }
                Input {
                    ref {
                        ctx.inputRef = it
                    }
                    attr {
                        flex(1f)
                        height(38f)
                        backgroundColor(Color.WHITE)
                        borderRadius(6f)
                        fontSize(16f)
                        color(Color.BLACK)
                        placeholder("输入消息")
                    }
                    event {
                        textDidChange {
                            ctx.inputText = it.text
                        }
                    }
                }
                View {
                    attr {
                        marginLeft(8f)
                        backgroundColor(WX_GREEN)
                        borderRadius(6f)
                        padding(8f)
                    }
                    event {
                        click {
                            val text = ctx.inputText.trim()
                            if (text.isNotEmpty()) {
                                ctx.messages.add(ChatMessage(true, text, "现在"))
                                ctx.inputText = ""
                                ctx.inputRef?.view?.setText("")
                            }
                        }
                    }
                    Text {
                        attr {
                            text("发送")
                            color(Color.WHITE)
                            fontSize(16f)
                        }
                    }
                }
            }
        }
    }
}
