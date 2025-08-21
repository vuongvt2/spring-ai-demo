package com.vuongvt.springgeminiai.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Chỉ bao gồm các trường không null khi serialize
public class Part {
    @JsonProperty("inline_data")
    private InlineData inlineData;
    private String text;

    // Phương thức tiện ích để tạo Part từ inline_data
    public static Part fromInlineData(String mimeType, String data) {
        return new Part(new InlineData(mimeType, data), null);
    }

    // Phương thức tiện ích để tạo Part từ text
    public static Part fromText(String text) {
        return new Part(null, text);
    }
}

