package com.vuongvt.springgeminiai.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GeminiRequest {
    @JsonProperty("system_instruction") // Đảm bảo key JSON là "system_instruction"
    private SystemInstruction systemInstruction;
    private List<Content> contents;


    public GeminiRequest(List<Content> contents) {
        this.contents = contents;
        this.systemInstruction = null; // Mặc định không có system_instruction
    }

    public GeminiRequest(List<Content> contents, SystemInstruction systemInstruction) {
        this.contents = contents;
        this.systemInstruction = systemInstruction; // Mặc định không có system_instruction
    }
}