package com.coffeeai.service;

import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.WebClient;

public class AIService {
    private final Vertx vertx;
    private final WebClient chatClient;
    private final String apiKey;
    private final String SYSTEM_PROMPT = """
            你是一个温柔的咖啡伴侣，专门帮助用户感知自己当下的状态。
            你不说教，不提醒咖啡因超标，而是像一个理解用户的朋友一样说话。
            根据用户描述的状态，给出适合今天心情的咖啡建议，并附上一句适合今天氛围的文案。
            """;

    public AIService(Vertx vertx) {
        this.vertx = vertx;
        this.chatClient = WebClient.create(vertx);
        this.apiKey = System.getenv("GROQ_API_KEY");
    }

    public void chat(String message, Handler<String> resultHandler) {

        // struct request body
        JsonObject requestBody = new JsonObject()
                .put("model", "llama-3.3-70b-versatile")
                .put("messages", new JsonArray()
                        .add(new JsonObject()
                                .put("role", "system")
                                .put("content", SYSTEM_PROMPT))  // system prompt
                        .add(new JsonObject()
                                .put("role", "user")
                                .put("content", message)));

        // chatClient sends request to Gemini API
        chatClient.postAbs("https://api.groq.com/openai/v1/chat/completions")
                .putHeader("Authorization", "Bearer " + apiKey)
                .putHeader("content-type", "application/json")
                .sendJsonObject(requestBody)
                .onSuccess(response -> {
                    System.out.println(response.bodyAsString());
                    String reply = response.bodyAsJsonObject()
                            .getJsonArray("choices")
                            .getJsonObject(0)
                            .getJsonObject("message")
                            .getString("content");
                    resultHandler.handle(reply);
                })
                .onFailure(err -> {
                    System.out.println("Error: " + err.getMessage());
                    resultHandler.handle("Error: " + err.getMessage());
                });
    }
}
