package com.themeEditor.themeEditor.domain.User;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users") // 복수형이 일반적
@Getter
@Setter
@NoArgsConstructor
public class User {
    @Id
    private UUID userId;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String name;
    private String role = "USER";
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}