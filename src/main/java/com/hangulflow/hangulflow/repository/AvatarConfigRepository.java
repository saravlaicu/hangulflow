package com.hangulflow.hangulflow.repository;

import com.hangulflow.hangulflow.model.AvatarConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AvatarConfigRepository extends JpaRepository<AvatarConfig,Long> {
    Optional<AvatarConfig> findByUserId(Long userId);
}
