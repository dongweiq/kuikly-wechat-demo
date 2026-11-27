package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/**
 * 通用静态页：发现 / 我 / 设置里那些还没单独做的行都跳到这里，
 * 标题和说明通过 openPage 的 params 传进来（key = "title" / "desc"）。
 */
@Page("WeChatSimplePage", supportInLocal = true)
internal class SimplePage : Pager() {

    private var title: String = ""
    private var desc: String = ""

    override fun created() {
        super.created()
        title = pageData.params.optString("title", "")
        desc = pageData.params.optString("desc", "")
    }

    override fun body(): ViewBuilder {
        val ctx = this
        return {
            navBar(ctx, ctx.title).invoke(this)
            View {
                attr {
                    flex(1f)
                    flexDirectionColumn()
                    alignItemsCenter()
                    backgroundColor(WX_BG)
                    paddingTop(80f)
                }
                avatarBlock(ctx.title.ifEmpty { "微" }, 0xFF07C160, 80f).invoke(this)
                Text {
                    attr {
                        text(ctx.title)
                        fontSize(20f)
                        fontWeightBold()
                        color(WX_DARK_TEXT)
                        marginTop(24f)
                    }
                }
                Text {
                    attr {
                        text(ctx.desc)
                        fontSize(15f)
                        color(WX_GRAY_TEXT)
                        marginTop(12f)
                        textAlignCenter()
                        marginLeft(32f)
                        marginRight(32f)
                        lineHeight(22f)
                    }
                }
            }
        }
    }
}
