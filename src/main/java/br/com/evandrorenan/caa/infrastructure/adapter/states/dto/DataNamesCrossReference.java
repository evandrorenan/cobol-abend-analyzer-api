package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

import java.util.List;

@Data
public class DataNamesCrossReference {
    private String definitionLine;
    private String dataName;
    private List<ReferencedAt> reference;

    @Data
    class ReferencedAt {
        private String line;
        private Boolean modifiesData;
    }
}
