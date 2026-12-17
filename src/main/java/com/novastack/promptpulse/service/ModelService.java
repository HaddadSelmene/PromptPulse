package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.dto.ModelResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.repository.LlmModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModelService {
    private final LlmModelRepository lr;
    public ModelService(LlmModelRepository l){
        lr=l;
    }
    public List<ModelResponse> getAllModels() {

        List<LlmModel> models = lr.findAll();

        return models.stream()
                .map(e -> new ModelResponse(
                        e.getId(),
                        e.getProvider(),
                        e.getModelName(),
                        e.isActive()
                ))
                .toList();
    }
}
