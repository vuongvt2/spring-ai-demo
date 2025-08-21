package com.vuongvt.springgeminiai.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SystemInstruction {
    private List<Part> parts;

    // Convenience method to create SystemInstruction from a single text part
    public static SystemInstruction fromText(String text) {
        return new SystemInstruction(List.of(Part.fromText(text)));
    }
}