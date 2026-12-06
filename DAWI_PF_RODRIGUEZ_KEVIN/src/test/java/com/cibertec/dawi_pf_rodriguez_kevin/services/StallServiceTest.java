package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.dtos.StallResponseDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.OwnerType;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.StallEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ConflictException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.StallMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IMemberRepository;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IStallRepository;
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
class StallServiceTest {

    @Mock
    private IStallRepository stallRepository;

    @Mock
    private IMemberRepository memberRepository;

    @Spy
    private StallMapper stallMapper;

    @InjectMocks
    private StallService stallService;

    @Test
    void createsAStallOwnedByTheAssociation() {
        when(stallRepository.save(any(StallEntity.class))).thenAnswer(call -> call.getArgument(0));

        StallResponseDTO response = stallService.create(StallRequestDTO.builder().code(" a-01 ").build());

        assertEquals("A-01", response.getCode());
        assertEquals(OwnerType.ASSOCIATION, response.getOwnerType());
    }

    @Test
    void assignsAStallToAMember() {
        MemberEntity member = MemberEntity.builder().id(2L).firstName("Ana").lastName("Lopez").build();
        when(stallRepository.findById(1L)).thenReturn(Optional.of(StallEntity.builder().id(1L).build()));
        when(memberRepository.findById(2L)).thenReturn(Optional.of(member));
        when(stallRepository.save(any(StallEntity.class))).thenAnswer(call -> call.getArgument(0));

        StallResponseDTO response = stallService.update(1L, StallRequestDTO.builder().code("A-01").memberId(2L).build());

        assertEquals(OwnerType.MEMBER, response.getOwnerType());
        assertEquals("Ana Lopez", response.getOwnerName());
    }

    @Test
    void listsAndFindsStalls() {
        StallEntity stall = StallEntity.builder().id(1L).code("A-01").build();
        when(stallRepository.findAllByOrderByCodeAsc()).thenReturn(List.of(stall));
        when(stallRepository.findById(1L)).thenReturn(Optional.of(stall));

        assertEquals(1, stallService.findAll().size());
        assertEquals("A-01", stallService.findById(1L).getCode());
    }

    @Test
    void rejectsDuplicatedCodes() {
        StallRequestDTO request = StallRequestDTO.builder().code("A-01").build();
        when(stallRepository.existsByCode("A-01")).thenReturn(true);
        when(stallRepository.findById(1L)).thenReturn(Optional.of(StallEntity.builder().id(1L).build()));
        when(stallRepository.existsByCodeAndIdNot("A-01", 1L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> stallService.create(request));
        assertThrows(ConflictException.class, () -> stallService.update(1L, request));
    }

    @Test
    void failsWhenTheOwnerOrTheStallDoNotExist() {
        StallRequestDTO request = StallRequestDTO.builder().code("A-01").memberId(9L).build();

        assertThrows(ResourceNotFoundException.class, () -> stallService.create(request));
        assertThrows(ResourceNotFoundException.class, () -> stallService.findById(9L));
    }
}
