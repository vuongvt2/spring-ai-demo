package com.vuongvt.springgeminiai.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.vuongvt.springgeminiai.model.ChatRequest;
import com.vuongvt.springgeminiai.model.GeminiResponse;
import com.vuongvt.springgeminiai.model.LegalDocument;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class ChatService {
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        chatClient = builder.build();
    }

    public GeminiResponse chat(ChatRequest request) {
        SystemMessage systemMessage = new SystemMessage("""
                Bạn là chuyên gia trong việc đọc và xử lý thông tin OCR, hãy trích xuất thông tin từ file ra.
                """);

        UserMessage userMessage = new UserMessage(request.message());

        Prompt prompt = new Prompt(systemMessage, userMessage);

        return chatClient
                .prompt(prompt)
                .call()
                .entity(GeminiResponse.class);
    }
    SystemMessage systemMessage = new SystemMessage("""
           Các thông tin trả về đều bắt buộc là ngôn ngữ tiếng việt
            """);
    public List<LegalDocument> ocrFile(MultipartFile[] files) {

        Media[] medias = Arrays.stream(files)
                .map(file -> Media.builder()
                        .mimeType(MimeTypeUtils.parseMimeType(
                                Objects.requireNonNull(file.getContentType())))
                        .data(file.getResource())
                        .build())
                .toArray(Media[]::new);

        Prompt prompt = new Prompt(systemMessage);
        return chatClient.prompt(prompt)
                .system(systemMessage.getText())
                .options(ChatOptions.builder().temperature(0D).build())
                .user(promptUserSpec -> promptUserSpec
                        .media(medias)
                        .text("""
                    Hãy trích xuất thông tin từ tất cả file.
                    Bạn là chuyên gia trong việc đọc và xử lý thông tin OCR. xử lý các loại giấy tờ CCCD, CMND ở Việt Nam. 
                    Không để trống thông tin nào và không được trùng lặp, nếu thông tin dư thì bỏ đi
                                """)// gửi nhiều file 1 lần
               )
                .call()
                .entity(new ParameterizedTypeReference<List<LegalDocument>>() {});
    }
}