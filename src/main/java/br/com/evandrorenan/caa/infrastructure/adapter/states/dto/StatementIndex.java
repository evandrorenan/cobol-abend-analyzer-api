package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

@Data
public class StatementIndex {
    private String sourceLineId;
    private String sourceLineHexloc;
    private String verb;
}
