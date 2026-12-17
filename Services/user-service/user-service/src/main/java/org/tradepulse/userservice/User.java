package org.tradepulse.userservice;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class  User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column( nullable = false, unique = true )
    private String email;

    @Column( nullable = false )
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    @Column(unique = true)
    private String username;
    private String gender;
    private LocalDate dateOfBirth;
    private String location;
    private String bio;
    private String profileImageUrl;

    @Enumerated(EnumType.STRING)
    private Role role;
    private boolean emailVerified;
    private boolean twoFactorEnabled;
    private String verificationToken;
    private String passwordResetToken;
    private LocalDateTime passwordResetTokenExpiry;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (role == null) {
            role = Role.CUSTOMER;
        }

        if (username == null || username.isBlank()) {
            username = lastName;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}