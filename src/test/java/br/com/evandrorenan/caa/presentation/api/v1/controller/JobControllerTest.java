package br.com.evandrorenan.caa.presentation.api.v1.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

@WebMvcTest(JobController.class)
@AutoConfigureMockMvc(addFilters = false)
class JobControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnJobStatus() throws Exception {
        mockMvc.perform(get("/api/v1/jobs/job-123/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"))
                .andExpect(jsonPath("$.message").value("Job is COMPLETED"));
    }

    @Test
    void shouldReturnJobSource() throws Exception {
        mockMvc.perform(get("/api/v1/jobs/job-123/source")
                .param("page", "1")
                .param("limit", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalLines").value(600))
                .andExpect(jsonPath("$.lines[0].lineNumber").value(105))
                .andExpect(jsonPath("$.lines[0].content").exists());
    }

    @Test
    void shouldReturnJobVariablesRoot() throws Exception {
        mockMvc.perform(get("/api/v1/jobs/job-123/variables"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalVariables").value(3))
                .andExpect(jsonPath("$.variables[0].id").value("var1"))
                .andExpect(jsonPath("$.variables[0].hasChildren").value(true));
    }

    @Test
    void shouldReturnJobVariablesChildren() throws Exception {
        mockMvc.perform(get("/api/v1/jobs/job-123/variables")
                .param("parentId", "var1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalVariables").value(1))
                .andExpect(jsonPath("$.variables[0].id").value("var1-child1"))
                .andExpect(jsonPath("$.variables[0].hasChildren").value(false));
    }

    @Test
    void shouldReturnVariableDetail() throws Exception {
        mockMvc.perform(get("/api/v1/jobs/job-123/variables/var-abc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("var-abc"))
                .andExpect(jsonPath("$.name").value("VAR-var-abc"))
                .andExpect(jsonPath("$.isTruncated").value(false));
    }

    @Test
    void shouldReturnAnnotations() throws Exception {
        mockMvc.perform(get("/api/v1/jobs/job-123/annotations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].lineNumber").value(105))
                .andExpect(jsonPath("$[0].type").value("ERROR"))
                .andExpect(jsonPath("$[1].variableId").value("var3"));
    }
}
