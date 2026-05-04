package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProceduresCrossReference {
    private String definitionLine;
    private String proceduresName;
    private List<ReferencedAt> reference;

    @Data
    public class ReferencedAt {
        private String line;
        private Boolean modifiesData;
        private List<CrossReferenceType> crossReferenceTypes;
    }

    enum CrossReferenceType {
        ALTER("A"),
        GO_TO_DEPENDING_ON("D"),
        END_OF_RANGE("E"),
        GO_TO("G"),
        PERFORM("P"),
        TO_PROCEED_TO("T"),
        USE_FOR_DEBUGGING("U");

        private final String crossReferenceCode;

        CrossReferenceType(String crossReferenceCode) {
            this.crossReferenceCode = crossReferenceCode;
        }
    }
}
