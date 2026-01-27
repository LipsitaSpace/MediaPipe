package com.example.mymediapipe

import android.util.Log
import com.google.ai.edge.localagents.core.proto.Content
import com.google.ai.edge.localagents.core.proto.FunctionResponse
import com.google.ai.edge.localagents.core.proto.Part
import com.google.ai.edge.localagents.fc.ChatSession
import com.google.protobuf.Struct
import com.google.protobuf.Value

fun sendMessage(
    chat: ChatSession,
    input: String
): String {

    Log.d("Lipsita", "inside send message")
    val userContent = Content.newBuilder()
        .setRole("user")
        .addParts(
            Part.newBuilder()
                .setText(input)
                .build()
        )
        .build()

    Log.d("Lipsita", "usercontent: ${userContent}")

    val response = chat.sendMessage(userContent)
    Log.d("Lipsita", "Response: $response")

    if (response.candidatesCount == 0) {
        return "No response from model"
    }

    val part = response
        .getCandidates(0)
        .content
        .getParts(0)

    Log.d("Lipsita", "part: $part")
    if (part.hasFunctionCall()) {

        val call = part.functionCall
        val args = call.args.fieldsMap

        val result = when (call.name) {
            "getWeather" ->
                ToolsForLlm.getWeather(args["location"]!!.stringValue)

            "getTime" ->
                ToolsForLlm.getTime(args["timezone"]!!.stringValue)

            else -> "Unknown function"
        }

        val functionResponse = FunctionResponse.newBuilder()
            .setName(call.name)
            .setResponse(
                Struct.newBuilder()
                    .putFields(
                        "result",
                        Value.newBuilder()
                            .setStringValue(result)
                            .build()
                    )
            )
            .build()

        val functionContent = Content.newBuilder()
            .setRole("user")
            .addParts(
                Part.newBuilder()
                    .setFunctionResponse(functionResponse)
                    .build()
            )
            .build()

        val finalResponse = chat.sendMessage(functionContent)

        if (finalResponse.candidatesCount == 0) {
            return "No final response from model"
        }

        return finalResponse
            .getCandidates(0)
            .content
            .getParts(0)
            .text
    }

    return part.text
}
