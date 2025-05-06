package com.themeEditor.themeEditor.domain.Theme;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ThemeRepository extends JpaRepository<Theme, UUID> {
    List<Theme> findAllByUserId(UUID userId);

}
