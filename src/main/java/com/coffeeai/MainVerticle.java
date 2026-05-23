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
        // 创建router，用来定义接口和路由。vertx是AbstractVerticle自带的obj
        Router router = Router.router(vertx);
        // 允许跨域，前端才能调用后端
        router.route().handler(CorsHandler.create());
        // 允许接收 JSON body
        router.route().handler(BodyHandler.create());

        // 注册路由
        ChatRouter chatRouter = new ChatRouter(vertx);
        chatRouter.register(router);

        // 启动服务器
        vertx.createHttpServer()
                .requestHandler(router)
                .listen(8080)
                .onSuccess(s -> {
                    startPromise.complete();
                })
                .onFailure(startPromise::fail);
    }
}
