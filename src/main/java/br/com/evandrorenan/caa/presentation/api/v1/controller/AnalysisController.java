package br.com.evandrorenan.caa.presentation.api.v1.controller;

import br.com.evandrorenan.caa.presentation.api.v1.dto.JobApiDto;
import com.google.common.util.concurrent.AbstractListeningExecutorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
@RequestMapping("/api/v1/analyze")
public class AnalysisController {

    private final ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

    @PostMapping
    public ResponseEntity<JobApiDto.AnalysisResponse> analyze(
            @RequestParam("sysdump") MultipartFile sysdump,
            @RequestParam("report") MultipartFile report) {

        // MOCK IMPLEMENTATION - will be replaced by actual Use Case call
        String jobId = "job-" + UUID.randomUUID().toString().substring(0, 8);

        return ResponseEntity.accepted().body(new JobApiDto.AnalysisResponse(jobId));
    }
}
