package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DB2PrecompilerMetadata {
    private String db2Version;
    private String db2Release;
    private List<String> optionsUsed;
    private String bindManagerName;

    public List<String> getOrCreateOptionsUsed() {
        if (optionsUsed == null) {
            optionsUsed = new ArrayList<>();
        }
        return optionsUsed;
    }
}
