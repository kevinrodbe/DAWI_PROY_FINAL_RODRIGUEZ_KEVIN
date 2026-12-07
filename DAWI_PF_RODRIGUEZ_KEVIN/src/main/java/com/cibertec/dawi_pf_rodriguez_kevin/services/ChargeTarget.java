package com.cibertec.dawi_pf_rodriguez_kevin.services;

import com.cibertec.dawi_pf_rodriguez_kevin.entity.MemberEntity;
import com.cibertec.dawi_pf_rodriguez_kevin.entity.StallEntity;
import lombok.Builder;

@Builder
public record ChargeTarget(MemberEntity member, StallEntity stall) {

    public String chargeKey(Long conceptId, String period) {
        Long stallId = stall == null ? 0L : stall.getId();
        return String.join("-", String.valueOf(conceptId), String.valueOf(member.getId()),
                String.valueOf(stallId), period);
    }
}
