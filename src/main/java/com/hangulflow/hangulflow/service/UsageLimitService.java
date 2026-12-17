package com.hangulflow.hangulflow.service;

import com.hangulflow.hangulflow.model.DailyUsage;
import com.hangulflow.hangulflow.model.User;
import com.hangulflow.hangulflow.repository.DailyUsageRepository;
import com.hangulflow.hangulflow.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class UsageLimitService {

    public static final int DAILY_LIMIT_SECONDS= 30 * 60 ;//1800 SEC => max jumate de ora pe zi
    private final DailyUsageRepository dailyUsageRepository;
    private final UserRepository userRepository;

    @Autowired
    public UsageLimitService(DailyUsageRepository dailyUsageRepository, UserRepository userRepository) {
        this.dailyUsageRepository = dailyUsageRepository;
        this.userRepository = userRepository;
    }


    public int getRemainingSecondsToday(Long userId){
        return dailyUsageRepository.findByUserIdAndUsageDate(userId, LocalDate.now())
                .map(usage-> Math.max(0, DAILY_LIMIT_SECONDS- usage.getSecondUsed()))
                .orElse(DAILY_LIMIT_SECONDS);
    }

    public boolean canStartCall(Long userId){
        return getRemainingSecondsToday(userId)>0;
    }

    @Transactional
    public DailyUsage recordCallSession(Long userId, int additionalSeconds){
        if (additionalSeconds<0){
            throw new IllegalArgumentException("Duration cannot be negative!");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(()->new IllegalArgumentException("User not found!"));

        LocalDate today= LocalDate.now();
        DailyUsage usage= dailyUsageRepository.findByUserIdAndUsageDate(userId,today)
                .orElseGet(()->new DailyUsage(user,today));

        int updatedSeconds= Math.min(DAILY_LIMIT_SECONDS,usage.getSecondUsed() +additionalSeconds);
        usage.setSecondUsed(updatedSeconds);

        return dailyUsageRepository.save(usage);

    }
}
