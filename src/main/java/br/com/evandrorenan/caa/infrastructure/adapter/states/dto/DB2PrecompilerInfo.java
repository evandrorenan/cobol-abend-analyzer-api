package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

import java.util.List;

@Data
public class DB2PrecompilerInfo {
    private DB2PrecompilerMetadata metadata;
    private List<DB2PrecompilerLine> precompiledSourceLines;

    public DB2PrecompilerMetadata getOrCreateMetadata() {
        if (metadata == null) {
            metadata = new DB2PrecompilerMetadata();
        }
        return metadata;
    }
}

