package com.hangulflow.hangulflow.repository;

import com.hangulflow.hangulflow.model.CallSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CallSessionRepository extends JpaRepository<CallSession, Long> {
    Optional<CallSession> findByUserIdOrderByStartedAtDesc(Long userId);
    //spring parseaza si genereaza automat interogarea sql
}
