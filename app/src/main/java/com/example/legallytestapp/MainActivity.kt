package com.example.legallytestapp

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.UUID

class MainActivity : AppCompatActivity() {
    
    private val messages = mutableListOf<ChatMessage>()
    private lateinit var adapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvChat: RecyclerView = findViewById(R.id.rvChat)
        val etMessage: EditText = findViewById(R.id.etMessage)
        val btnSend: ImageButton = findViewById(R.id.btnSend)

        adapter = ChatAdapter(messages)
        rvChat.layoutManager = LinearLayoutManager(this)
        rvChat.adapter = adapter

        // Add dummy welcome message
        messages.add(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Hello! I am Legally AI. How can I help you with your legal questions today?",
                isUser = false
            )
        )
        adapter.notifyItemInserted(messages.size - 1)

        btnSend.setOnClickListener {
            val text = etMessage.text.toString().trim()
            if (text.isNotEmpty()) {
                messages.add(ChatMessage(UUID.randomUUID().toString(), text, true))
                adapter.notifyItemInserted(messages.size - 1)
                rvChat.scrollToPosition(messages.size - 1)
                etMessage.text.clear()

                // Mock AI response
                rvChat.postDelayed({
                    messages.add(
                        ChatMessage(
                            id = UUID.randomUUID().toString(),
                            text = "I am processing your query. As Legally RAG AI, I analyze documents to provide accurate legal insights.",
                            isUser = false
                        )
                    )
                    adapter.notifyItemInserted(messages.size - 1)
                    rvChat.scrollToPosition(messages.size - 1)
                }, 1000)
            }
        }
    }
}