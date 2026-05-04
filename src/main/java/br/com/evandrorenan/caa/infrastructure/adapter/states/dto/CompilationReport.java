package br.com.evandrorenan.caa.infrastructure.adapter.states.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class CompilationReport {
    private GeneralMetadata generalMetadata;
    private DB2PrecompilerInfo db2PrecompilerInfo;
    private CobolCompilationInfo cobolCompilationInfo;
    private List<DataNamesCrossReference> dataNamesCrossReferences;
    private List<ProceduresCrossReference> proceduresCrossReferences;
    private List<ProgramsCrossReference> programsCrossReferences;
    private List<DataDivisionItem> dataDivisionItems;
    private List<StatementIndex> statementIndexItems;
    private List<CompilerMessage> compilerMessages;
    private Map<String, String> processingOptions;
    private Map<String, String> saveOperationAttributes;
    private Map<String, String> saveModuleAttributes;

    public DB2PrecompilerInfo getOrCreateDb2PrecompilerInfo() {
        if (db2PrecompilerInfo == null) {
            db2PrecompilerInfo = new DB2PrecompilerInfo();
        }
        return db2PrecompilerInfo;
    }
}

//PGT ignored
//Literal pool map ignored

;

