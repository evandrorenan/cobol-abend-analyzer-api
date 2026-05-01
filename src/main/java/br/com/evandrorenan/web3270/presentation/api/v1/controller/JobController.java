package br.com.evandrorenan.web3270.presentation.api.v1.controller;

import br.com.evandrorenan.web3270.presentation.api.v1.dto.JobApiDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobController {

    @GetMapping("/{jobId}/status")
    public ResponseEntity<JobApiDto.JobStatus> getJobStatus(@PathVariable String jobId) {
        // MOCK IMPLEMENTATION
        return ResponseEntity.ok(new JobApiDto.JobStatus("COMPLETED", "Job is COMPLETED"));
    }

    @GetMapping("/{jobId}/source")
    public ResponseEntity<JobApiDto.SourceLinesResponse> getSource(
            @PathVariable String jobId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "100") int limit) {
        // MOCK IMPLEMENTATION
        List<JobApiDto.SourceLine> lines = List.of(
            new JobApiDto.SourceLine(105, "000105  COMPUTE WS-TOTAL = WS-VAL1 / WS-VAL2.  *> ABEND HERE")
        );
        return ResponseEntity.ok(new JobApiDto.SourceLinesResponse(lines, 600));
    }

    @GetMapping("/{jobId}/variables")
    public ResponseEntity<JobApiDto.VariablesResponse> getVariables(
            @PathVariable String jobId,
            @RequestParam(required = false) String parentId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "50") int limit,
            @RequestParam(defaultValue = "false") boolean full) {
        // MOCK IMPLEMENTATION
        List<JobApiDto.Variable> vars;
        if (parentId != null) {
            vars = List.of(
                new JobApiDto.Variable(parentId + "-child1", "WS-CHILD-1", "PIC X(10)", "CHILD DATA", false, false, null)
            );
        } else {
            vars = List.of(
                new JobApiDto.Variable("var1", "WS-GROUP-1", "GROUP", "", true, false, null),
                new JobApiDto.Variable("var2", "WS-VAL1", "PIC 9(3)", "100", false, false, null),
                new JobApiDto.Variable("var3", "WS-VAL2", "PIC 9(3)", "000", false, true, null)
            );
        }
        return ResponseEntity.ok(new JobApiDto.VariablesResponse(vars, vars.size()));
    }

    @GetMapping("/{jobId}/variables/{varId}")
    public ResponseEntity<JobApiDto.Variable> getVariableDetail(
            @PathVariable String jobId,
            @PathVariable String varId,
            @RequestParam(defaultValue = "false") boolean truncate) {
        // MOCK IMPLEMENTATION
        return ResponseEntity.ok(new JobApiDto.Variable(varId, "VAR-" + varId, "PIC X(100)", "FULL CONTENT OF VARIABLE", false, false, false));
    }

    @GetMapping("/{jobId}/annotations")
    public ResponseEntity<List<JobApiDto.Annotation>> getAnnotations(@PathVariable String jobId) {
        // MOCK IMPLEMENTATION
        return ResponseEntity.ok(List.of(
            new JobApiDto.Annotation(105, "Abend S0C7 (Data Exception)", "ERROR", null),
            new JobApiDto.Annotation(105, "Invalid decimal data in WS-VAL2", "WARNING", "var3")
        ));
    }
}
