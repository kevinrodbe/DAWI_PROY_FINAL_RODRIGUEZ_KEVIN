package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.dtos.MemberRequestDTO;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ConflictException;
import com.cibertec.dawi_pf_rodriguez_kevin.exceptions.ResourceNotFoundException;
import com.cibertec.dawi_pf_rodriguez_kevin.mappers.MemberMapper;
import com.cibertec.dawi_pf_rodriguez_kevin.repositories.IMemberRepository;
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
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MemberServiceTest {

    @Mock
    private IMemberRepository memberRepository;

    @Spy
    private MemberMapper memberMapper;

    @InjectMocks
    private MemberService memberService;

    private final MemberRequestDTO request = MemberRequestDTO.builder()
            .documentNumber("12345678")
            .firstName(" Ana ")
            .lastName("Lopez")
            .build();

    @Test
    void listsAndFindsMembers() {
        MemberEntity member = MemberEntity.builder().id(1L).firstName("Ana").lastName("Lopez").build();
        when(memberRepository.findAllByOrderByLastNameAscFirstNameAsc()).thenReturn(List.of(member));
        when(memberRepository.findById(1L)).thenReturn(Optional.of(member));

        assertEquals(1, memberService.findAll().size());
        assertEquals("Ana", memberService.findById(1L).getFirstName());
    }

    @Test
    void createsAMember() {
        when(memberRepository.save(any(MemberEntity.class))).thenAnswer(call -> call.getArgument(0));

        assertEquals("Ana", memberService.create(request).getFirstName());
    }

    @Test
    void rejectsADuplicatedDocumentOnCreate() {
        when(memberRepository.existsByDocumentNumber("12345678")).thenReturn(true);

        assertThrows(ConflictException.class, () -> memberService.create(request));
        verify(memberRepository, never()).save(any());
    }

    @Test
    void updatesAMember() {
        MemberEntity member = MemberEntity.builder().id(1L).build();
        when(memberRepository.findById(1L)).thenReturn(Optional.of(member));
        when(memberRepository.save(member)).thenReturn(member);

        assertEquals("Lopez", memberService.update(1L, request).getLastName());
    }

    @Test
    void rejectsADuplicatedDocumentOnUpdate() {
        when(memberRepository.findById(1L)).thenReturn(Optional.of(MemberEntity.builder().id(1L).build()));
        when(memberRepository.existsByDocumentNumberAndIdNot("12345678", 1L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> memberService.update(1L, request));
    }

    @Test
    void failsWhenTheMemberDoesNotExist() {
        assertThrows(ResourceNotFoundException.class, () -> memberService.findById(9L));
    }
}
