package com.rikkeipay.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST Controller tích hợp ChatClient và kích hoạt Tool Calling tự động.
 */
@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private final ChatClient chatClient;

    public BankingAgentController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("Bạn là trợ lý chuyển khoản ngân hàng của RikkeiPay. "
                        + "Khi người dùng yêu cầu chuyển tiền và cung cấp đủ thông tin, "
                        + "hãy sử dụng công cụ bankTransferTool để thực hiện giao dịch.")
                .defaultFunctions("bankTransferTool")
                .build();
    }

    @GetMapping("/chat")
    public Map<String, String> chat(@RequestParam String prompt) {
        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return Map.of("response", response);
    }
}
