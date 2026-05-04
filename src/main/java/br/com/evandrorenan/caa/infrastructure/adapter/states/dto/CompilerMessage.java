package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

@Data
public class CompilerMessage {
    private String lineId;
    private String messageCode;
    private String messageText;
}
