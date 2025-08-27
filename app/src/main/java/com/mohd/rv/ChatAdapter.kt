package com.mohd.rv

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.mohd.rv.databinding.RvReceiverLayoutBinding
import com.mohd.rv.databinding.RvSenderLayoutBinding

class ChatAdapter(private val context: Context): Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val SENDER = 0
        const val RECEIVER = 1
    }
    private val chatList = mutableListOf<ChatList>()

    fun updateMessages(position: Int,chatList: List<ChatList>) {
        this.chatList.add(chatList[position])
        notifyItemInserted(position)
        notifyItemRangeChanged(position, chatList.size -1)
    }

    override fun getItemViewType(position: Int): Int {
        return when(chatList[position]) {
            is ChatList.Sender -> SENDER
            is ChatList.Receiver -> RECEIVER
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when(viewType) {
            SENDER -> {
                SenderViewHolder(RvSenderLayoutBinding.inflate(LayoutInflater.from(context),parent, false))
            }
            else -> {
                ReceiverViewHolder(RvReceiverLayoutBinding.inflate(LayoutInflater.from(context),parent, false))
            }
        }
    }

    override fun getItemCount(): Int {
        return chatList.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when(chatList[position]) {
            is ChatList.Sender -> (holder as SenderViewHolder).bind(chatList[position] as ChatList.Sender)
            is ChatList.Receiver -> (holder as ReceiverViewHolder).bind(chatList[position] as ChatList.Receiver)
        }
    }

    class SenderViewHolder(private val binding: RvSenderLayoutBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(chat: ChatList.Sender) {
            binding.timeTv.text = chat.time
            binding.senderMessageTv.text = chat.message
        }
    }

    class ReceiverViewHolder(private val binding: RvReceiverLayoutBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(chat: ChatList.Receiver) {
            binding.timeTv.text = chat.time
            binding.receiverMessageTv.text = chat.message
        }
    }
}