package com.themeEditor.themeEditor.domain.Theme.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ThemeCreateDTO {
    private UUID themeId;
    private String themeData;
}