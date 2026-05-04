package br.com.evandrorenan.caa.domain;

import br.com.evandrorenan.caa.infrastructure.adapter.states.dto.CompilationReport;
import org.springframework.web.multipart.MultipartFile;

public class CompilationReportProcessor {

    public CompilationReport processReport(MultipartFile programCompilationReport) {
        // MOCK IMPLEMENTATION - will be replaced by actual processing logic
        return CompilationReport.builder().build();
    }
}
