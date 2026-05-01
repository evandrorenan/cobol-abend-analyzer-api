package br.com.evandrorenan.web3270.presentation.api.v1.dto;

import java.util.List;

/**
 * Namespace para os DTOs da API de Jobs.
 * O uso de uma interface (ou classe) como container evita a proliferação de arquivos com uma única linha.
 * Records aninhados são implicitamente estáticos em Java.
 */
public interface JobApiDto {
    
    record AnalysisResponse(String jobId) {}
    
    record JobStatus(String status, String message) {}
    
    record SourceLine(int lineNumber, String content) {}
    
    record SourceLinesResponse(List<SourceLine> lines, int totalLines) {}
    
    record Variable(
        String id,
        String name,
        String type,
        String value,
        boolean hasChildren,
        boolean isInvalid,
        Boolean isTruncated
    ) {}
    
    record VariablesResponse(List<Variable> variables, int totalVariables) {}
    
    record Annotation(int lineNumber, String message, String type, String variableId) {}
}
