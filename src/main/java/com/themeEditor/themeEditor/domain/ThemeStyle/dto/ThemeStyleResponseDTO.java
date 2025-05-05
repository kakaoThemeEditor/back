package com.themeEditor.themeEditor.domain.ThemeStyle.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ThemeStyleResponseDTO {
    private UUID themeId;
    private String styleType;
    private List<ThemeStyleDataDTO> styleDataList;
}