package za.co.reegz.ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ChatController {

    private final ChatClient chat;

    // ChatClient.Builder is auto-configured; build() binds to the configured model
    public ChatController(ChatClient.Builder builder) {
        this.chat = builder.build();
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/chat")
    public String chat(@RequestParam("message") String message, Model model) {
        String reply = chat.prompt()
                .user(message)
                .call()
                .content();
        model.addAttribute("userMessage", message);
        model.addAttribute("assistantMessage", reply);
        return "index";
    }
}
