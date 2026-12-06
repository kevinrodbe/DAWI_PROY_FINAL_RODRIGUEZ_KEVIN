package com.cibertec.dawi_pf_rodriguez_kevin.controllers;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.GlobalExceptionHandler;
import com.cibertec.dawi_pf_rodriguez_kevin.services.IStallService;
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
class StallControllerTest {

    private static final String BODY = """
            {"code":"A-01","memberId":1}
            """;

    @Mock
    private IStallService stallService;

    @InjectMocks
    private StallController stallController;

    @Test
    void exposesTheStallEndpoints() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(stallController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        StallResponseDTO response = StallResponseDTO.builder().id(1L).build();
        when(stallService.findAll()).thenReturn(List.of(response));
        when(stallService.findById(1L)).thenReturn(response);
        when(stallService.create(any())).thenReturn(response);
        when(stallService.update(eq(1L), any())).thenReturn(response);

        mockMvc.perform(get("/api/v1/stalls")).andExpect(status().isOk());
        mockMvc.perform(get("/api/v1/stalls/1")).andExpect(status().isOk());
        mockMvc.perform(post("/api/v1/stalls").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isCreated());
        mockMvc.perform(put("/api/v1/stalls/1").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isOk());
    }
}
