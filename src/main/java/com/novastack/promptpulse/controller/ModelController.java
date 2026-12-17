package com.novastack.promptpulse.controller;

import com.novastack.promptpulse.dto.ModelResponse;
import com.novastack.promptpulse.service.ModelService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/models")
public class ModelController {
    private final ModelService modelservice;
    public ModelController(ModelService m){
        modelservice=m;
    }
    @GetMapping
    public List<ModelResponse> getModels(){
        return modelservice.getAllModels();
    }
}
