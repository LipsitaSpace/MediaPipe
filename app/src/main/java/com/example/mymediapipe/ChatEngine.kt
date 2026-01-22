package com.example.mymediapipe

import android.content.Context
import com.google.ai.edge.localagents.core.proto.Content
import com.google.ai.edge.localagents.core.proto.Part
import com.google.ai.edge.localagents.fc.*

class ChatEngine(context: Context) {

    private val tools = listOf(createTools())

    private val systemInstruction = Content.newBuilder()
        .setRole("system")
        .addParts(
            Part.newBuilder()
                .setText("You are a helpful assistant.")
        )
        .build()

    private val backend = createInferenceBackend(context)

    private val model = GenerativeModel(
        backend,
        systemInstruction,
        tools
    )

    val chatSession = model.startChat()
}
