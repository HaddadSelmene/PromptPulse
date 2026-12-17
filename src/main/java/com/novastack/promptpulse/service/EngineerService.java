package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Service
public class EngineerService {
    private final EngineerRepository er;
    private final UsageLogRepository ur;

    public EngineerService(EngineerRepository er, UsageLogRepository ur) {
        this.er = er;
        this.ur = ur;
    }
    public List<EngineerResponse> getAllEngineers() {

        List<Engineer> engineers = er.findAll();

        return engineers.stream()
                .map(e -> new EngineerResponse(
                        e.getId(),
                        e.getFullName(),
                        e.getTeam(),
                        e.getMonthlyTokenLimit(),
                        e.isActive()
                ))
                .toList();
    }
    public QuotaResponse getEngineerQuota(Long id) {

        Optional<Engineer> engineer = er.findById(id);

        if (engineer.isEmpty()) {
            throw new RuntimeException("Engineer doesn't exist");
        }

        YearMonth currentMonth = YearMonth.now();

        LocalDateTime start = currentMonth.atDay(1).atStartOfDay();
        LocalDateTime end = currentMonth.plusMonths(1).atDay(1).atStartOfDay();

        Long consumedTokens = ur.findAll().stream()
                .filter(u -> u.getEngineer().getId().equals(id))
                .filter(u -> !u.getUsedAt().isBefore(start) && u.getUsedAt().isBefore(end))
                .mapToLong(u -> u.getInputTokens() + u.getOutputTokens())
                .sum();

        Long limit = engineer.orElseThrow().getMonthlyTokenLimit();

        Long remainingQuota = Math.max(0L, limit - consumedTokens);

        double usagePercentage = (double) consumedTokens / limit * 100;

        String status;

        if (usagePercentage >= 100) {
            status = "Quota reached";
        } else if (usagePercentage >= 80) {
            status = "Near limit";
        } else {
            status = "Normal";
        }

        return new QuotaResponse(
                consumedTokens,
                remainingQuota,
                usagePercentage,
                status
        );
    }
}
