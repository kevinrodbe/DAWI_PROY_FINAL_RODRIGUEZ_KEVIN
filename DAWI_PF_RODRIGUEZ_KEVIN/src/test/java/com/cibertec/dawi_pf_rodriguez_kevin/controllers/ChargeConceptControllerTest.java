package com.cibertec.dawi_pf_rodriguez_kevin.controllers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.GlobalExceptionHandler;
import com.cibertec.dawi_pf_rodriguez_kevin.services.IChargeConceptService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ChargeConceptControllerTest {

    private static final String BODY = """
            {"name":"Limpieza"}
            """;

    @Mock
    private IChargeConceptService conceptService;

    @InjectMocks
    private ChargeConceptController conceptController;

    @Test
    void exposesTheConceptEndpoints() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(conceptController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        ChargeConceptResponseDTO response = ChargeConceptResponseDTO.builder().id(1L).build();
        when(conceptService.findAll()).thenReturn(List.of(response));
        when(conceptService.create(any())).thenReturn(response);
        when(conceptService.update(eq(1L), any())).thenReturn(response);

        mockMvc.perform(get("/api/v1/charge-concepts")).andExpect(status().isOk());
        mockMvc.perform(post("/api/v1/charge-concepts").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isCreated());
        mockMvc.perform(put("/api/v1/charge-concepts/1").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isOk());
    }
}
