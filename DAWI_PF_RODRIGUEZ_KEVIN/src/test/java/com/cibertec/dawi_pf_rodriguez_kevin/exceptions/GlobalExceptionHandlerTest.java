package com.cibertec.dawi_pf_rodriguez_kevin.exceptions;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GlobalExceptionHandlerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new FailingController())
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void mapsBusinessExceptionsToTheirStatus() throws Exception {
        mockMvc.perform(get("/fail/not-found"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("missing"))
                .andExpect(jsonPath("$.path").value("/fail/not-found"));
        mockMvc.perform(get("/fail/conflict")).andExpect(status().isConflict());
        mockMvc.perform(get("/fail/rule")).andExpect(status().isBadRequest());
        mockMvc.perform(get("/fail/lock")).andExpect(status().isConflict());
        mockMvc.perform(get("/fail/other"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.message").value("Ocurrió un error inesperado"));
    }

    @Test
    void reportsInvalidFields() throws Exception {
        mockMvc.perform(post("/fail").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("name: es obligatorio"));
    }

    @Test
    void rejectsMalformedBody() throws Exception {
        mockMvc.perform(post("/fail").contentType(MediaType.APPLICATION_JSON).content("{bad"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("La solicitud no es válida"));
    }

    @Getter
    @Setter
    static class Payload {

        @NotBlank(message = "es obligatorio")
        private String name;
    }

    @RestController
    static class FailingController {

        @GetMapping("/fail/{type}")
        public void fail(@PathVariable String type) {
            throw switch (type) {
                case "not-found" -> new ResourceNotFoundException("missing");
                case "conflict" -> new ConflictException("duplicated");
                case "rule" -> new BusinessRuleException("invalid");
                case "lock" -> new OptimisticLockingFailureException("locked");
                default -> new IllegalStateException("boom");
            };
        }

        @PostMapping("/fail")
        public void create(@RequestBody @Valid Payload payload) {
        }
    }
}
