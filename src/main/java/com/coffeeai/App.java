package com.coffeeai;

import io.vertx.core.Vertx;

public class App 
{
    public static void main(String[] args) {
        Vertx vertx = Vertx.vertx();
        vertx.deployVerticle(new MainVerticle(), result -> {
            if (result.succeeded()) {
                System.out.println("Server started on port 8080");
            }else {
                System.out.println("Failed to start: " + result.cause());
            }
        });
    }
}
