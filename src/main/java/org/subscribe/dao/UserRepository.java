package org.subscribe.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.subscribe.entity.UserEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {

    @Modifying
    @Query(value = """
        UPDATE users 
        SET sub_type = :newType 
        WHERE expiry_date < CURRENT_DATE 
          AND sub_type <> :newType 
        RETURNING keycloak_login
        """, nativeQuery = true)
    List<String> expireSubscriptionsAndGetLogins(@Param("newType") String newType);

    Optional<UserEntity> findByKeycloakLogin(String keycloakLogin);

}
