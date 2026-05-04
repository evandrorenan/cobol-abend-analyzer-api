package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

import java.util.List;

public class DataDivisionItem {
    private String sourceLineId;
    private String Hierarchy;
    private String dataName;
    private String baseLocator;
    private String hexDisplacementFromBlockStart;
    private String hexDisplacementFromGroupStart;
    AssemblerDataDefinition dataDefinition;
    private String dataType;
    List<DataDefinitionAttribute> dataDefinitionAttributes;

    @Data
    public class AssemblerDataDefinition {
        private String mnemonic;
        private String modifier;
    }

    enum DataDefinitionAttribute {
        OBJECT_OF_OCCURS_DEPENDING("D"),
        EXTERNAL("E"),
        FIXED_LENGTH_FILE("F"),
        FIXED_LENGTH_BLOCKED_FILE("FB"),
        GLOBAL("G"),
        HAS_OCCURS_CLAUSE("O"),
        GROUP_HAS_OWN_LENGTH_DEFINITION("OG"),
        REDEFINES("R"),
        SPANNED_FILE("S"),
        UNDEFINED_FORMAT_FILE("U"),
        VARIABLE_LENGTH_FILE("V"),
        VARIABLE_LENGTH_BLOCKED_FILE("VB");

        private final String code;

        DataDefinitionAttribute(String code) {
            this.code = code;
        }
    }
}
