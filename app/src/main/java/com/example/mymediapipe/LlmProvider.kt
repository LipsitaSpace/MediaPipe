package com.example.mymediapipe

import android.content.Context
import com.google.mediapipe.tasks.genai.llminference.*
import com.google.ai.edge.localagents.fc.*

fun createInferenceBackend(context: Context): LlmInferenceBackend {

    val modelPath =
        "/data/local/tmp/llm/gemma3-1b-it-int4.task"

    val options = LlmInference.LlmInferenceOptions.builder()
        .setModelPath(modelPath)
        .build()

    val llmInference = LlmInference.createFromOptions(context, options)

    return LlmInferenceBackend(
        llmInference,
        HammerFormatter()
    )
}
