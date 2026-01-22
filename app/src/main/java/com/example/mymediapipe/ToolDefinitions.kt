package com.example.mymediapipe

import com.google.ai.edge.localagents.core.proto.FunctionDeclaration
import com.google.ai.edge.localagents.core.proto.Schema
import com.google.ai.edge.localagents.core.proto.Tool
import com.google.ai.edge.localagents.core.proto.Type

fun createTools(): Tool {
    val getWeather = FunctionDeclaration.newBuilder()
        .setName("getWeather")
        .setDescription("Returns the weather conditions at a location.")
        .setParameters(
            Schema.newBuilder()
                .setType(Type.OBJECT)
                .putProperties(
                    "location",
                    Schema.newBuilder()
                        .setType(Type.STRING)
                        .setDescription("City or place name")
                        .build()
                )
                .build()
        )
        .build()

    val getTime = FunctionDeclaration.newBuilder()
        .setName("getTime")
        .setDescription("Returns the current time in the given timezone.")
        .setParameters(
            Schema.newBuilder()
                .setType(Type.OBJECT)
                .putProperties(
                    "timezone",
                    Schema.newBuilder()
                        .setType(Type.STRING)
                        .setDescription("Timezone like PST, IST")
                        .build()
                )
                .build()
        )
        .build()

    return Tool.newBuilder()
        .addFunctionDeclarations(getWeather)
        .addFunctionDeclarations(getTime)
        .build()
}