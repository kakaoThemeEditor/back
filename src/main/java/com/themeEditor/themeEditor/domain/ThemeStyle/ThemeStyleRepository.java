package com.themeEditor.themeEditor.domain.ThemeStyle;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface ThemeStyleRepository extends JpaRepository<ThemeStyle, UUID> {

    List<ThemeStyle> findByThemeIdAndStyleType(UUID themeId, String styleType);

    Optional<ThemeStyle> findByStyleType(String styleType);

    Optional<ThemeStyle> findByThemeIdAndStyleTypeAndThemeDataName(UUID themeId, String styleType, String themeDataName);

    List<ThemeStyle> findAllByThemeId(UUID themeId);
}


