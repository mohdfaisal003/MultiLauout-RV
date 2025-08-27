package com.mohd.rv

import android.icu.util.Calendar
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.mohd.rv.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var chatAdapter: ChatAdapter
    private val chatList = mutableListOf<ChatList>()
    private var chatFlag = 0
    private var messageCounter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        chatAdapter = ChatAdapter(this)
        binding.recyclerView.layoutManager = LinearLayoutManager(this,LinearLayoutManager.VERTICAL, false)
        binding.recyclerView.adapter = chatAdapter

        binding.sendBtn.setOnClickListener {
            when(chatFlag) {
                0 -> {
                    chatList.add(ChatList.Sender(messageCounter, binding.messageEt.text.toString(), currentTime()))
                    chatFlag = 1
                }
                else -> {
                    chatList.add(ChatList.Receiver(messageCounter, binding.messageEt.text.toString(), currentTime()))
                    chatFlag = 0
                }
            }
            chatAdapter.updateMessages(messageCounter,chatList)
            messageCounter++
        }
    }

    private fun currentTime(): String {
        val currentTime = Calendar.getInstance().time
        val ssf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        return ssf.format(currentTime)
    }
}