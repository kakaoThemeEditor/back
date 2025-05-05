package com.themeEditor.themeEditor.domain.ThemeStyle.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ThemeStyleDTO {
    private UUID themeId;
    private String styleType;       // 페이지 이름
}