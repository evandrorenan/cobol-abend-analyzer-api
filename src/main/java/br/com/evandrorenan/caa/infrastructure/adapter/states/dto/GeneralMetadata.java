package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

@Data
public class GeneralMetadata {
    private String programName;
    private String compilerVersion;
    private String compilationDateTime;
}
