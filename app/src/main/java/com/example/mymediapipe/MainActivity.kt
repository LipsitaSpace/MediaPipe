package com.example.mymediapipe

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var chatEngine: ChatEngine
    private lateinit var inputEditText: EditText
    private lateinit var sendButton: Button
    private lateinit var outputTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputEditText = findViewById(R.id.inputEditText)
        sendButton = findViewById(R.id.sendButton)
        outputTextView = findViewById(R.id.outputTextView)

        chatEngine = ChatEngine(this)

        sendButton.setOnClickListener {
            val userInput = inputEditText.text.toString()

            if (userInput.isBlank()) return@setOnClickListener

            outputTextView.text = "Thinking..."

            Thread {
                try {
                    Log.d("Lipsita", "try block")
                    val reply = sendMessage(
                        chatEngine.chatSession,
                        userInput
                    )
                    Log.d("Lipsita", "Reply: $reply")
                    runOnUiThread {
                        outputTextView.text = reply
                    }

                } catch (e: Exception) {
                    runOnUiThread {
                        outputTextView.text = "Error: ${e.message}"
                    }
                    Log.d("Lipsita", "Error: ${e.stackTrace}")
                }
            }.start()
        }
    }
}