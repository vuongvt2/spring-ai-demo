package com.vuongvt.springgeminiai.controller;

import com.vuongvt.springgeminiai.model.ChatRequest;
import com.vuongvt.springgeminiai.model.GeminiResponse;
import com.vuongvt.springgeminiai.model.LegalDocument;
import com.vuongvt.springgeminiai.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;

    @PostMapping("/chat")
    GeminiResponse chat(@RequestBody ChatRequest request) {
        return chatService.chat(request);
    }

    @GetMapping("/ocr")
    public List<LegalDocument> chat(@RequestParam("file") MultipartFile[] file) {
        return chatService.ocrFile(file);
    }
}
