package com.themeEditor.themeEditor.domain.ThemeStyle.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ThemeStyleUpdateDTO {
    private UUID themeId;
    private Map<String, List<ThemeStyleDataDTO>> styleTypeMap = new HashMap<>();

}