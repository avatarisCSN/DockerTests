package org.example.controller;

import org.example.dto.TransformRequest;
import org.example.dto.TransformResponse;
import org.example.service.ProcessService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProcessController {

    private final ProcessService processService;

    public ProcessController(ProcessService processService) {
        this.processService = processService;
    }

    @PostMapping("/process")
    public ResponseEntity<TransformResponse> process(
            @RequestBody TransformRequest request
    ) {
        return ResponseEntity.ok(processService.process(request));
    }
}