package com.hangulflow.hangulflow.repository;

import com.hangulflow.hangulflow.model.DailyUsage;
import com.hangulflow.hangulflow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DailyUsageRepository  extends JpaRepository<DailyUsage,Long> {
    Optional<DailyUsage> findByUserIdAndUsageDate(Long user_id, LocalDate usageDate);

    List<DailyUsage> user(User user);
}
