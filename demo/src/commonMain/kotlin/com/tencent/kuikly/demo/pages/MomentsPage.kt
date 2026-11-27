package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.directives.vif
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.views.List
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/** 朋友圈页：顶部封面 + 3 条动态（头像、名字、文字、彩色块配图、时间、点赞评论）。 */
@Page("WeChatMomentsPage", supportInLocal = true)
internal class MomentsPage : Pager() {

    override fun body(): ViewBuilder {
        val ctx = this
        return {
            navBar(ctx, "朋友圈").invoke(this)
            List {
                attr {
                    flex(1f)
                    backgroundColor(Color.WHITE)
                }
                View {
                    attr {
                        height(180f)
                        backgroundColor(Color(0xFF4A90A4))
                        allCenter()
                    }
                    Text {
                        attr {
                            text("朋友圈")
                            color(Color.WHITE)
                            fontSize(24f)
                            fontWeightBold()
                        }
                    }
                }
                View {
                    attr {
                        flexDirectionRow()
                        alignItemsCenter()
                        backgroundColor(Color.WHITE)
                        padding(12f)
                    }
                    avatarBlock(WeChatData.myName, 0xFF07C160, 44f).invoke(this)
                    Text {
                        attr {
                            text(WeChatData.myName)
                            fontSize(16f)
                            fontWeightBold()
                            color(WX_DARK_TEXT)
                            marginLeft(12f)
                            flex(1f)
                        }
                    }
                    Text {
                        attr {
                            text("拍照 📷")
                            fontSize(14f)
                            color(WX_BLUE_NAME)
                        }
                    }
                }
                dividerLine().invoke(this)
                for (moment in WeChatData.moments) {
                    View {
                        attr {
                            flexDirectionColumn()
                            padding(12f)
                        }
                        View {
                            attr {
                                flexDirectionRow()
                            }
                            avatarBlock(moment.name, moment.color, 40f).invoke(this)
                            View {
                                attr {
                                    flex(1f)
                                    marginLeft(12f)
                                    flexDirectionColumn()
                                }
                                Text {
                                    attr {
                                        text(moment.name)
                                        fontSize(15f)
                                        fontWeightBold()
                                        color(WX_BLUE_NAME)
                                    }
                                }
                                Text {
                                    attr {
                                        text(moment.text)
                                        fontSize(15f)
                                        color(WX_DARK_TEXT)
                                        marginTop(4f)
                                        lineHeight(20f)
                                    }
                                }
                                View {
                                    attr {
                                        flexDirectionRow()
                                        marginTop(8f)
                                    }
                                    for (imageColor in moment.imageColors) {
                                        View {
                                            attr {
                                                size(90f, 90f)
                                                backgroundColor(Color(imageColor))
                                                borderRadius(4f)
                                                marginRight(6f)
                                            }
                                        }
                                    }
                                }
                                Text {
                                    attr {
                                        text(moment.time)
                                        fontSize(12f)
                                        color(WX_GRAY_TEXT)
                                        marginTop(8f)
                                    }
                                }
                                vif({ moment.likes.isNotEmpty() }) {
                                    Text {
                                        attr {
                                            text("♥ " + moment.likes.joinToString("，"))
                                            fontSize(13f)
                                            color(WX_BLUE_NAME)
                                            marginTop(6f)
                                        }
                                    }
                                }
                                for (comment in moment.comments) {
                                    View {
                                        attr {
                                            flexDirectionRow()
                                            marginTop(4f)
                                        }
                                        Text {
                                            attr {
                                                text(comment.name + "：")
                                                fontSize(13f)
                                                color(WX_BLUE_NAME)
                                            }
                                        }
                                        Text {
                                            attr {
                                                text(comment.text)
                                                fontSize(13f)
                                                color(WX_DARK_TEXT)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    dividerLine().invoke(this)
                }
            }
        }
    }
}
