package com.example.spring_ai_ollama;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux; // Untuk streaming (opsional, tapi bagus untuk lokal)

import java.util.Map;

@RestController
public class AiController {

    private final ChatClient chatClient;

    // Spring AI otomatis mendeteksi driver Ollama dan menyuntikkannya ke sini
    public AiController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    // A. Hello World
    @GetMapping("/ai/hello")
    public String hello() {
        return chatClient.prompt()
                .user("Perkenalkan dirimu sebagai asisten Java lokal yang berjalan di Ollama.")
                .call()
                .content();
    }

    // B. Aplikasi Sederhana (Pembuat Pantun)
    @GetMapping("/ai/caption")
    public Map<String, String> generateCaption(@RequestParam(value = "topik", defaultValue = "Pemandangan Alam") String topik) {

        String promptUser = """
                Buatkan saya caption Instagram yang menarik, lucu, dan kekinian tentang: %s.
                Sertakan juga 3 hashtag yang relevan.
                """.formatted(topik);

        String response = chatClient.prompt()
                .user(promptUser)
                .call()
                .content();

        // Mengembalikan hasil dalam format JSON
        return Map.of(
                "topik", topik,
                "caption_saran_ai", response
        );
    }
}