package com.tencent.kuikly.demo.pages

/**
 * 微信 Demo 的全部演示数据：写死在代码里，不联网、不读本地存储。
 * 头像颜色是色值，界面上用彩色圆块 + 首字渲染，不加载任何图片。
 */
internal data class ChatSession(
    val name: String,
    val color: Long,
    val lastMsg: String,
    val time: String,
    val unread: Int
)

internal data class ChatMessage(
    val fromMe: Boolean,
    val text: String,
    val time: String
)

internal data class Contact(
    val name: String,
    val color: Long,
    val wechatId: String,
    val region: String,
    val group: String
)

internal data class MomentComment(
    val name: String,
    val text: String
)

internal data class Moment(
    val name: String,
    val color: Long,
    val text: String,
    val time: String,
    val imageColors: List<Long>,
    val likes: List<String>,
    val comments: List<MomentComment>
)

internal object WeChatData {

    const val myName = "洪河"
    const val myWechatId = "honghe2026"
    const val myRegion = "北京"
    const val mySign = "生活就像海洋，只有意志坚强的人才能到达彼岸"

    val chats = listOf(
        ChatSession("妈妈", 0xFFF0A030, "记得按时吃饭，天冷加衣服", "14:32", 3),
        ChatSession("爸爸", 0xFF5B8DEF, "今天去医院复查，医生说恢复得不错", "13:05", 0),
        ChatSession("工作群", 0xFF7C4DFF, "张伟：明天的会改到下午三点", "12:48", 12),
        ChatSession("王小明", 0xFF07C160, "周末去爬山吗？", "11:20", 1),
        ChatSession("李华", 0xFFEF5350, "照片发你了，看看", "昨天", 0),
        ChatSession("陈静", 0xFF26A69A, "新歌分享给你了", "昨天", 0),
        ChatSession("张伟", 0xFFFF7043, "方案我改了一版，你看下", "昨天", 5),
        ChatSession("刘洋", 0xFFAB47BC, "哈哈，这个视频太有意思了", "前天", 0)
    )

    val contacts = listOf(
        Contact("阿杰", 0xFF5B8DEF, "ajie88", "广东 深圳", "A"),
        Contact("白露", 0xFFEF5350, "bailu_lu", "浙江 杭州", "B"),
        Contact("爸爸", 0xFF5B8DEF, "baba", "北京", "B"),
        Contact("陈静", 0xFF26A69A, "chenjing", "上海", "C"),
        Contact("李华", 0xFFF0A030, "lihua1990", "北京", "L"),
        Contact("刘洋", 0xFFAB47BC, "liuyang", "四川 成都", "L"),
        Contact("妈妈", 0xFFF0A030, "mama", "北京", "M"),
        Contact("王小明", 0xFF07C160, "xiaoming_w", "北京", "W"),
        Contact("张伟", 0xFFFF7043, "zhangwei", "江苏 南京", "Z"),
        Contact("赵磊", 0xFF7C4DFF, "zhaolei", "山东 青岛", "Z"),
        Contact("周涛", 0xFF26A69A, "zhoutao", "湖北 武汉", "Z")
    )

    val moments = listOf(
        Moment(
            "李华", 0xFFF0A030, "今天天气真好，出来走走，顺便拍了几张。",
            "2小时前",
            listOf(0xFF5B8DEF, 0xFF7C4DFF),
            listOf("王小明", "张伟"),
            listOf(MomentComment("王小明", "同去同去，下次叫我"))
        ),
        Moment(
            "王小明", 0xFF07C160, "新入手的相机，画质绝了，随手拍都是大片。",
            "5小时前",
            listOf(0xFFEF5350, 0xFFF0A030, 0xFF26A69A),
            listOf("刘洋"),
            listOf()
        ),
        Moment(
            "陈静", 0xFF26A69A, "周末爬山，有人一起吗？",
            "昨天",
            listOf(0xFFAB47BC),
            listOf(),
            listOf(MomentComment("赵磊", "算我一个"), MomentComment("李华", "带我一个"))
        )
    )

    fun chatHistory(name: String): List<ChatMessage> = when (name) {
        "妈妈" -> listOf(
            ChatMessage(false, "儿子，吃饭了吗？", "14:20"),
            ChatMessage(true, "吃了，妈你放心", "14:25"),
            ChatMessage(false, "记得按时吃饭，天冷加衣服", "14:32")
        )
        "工作群" -> listOf(
            ChatMessage(false, "张伟：明天的会改到下午三点", "12:40"),
            ChatMessage(false, "李华：收到", "12:45"),
            ChatMessage(true, "收到，我准时参加", "12:48")
        )
        else -> listOf(
            ChatMessage(false, "在吗？", "11:02"),
            ChatMessage(true, "在，怎么了？", "11:05"),
            ChatMessage(false, "周末去爬山吗？", "11:20")
        )
    }

    fun contactByName(name: String): Contact? =
        contacts.firstOrNull { it.name == name }
            ?: chats.firstOrNull { it.name == name }?.let {
                Contact(it.name, it.color, "wxid_${it.name}", "北京", "")
            }
}
