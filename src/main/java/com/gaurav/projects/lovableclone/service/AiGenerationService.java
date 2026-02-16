package com.gaurav.projects.lovableclone.service;

import io.micrometer.observation.ObservationFilter;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public interface AiGenerationService {
    Flux<String> streamResponse(String message, Long projectId);
}
