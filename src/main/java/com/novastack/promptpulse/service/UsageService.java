package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.ModelResponse;
import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;
@Service
public class UsageService {
private final EngineerRepository er;
private final LlmModelRepository lmr;
private final UsageLogRepository ur;

public UsageService(EngineerRepository e,LlmModelRepository l,UsageLogRepository u){
    er=e;
    lmr=l;
    ur=u;
}

@Transactional
public UsageLog recordUsage(Long engineerId, Long modelId, Integer inputTokens, Integer outputTokens, String purpose){
    Optional<Engineer> engineer = er.findById(engineerId);
    if (engineer.isEmpty()) {
        //throw new RuntimeException("engineer don't exist");
        throw new EntityNotFoundException("Engineer doesn't exist");
    } else if (inputTokens == null || outputTokens == null || inputTokens<0 || outputTokens<0) {
        //throw new RuntimeException("invalid token quantity");
        throw new IllegalArgumentException("Invalid token quantity");
    } else if (!engineer.orElseThrow().isActive()) {
        //throw new RuntimeException("engineer is not active");
        throw new IllegalArgumentException("Engineer is not active");
    }
    Optional<LlmModel> model = lmr.findById(modelId);
    if (model.isEmpty()) {
        //throw new RuntimeException("model don't exist");
        throw new EntityNotFoundException("Model doesn't exist");
    } else if (!model.orElseThrow().isActive()) {
        //throw new RuntimeException("model is not active");
        throw new IllegalArgumentException("Model is not active");
    }
    UsageLog usageLog = new UsageLog();
    usageLog.setEngineer(engineer.orElseThrow());
    usageLog.setModel(model.orElseThrow());
    usageLog.setInputTokens(inputTokens);
    usageLog.setOutputTokens(outputTokens);
    usageLog.setUsedAt(LocalDateTime.now());
    usageLog.setPurpose(purpose);
    return ur.save(usageLog);
}

    public List<UsageResponse> getAllUsages() {

        List<UsageLog> logs = ur.findAll();

        return logs.stream()
                .map(e -> new UsageResponse(
                        e.getId(),
                        e.getEngineer().getFullName(),
                        e.getModel().getModelName(),
                        e.getInputTokens(),
                        e.getOutputTokens(),
                        e.getPurpose(),
                        e.getUsedAt()
                ))
                .toList();
    }
}
