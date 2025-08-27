package com.mohd.rv

sealed class ChatList {
    data class Sender(val position: Int = 0, val message: String? = "", val time: String? = ""): ChatList()
    data class Receiver(val position: Int = 0, val message: String? = "", val time: String? = ""): ChatList()
}