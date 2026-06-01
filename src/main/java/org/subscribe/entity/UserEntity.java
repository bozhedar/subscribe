package org.subscribe.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "users")
@NoArgsConstructor
@Builder
@Getter
@Setter
@AllArgsConstructor
public class UserEntity {

    @Id
    @Column(name = "keycloak_login", nullable = false, unique = true)
    private String keycloakLogin;

    @Enumerated(EnumType.STRING)
    @Column(name = "sub_type", nullable = false, length = 16)
    private SubType subType;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;
}
