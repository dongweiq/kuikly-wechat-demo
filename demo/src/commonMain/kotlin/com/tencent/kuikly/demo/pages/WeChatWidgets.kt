package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.views.Image
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/**
 * 微信 Demo 的公共样式与小组件。样式按微信来：绿 #07C160 点缀、白底、浅灰分隔线。
 * 返回键图标直接复用官方 demo NavigationBar 里那张 base64 白色小箭头，tintColor 染成深色。
 */

internal val WX_GREEN = Color(0xFF07C160)
internal val WX_BG = Color(0xFFF7F7F7)
internal val WX_LINE = Color(0xFFEDEDED)
internal val WX_GRAY_TEXT = Color(0xFF999999)
internal val WX_DARK_TEXT = Color(0xFF1A1A1A)
internal val WX_BLUE_NAME = Color(0xFF576B95)
internal val WX_BUBBLE_GREEN = Color(0xFF95EC69)
internal val WX_RED = Color(0xFFFA5151)

internal const val BACK_CHEVRON =
    "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAsAAAASBAMAAAB/WzlGAAAAElBMVEUAAAAAAAAAAAAAAAAAAAAAAADgKxmiAAAABXRSTlMAIN/PELVZAGcAAAAkSURBVAjXYwABQTDJqCQAooSCHUAcVROCHBiFECTMhVoEtRYA6UMHzQlOjQIAAAAASUVORK5CYII="

/** 彩色圆头像 + 首字，不加载任何图片。 */
internal fun avatarBlock(name: String, color: Long, size: Float): ViewBuilder {
    return {
        View {
            attr {
                size(size, size)
                borderRadius(size / 2f)
                backgroundColor(Color(color))
                allCenter()
            }
            Text {
                attr {
                    text(name.first().toString())
                    color(Color.WHITE)
                    fontSize(size * 0.42f)
                    fontWeightBold()
                }
            }
        }
    }
}

/** 二级页顶栏：状态栏留白 + 44 高标题栏 + 左侧返回箭头，点返回关页。 */
internal fun navBar(pager: Pager, title: String): ViewBuilder {
    return {
        View {
            attr {
                paddingTop(pager.pagerData.statusBarHeight)
                backgroundColor(Color.WHITE)
            }
            View {
                attr {
                    height(44f)
                    allCenter()
                }
                Text {
                    attr {
                        text(title)
                        color(Color.BLACK)
                        fontSize(17f)
                        fontWeightSemiBold()
                    }
                }
            }
            Image {
                attr {
                    absolutePosition(12f + pager.pagerData.statusBarHeight, 12f, 12f, 12f)
                    size(10f, 17f)
                    src(BACK_CHEVRON)
                    tintColor(Color(0xFF1A1A1A))
                }
                event {
                    click {
                        closeWeChatPage(pager)
                    }
                }
            }
        }
    }
}

/** 微信风格的列表行：标题在左，副文案 + 右箭头在右，整行可点。 */
internal fun menuRow(pager: Pager, title: String, sub: String = "", onClick: () -> Unit): ViewBuilder {
    return {
        View {
            attr {
                height(56f)
                flexDirectionRow()
                alignItemsCenter()
                backgroundColor(Color.WHITE)
                paddingLeft(16f)
                paddingRight(16f)
            }
            event {
                click {
                    onClick()
                }
            }
            Text {
                attr {
                    flex(1f)
                    text(title)
                    fontSize(16f)
                    color(WX_DARK_TEXT)
                }
            }
            if (sub.isNotEmpty()) {
                Text {
                    attr {
                        text(sub)
                        fontSize(14f)
                        color(WX_GRAY_TEXT)
                        marginRight(8f)
                    }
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

/** 列表分组之间的 8 高灰色间隔。 */
internal fun sectionGap(): ViewBuilder {
    return {
        View {
            attr {
                height(8f)
                backgroundColor(WX_BG)
            }
        }
    }
}

/** 1 高浅灰分隔线，left 是左侧缩进（微信列表的线从头像右侧开始）。 */
internal fun dividerLine(left: Float = 0f): ViewBuilder {
    return {
        View {
            attr {
                height(1f)
                backgroundColor(WX_LINE)
                marginLeft(left)
            }
        }
    }
}
