package org.subscribe.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.subscribe.entity.SubType;
import org.subscribe.entity.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {
    @Modifying(clearAutomatically = true)
    @Query("""
        UPDATE UserEntity u 
        SET u.subType = :newType 
        WHERE u.expiryDate IS NOT NULL 
          AND u.expiryDate < CURRENT_DATE 
          AND u.subType <> :newType
        """)
    int expireSubscriptions(@Param("newType") SubType newType);
}
