package com.vuongvt.springgeminiai.model;


import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GeminiModel {
    private String id; // Giá trị model ID dùng trong API (ví dụ: gemini-2.5-flash-preview-05-20)
    private String name; // Tên hiển thị (ví dụ: Bản xem trước Gemini 2.5 Flash 05-20)
    private List<ModelInputType> inputCapabilities; // Các loại đầu vào được hỗ trợ
    private List<ModelOutputType> outputCapabilities; // Các loại đầu ra được tạo
    private String optimization; // Mô tả tối ưu hóa hoặc trường hợp sử dụng
}
