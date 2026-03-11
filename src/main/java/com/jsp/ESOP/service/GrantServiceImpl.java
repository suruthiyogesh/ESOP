package com.jsp.ESOP.service;

import com.jsp.ESOP.dto.AppResponseDTO;
import com.jsp.ESOP.dto.GrantDTO;
import com.jsp.ESOP.entity.GrantEntity;
import com.jsp.ESOP.repository.GrantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GrantServiceImpl implements GrantService {
    @Autowired
    private GrantRepository grantRepository;

    @Override
    public AppResponseDTO processUploadGrant(List<GrantDTO> dtoList) {
        AppResponseDTO appResponseDTO = null;

        try {
            List<GrantEntity> grantEntityList =
                    dtoList.stream()
                            .map(GrantEntity::new)
                            .collect(Collectors.toList());
            grantEntityList = grantRepository.saveAll(grantEntityList);
            appResponseDTO = new AppResponseDTO("200", "null", "SUCCESS", grantEntityList);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", "null");
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrants() {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.findAll();
            appResponseDTO = new AppResponseDTO("200", "null", "SUCCESS", grantEntityList);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", "null");
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrantById(BigInteger altKey) {
        AppResponseDTO appResponseDTO = null;
        try {
            Optional<GrantEntity> grantEntityList = grantRepository.findById(altKey);
            appResponseDTO = new AppResponseDTO("200", "null", "SUCCESS", grantEntityList);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", "null");
        }
        return appResponseDTO;


    }

    @Override
    public AppResponseDTO processGetGrantByPlanId(BigInteger planId) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.getGrantByPlanId(planId);
            appResponseDTO = new AppResponseDTO("200", "null", "SUCCESS", grantEntityList);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", "null");
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId,
                                                                                   String grantStatus,
                                                                                   String allocationStatus) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.getGrantByPlanIdAndGrantStatusAndAllocationStatus(planId,
                    grantStatus,
                    allocationStatus);
            appResponseDTO = new AppResponseDTO("200", "null", "SUCCESS", grantEntityList);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", "null");
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO updateGrantStatusAndGrantDate(List<BigInteger> altKeyList) {
        AppResponseDTO appResponseDTO = null;
        try{
            grantRepository.updateGrantStatusAndGrantDate("APPROVED",new Date() ,altKeyList);
            appResponseDTO = new AppResponseDTO("200",null,"SUCCESS",null);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "Failure",null);
        }
        return appResponseDTO;


    }

    @Override
    public AppResponseDTO processAcceptGrants(List<BigInteger> altKeyList) {
        AppResponseDTO appResponseDTO = null;
        try{
            grantRepository.processAcceptGrants("APPROVED",new Date() ,altKeyList);

            appResponseDTO = new AppResponseDTO("200",null,"SUCCESS",null);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "Failure",null);
        }
        return appResponseDTO;

    }

    @Override
    public AppResponseDTO approved(BigInteger planId) {
        AppResponseDTO appResponseDTO = null;
        try{
            List<GrantEntity> grantEntityList=grantRepository.approved("Approved" ,
                    "Approved","Pending","Yes", planId);

            appResponseDTO = new AppResponseDTO("200",null,"SUCCESS",null);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "Failure",null);
        }
        return appResponseDTO;

    }

}