package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.service.AiGenerationService;
import io.micrometer.observation.ObservationFilter;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AiGenerationServiceImpl implements AiGenerationService {

    @Override
    public Flux<String> streamResponse(String message, Long projectId) {
        return null;
    }
}
