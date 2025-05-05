package com.themeEditor.themeEditor.domain.Theme.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@Getter
@NoArgsConstructor
public class ThemeDTO {
    private UUID themeId;
    private String themeName;
    private String themeDes;
    private String themeImg;
}