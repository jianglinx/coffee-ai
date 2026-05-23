package com.coffeeai.router;

import com.coffeeai.service.AIService;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.Router;

public class ChatRouter {

    private final Vertx vertx;
    private final AIService aiService;

    public ChatRouter(Vertx vertx) {
        this.vertx = vertx;
        this.aiService = new AIService(vertx);
    }

    public void register(Router router) {
        router.post("/chat").handler(this::handleChat);
    }

    private void handleChat(io.vertx.ext.web.RoutingContext ctx) {
        // 读取request body
        JsonObject requestBody = ctx.body().asJsonObject();
        // check null message
        if(requestBody == null || !requestBody.containsKey("message") || requestBody.getString("message").isEmpty()) {
            ctx.response()
                    .setStatusCode(400)
                    .end("{\"error\": \"message is empty\"}");
            return;
        }

        String message = requestBody.getString("message");

        // 暂时先返回一个写死的json
        ctx.response()
                .putHeader("content-type", "application/json")
                .setStatusCode(200)
                .end("{\"reply\": \"copy that! message: " + message + "\"}");
    }
}
