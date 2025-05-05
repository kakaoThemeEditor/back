package com.themeEditor.themeEditor.domain.ThemeStyle.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ThemeStyleDataDTO {
    private String themeDataName;
    private String themeData; // JSON string
}
