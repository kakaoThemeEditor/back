package com.themeEditor.themeEditor.domain.Theme;

import com.themeEditor.themeEditor.domain.ThemeStyle.ThemeStyle;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
@Table(name = "theme")
public class Theme {
    @Id
    private UUID themeId;

    private UUID userId;

    private String themeName;
    private String themeDes;
    private String themeImg;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void updateInfo(String themeName, String themeImg, String themeDes) {
        this.themeName = themeName;
        this.themeImg = themeImg;
        this.themeDes = themeDes;
    }
}