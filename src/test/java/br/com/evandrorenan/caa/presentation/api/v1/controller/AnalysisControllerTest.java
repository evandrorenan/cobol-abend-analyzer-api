package br.com.evandrorenan.caa.presentation.api.v1.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.startsWith;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

@WebMvcTest(AnalysisController.class)
@AutoConfigureMockMvc(addFilters = false)
class AnalysisControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldAcceptMultipartFilesAndReturnJobId() throws Exception {
        MockMultipartFile sysdump = new MockMultipartFile("sysdump", "dump.txt", "text/plain", "dummy content".getBytes());
        MockMultipartFile report = new MockMultipartFile("report", "report.txt", "text/plain", "dummy report".getBytes());

        mockMvc.perform(multipart("/api/v1/analyze")
                .file(sysdump)
                .file(report))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.jobId").value(startsWith("job-")));
    }
}
