package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.ChargeConceptRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.ChargeConceptEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ConflictException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.ChargeConceptMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IChargeConceptRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChargeConceptServiceTest {

    @Mock
    private IChargeConceptRepository conceptRepository;

    @Spy
    private ChargeConceptMapper conceptMapper;

    @InjectMocks
    private ChargeConceptService conceptService;

    private final ChargeConceptRequestDTO request = ChargeConceptRequestDTO.builder().name(" Limpieza ").build();

    @Test
    void createsListsAndUpdatesConcepts() {
        ChargeConceptEntity concept = ChargeConceptEntity.builder().id(1L).name("Limpieza").build();
        when(conceptRepository.save(any(ChargeConceptEntity.class))).thenAnswer(call -> call.getArgument(0));
        when(conceptRepository.findAllByOrderByNameAsc()).thenReturn(List.of(concept));
        when(conceptRepository.findById(1L)).thenReturn(Optional.of(concept));

        assertEquals("Limpieza", conceptService.create(request).getName());
        assertEquals(1, conceptService.findAll().size());
        assertEquals(1L, conceptService.update(1L, request).getId());
    }

    @Test
    void rejectsDuplicatedNames() {
        when(conceptRepository.existsByNameIgnoreCase("Limpieza")).thenReturn(true);
        when(conceptRepository.findById(1L)).thenReturn(Optional.of(ChargeConceptEntity.builder().id(1L).build()));
        when(conceptRepository.existsByNameIgnoreCaseAndIdNot("Limpieza", 1L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> conceptService.create(request));
        assertThrows(ConflictException.class, () -> conceptService.update(1L, request));
    }

    @Test
    void failsWhenTheConceptDoesNotExist() {
        assertThrows(ResourceNotFoundException.class, () -> conceptService.update(9L, request));
    }
}
