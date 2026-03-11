package com.jsp.ESOP.service;

import com.jsp.ESOP.dto.AppResponseDTO;
import com.jsp.ESOP.dto.GrantDTO;

import java.math.BigInteger;
import java.util.List;

public interface GrantService {

    public AppResponseDTO processUploadGrant(List<GrantDTO> dtoList);

    public AppResponseDTO processGetGrants();

    public AppResponseDTO processGetGrantById(BigInteger altKey);

    public AppResponseDTO processGetGrantByPlanId(BigInteger planId);

    public AppResponseDTO processGetGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId,
                                                                            String grantStatus,
                                                                           String allocationStatus);

    public AppResponseDTO updateGrantStatusAndGrantDate(List<BigInteger>altKeyList);

    public AppResponseDTO  processAcceptGrants(List<BigInteger> altKeyList) ;

    public AppResponseDTO approved(BigInteger planId);
}

