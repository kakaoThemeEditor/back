package com.themeEditor.themeEditor.domain.ThemeStyle;

import com.vladmihalcea.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;
import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
public class ThemeStyle {
    @Id
    private UUID themeStyleId;

    private UUID themeId;

    private String styleType;

    private String themeDataName;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String themeData;

    private LocalDateTime createdAt;
    private LocalDateTime updateAt;

    public void updateThemeData(String newThemeData) {
        this.themeData = newThemeData;
        this.updateAt = LocalDateTime.now();
    }

}
