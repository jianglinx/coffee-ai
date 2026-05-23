package com.coffeeai;

import com.coffeeai.router.ChatRouter;
import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.BodyHandler;
import io.vertx.ext.web.handler.CorsHandler;

public class MainVerticle extends AbstractVerticle {
    @Override
    public void start(Promise<Void> startPromise) {
        // create router, to define interface and router.
        // vertx obj comes from AbstractVerticle class
        Router router = Router.router(vertx);
        // allow cors, so that frontend can call backend
        router.route().handler(CorsHandler.create());
        // allow receiving JSON body
        router.route().handler(BodyHandler.create());

        // register router
        ChatRouter chatRouter = new ChatRouter(vertx);
        chatRouter.register(router);

        // start the app's httpserver
        vertx.createHttpServer()
                .requestHandler(router)
                .listen(8080)
                .onSuccess(s -> {
                    startPromise.complete();
                })
                .onFailure(startPromise::fail);
    }
}
