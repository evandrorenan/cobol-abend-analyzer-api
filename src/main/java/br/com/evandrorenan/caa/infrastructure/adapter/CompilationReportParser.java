package br.com.evandrorenan.caa.infrastructure.adapter;

import br.com.evandrorenan.caa.infrastructure.adapter.states.dto.CompilationReport;
import br.com.evandrorenan.caa.infrastructure.adapter.states.dto.CompilationReport.CompilationReportBuilder;
import br.com.evandrorenan.caa.infrastructure.adapter.states.DB2PrecompilerInfoParser;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import static br.com.evandrorenan.caa.infrastructure.adapter.AnchorCheckMethod.CONTAINS;
import static br.com.evandrorenan.caa.infrastructure.adapter.AnchorCheckMethod.STARTS_WITH;

public interface CompilationReportParser {

    Logger log = LoggerFactory.getLogger(CompilationReportParser.class);

    static CompilationReport parse(MultipartFile compilationReportFile) {
        CompilationReport report = new CompilationReport();
        Stream<String> stringStream = buildBufferedLines(compilationReportFile);
        stringStream.forEach(line -> {
            var currentState = ParsingState.getStateByLine(line);
            currentState.getParser().parse(line, report);
        });
        return null;
    }

    private static Stream<String> buildBufferedLines(MultipartFile compilationReportFile) {
        try {
            InputStreamReader reader = new InputStreamReader(compilationReportFile.getInputStream(), StandardCharsets.UTF_8);
            BufferedReader bufferedReader = new BufferedReader(reader);
            Stream<String> lines = bufferedReader.lines();
            return lines;
        } catch (IOException e) {
            log.warn("Error reading compilation report file", e);
            return Stream.empty();
        }
    }
}

enum AnchorCheckMethod {
    STARTS_WITH,
    CONTAINS
}

@Component
@Getter
enum ParsingState {
    DB2_PRECOMPILER_INFO(STARTS_WITH, "DB2 SQL PRECOMPILER", new DB2PrecompilerInfoParser()),
    COBOL_COMPILATION_INFO(STARTS_WITH, "Invocation parameters", null),
    DATA_NAMES_CROSS_REFERENCE(CONTAINS, "Cross-reference of data names", null),
    PROCEDURES_CROSS_REFERENCE(CONTAINS, "Cross-reference of procedures", null),
    PROGRAMS_CROSS_REFERENCE(CONTAINS, "Cross-reference of programs", null),
    DATA_DIVISION_ITEMS(STARTS_WITH, "Data Division Map", null),
    STATEMENT_INDEX_ITEMS(STARTS_WITH, "LINE #  HEXLOC  VERB", null),
    COMPILER_MESSAGES(STARTS_WITH, "Message code  Message text", null),
    PROCESSING_OPTIONS(CONTAINS, "Message code  Message text", null),
    SAVE_OPERATION_ATTRIBUTES(STARTS_WITH, "SAVE OPERATION SUMMARY", null),
    SAVE_MODULE_ATTRIBUTES(STARTS_WITH, "SAVE MODULE ATTRIBUTES", null);

    private final AnchorCheckMethod anchorCheckMethod;
    private final String anchor;
    private final CompilationReportStateParser parser;

    ParsingState(AnchorCheckMethod anchorCheckMethod, String anchor, CompilationReportStateParser parser) {
        this.anchorCheckMethod = anchorCheckMethod;
        this.anchor = anchor;
        this.parser = parser;
    }

    public static ParsingState getStateByLine(String line) {
        for (ParsingState state : ParsingState.values()) {
            if (state.anchorCheckMethod == STARTS_WITH && line.startsWith(state.getAnchor())) {
                return state;
            } else if (state.anchorCheckMethod == CONTAINS && line.contains(state.getAnchor())) {
                return state;
            }
        }
        return null;
    }
}
