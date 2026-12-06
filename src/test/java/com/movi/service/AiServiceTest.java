package com.movi.service;

import com.movi.client.ollama.OllamaClient;
import com.movi.dto.request.AskRequest;
import com.movi.dto.response.AskResponse;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AiServiceTest {
    @Test
    void sendsQuestionToOllamaAndReturnsOnlyTheAnswer() throws Exception {
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        var requestBody = new AtomicReference<String>();
        server.createContext("/api/chat", exchange -> {
            try (exchange) {
                requestBody.set(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
                byte[] reply = """
                        {"message":{"role":"assistant","content":"안녕하세요!"},"done":true}
                        """.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, reply.length);
                exchange.getResponseBody().write(reply);
            }
        });
        server.start();
        try {
            var client = new OllamaClient("http://127.0.0.1:" + server.getAddress().getPort(), "test-model");
            var service = new AiService(client);

            assertEquals(new AskResponse("안녕하세요!"), service.ask(new AskRequest("안녕")));
            JSONAssert.assertEquals("""
                    {"model":"test-model","messages":[{"role":"user","content":"안녕"}],"stream":false}
                    """, requestBody.get(), true);
        } finally {
            server.stop(0);
        }
    }
}
