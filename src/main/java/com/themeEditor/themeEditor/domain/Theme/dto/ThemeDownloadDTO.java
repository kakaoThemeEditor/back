package com.themeEditor.themeEditor.domain.Theme.dto;

import java.util.UUID;

public class ThemeDownloadDTO {
    private UUID themeId;

    public UUID getThemeId() {
        return themeId;
    }

    public void setThemeId(UUID themeId) {
        this.themeId = themeId;
    }
}