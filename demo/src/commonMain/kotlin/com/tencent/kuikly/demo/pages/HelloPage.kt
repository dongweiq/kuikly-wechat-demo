package com.tencent.kuikly.demo.pages

import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.base.ViewRef
import com.tencent.kuikly.core.module.RouterModule
import com.tencent.kuikly.core.nvi.serialization.json.JSONObject
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.reactive.handler.observable
import com.tencent.kuikly.core.views.Image
import com.tencent.kuikly.core.views.PageList
import com.tencent.kuikly.core.views.PageListView
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

/**
 * 微信主界面：入口页名固定为 "router"（三个宿主壳默认打开的页）。
 * 底部 4 个 Tab（微信 / 通讯录 / 发现 / 我），Tab 内容用 PageList 横向分页承载，
 * 写法照抄官方 demo 的 AppTabPage：PageList + 自定义底栏，点底栏切页。
 * 各 Tab 的内容在 WeChatTabs.kt 里，二级页各自是独立的 @Page。
 */
@Page("router", supportInLocal = true)
internal class HelloPage : Pager() {

    private var selectedTabIndex: Int by observable(0)
    private var pageListRef: ViewRef<PageListView<*, *>>? = null

    override fun body(): ViewBuilder {
        val ctx = this
        return {
            View {
                attr {
                    height(pagerData.statusBarHeight)
                    backgroundColor(Color.WHITE)
                }
            }
            PageList {
                ref {
                    ctx.pageListRef = it
                }
                attr {
                    flexDirectionRow()
                    pageItemWidth(pagerData.pageViewWidth)
                    pageItemHeight(pagerData.pageViewHeight - pagerData.statusBarHeight - TAB_BAR_HEIGHT)
                    defaultPageIndex(0)
                    showScrollerIndicator(false)
                    scrollEnable(false)
                    keepItemAlive(true)
                }
                chatTab(ctx).invoke(this)
                contactsTab(ctx).invoke(this)
                discoverTab(ctx).invoke(this)
                meTab(ctx).invoke(this)
            }
            View {
                attr {
                    height(1f)
                    backgroundColor(WX_LINE)
                }
            }
            View {
                attr {
                    height(TAB_BAR_HEIGHT)
                    flexDirectionRow()
                    backgroundColor(Color(0xFFF7F7F7))
                }
                ctx.tabItem(ctx, 0, "💬", "微信").invoke(this)
                ctx.tabItem(ctx, 1, "👥", "通讯录").invoke(this)
                ctx.tabItem(ctx, 2, "🧭", "发现").invoke(this)
                ctx.tabItem(ctx, 3, "👤", "我").invoke(this)
            }
        }
    }

    private fun tabItem(ctx: HelloPage, index: Int, icon: String, label: String): ViewBuilder {
        return {
            View {
                attr {
                    flex(1f)
                    allCenter()
                }
                event {
                    click {
                        ctx.selectedTabIndex = index
                        ctx.pageListRef?.view?.scrollToPageIndex(index)
                    }
                }
                Text {
                    attr {
                        text(icon)
                        fontSize(24f)
                    }
                }
                Text {
                    attr {
                        text(label)
                        fontSize(11f)
                        color(if (index == ctx.selectedTabIndex) WX_GREEN else WX_GRAY_TEXT)
                        marginTop(2f)
                    }
                }
            }
        }
    }

    companion object {
        const val TAB_BAR_HEIGHT = 64f
    }
}

/**
 * 打开微信 Demo 里的二级页。参数用 JSONObject 传，目标页在 created() 里
 * 用 pageData.params.optString("name" / "title" / "desc") 取，写法同官方 RouterModule。
 */
internal fun openWeChatPage(pager: Pager, pageName: String, title: String = "", desc: String = "", name: String = "") {
    val params = JSONObject()
    if (title.isNotEmpty()) {
        params.put("title", title)
    }
    if (desc.isNotEmpty()) {
        params.put("desc", desc)
    }
    if (name.isNotEmpty()) {
        params.put("name", name)
    }
    pager.acquireModule<RouterModule>(RouterModule.MODULE_NAME).openPage(pageName, params)
}

internal fun closeWeChatPage(pager: Pager) {
    pager.acquireModule<RouterModule>(RouterModule.MODULE_NAME).closePage()
}
