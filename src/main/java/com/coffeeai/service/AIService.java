package com.coffeeai.service;

import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.WebClient;

public class AIService {
    private final Vertx vertx;
    private final WebClient chatClient;

    public AIService(Vertx vertx) {
        this.vertx = vertx;
        this.chatClient = WebClient.create(vertx);
    }

    public void chat(String message, Handler<String> resultHandler) {
//        chatClient.get(8080, "localhost", "/chat");
        // struct request body
        JsonObject requestBody = new JsonObject()
                .put("model", "claude-sonnet-4-20250514")
                .put("max_token", 1024)
                .put("message", new JsonArray()
                        .add(new JsonObject()
                                .put("role", "user")
                                .put("content", message)));

    }

}
