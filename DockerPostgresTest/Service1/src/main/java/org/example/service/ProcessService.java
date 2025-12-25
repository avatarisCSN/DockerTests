package org.example.service;

import org.example.dto.TransformRequest;
import org.example.dto.TransformResponse;
import org.example.model.ProcessingLog;
import org.example.repository.ProcessingLogRepository;
import org.example.security.SecurityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class ProcessService {

    private final DataApiClient dataApiClient;
    private final ProcessingLogRepository logRepository;
    private final SecurityUtils securityUtils;

    public ProcessService(
            DataApiClient dataApiClient,
            ProcessingLogRepository logRepository,
            SecurityUtils securityUtils
    ) {
        this.dataApiClient = dataApiClient;
        this.logRepository = logRepository;
        this.securityUtils = securityUtils;
    }

    public TransformResponse process(TransformRequest request) {

        // Получаем userId из SecurityContext
        UUID userId = securityUtils.getCurrentUserId();

        // Вызов Service B
        String result = dataApiClient.transform(request.getText());

        // Сохраняем лог
        ProcessingLog log = ProcessingLog.builder()
                .id(UUID.randomUUID())
                .userId(userId)
                .inputText(request.getText())
                .outputText(result)
                .build();

        logRepository.save(log);

        return new TransformResponse(result);
    }
}