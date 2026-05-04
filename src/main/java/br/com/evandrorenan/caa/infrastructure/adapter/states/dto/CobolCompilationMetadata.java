package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.Map;

@Data
public class CobolCompilationMetadata {
    private String cobolVersion;
    private OffsetDateTime compilationTimestamp;
    private Map<String, String> invocationParameters;
    private Map<String, String> optionsInEffect;
}
