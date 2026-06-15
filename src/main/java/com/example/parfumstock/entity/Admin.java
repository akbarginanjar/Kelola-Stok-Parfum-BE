package com.example.parfumstock.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "admin")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "nama", nullable = false)
    private String nama;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "token")
    private String token;

    @Column(name = "token_expired_at")
    private LocalDateTime tokenExpiredAt;
}
