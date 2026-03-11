package com.jsp.ESOP.controller;

import com.jsp.ESOP.dto.AppResponseDTO;
import com.jsp.ESOP.dto.GrantDTO;
import com.jsp.ESOP.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.math.BigInteger;
import java.util.List;
@RestController
public class GrantController {
    @Autowired
    private GrantService grantService;

    @RequestMapping("/uploadGrants")
    public @ResponseBody AppResponseDTO uploadGrant(@RequestBody List<GrantDTO> dtoList) {

        return grantService.processUploadGrant(dtoList);
    }

    @RequestMapping("/getGrants")
    public @ResponseBody AppResponseDTO getGrants() {
        return grantService.processGetGrants();
    }

    @RequestMapping("/getGrantById/{altkey}")
    public @ResponseBody AppResponseDTO getGrantById(@PathVariable("altkey") BigInteger altkey) {
        return grantService.processGetGrantById(altkey);
    }

    @RequestMapping("/getGrantByPlanId/{planId}")
    public @ResponseBody AppResponseDTO  getGrantByPlanId(@PathVariable("planId") BigInteger planId) {
        return grantService.processGetGrantByPlanId(planId);
    }

    @RequestMapping("/getGrantByPlanId/{pId}/{gs}/{as}")
    public @ResponseBody AppResponseDTO getGrantByPlanIdAndGrantStatusAndAllocationStatus(
            @PathVariable("pId") BigInteger planId,
            @PathVariable("gs") String grantStatus,
            @PathVariable("as") String allocationStatus){
        return grantService.processGetGrantByPlanIdAndGrantStatusAndAllocationStatus(planId, grantStatus, allocationStatus);
    }
    @RequestMapping(value = "getGrantsApprovalByAltKey")
    public @ResponseBody AppResponseDTO UpdateApprovalGrantStatusAndGrantDate (@RequestBody List<BigInteger> altKeyList){
        return grantService.updateGrantStatusAndGrantDate(altKeyList);
    }

    @RequestMapping(value = "acceptGrants")
    public @ResponseBody AppResponseDTO approveGrants (@RequestBody List<BigInteger> altKeyList){
        return grantService.processAcceptGrants(altKeyList);
    }
    @RequestMapping(value="/approveed")
   public @ResponseBody AppResponseDTO approved(BigInteger planId){
     return grantService.approved(planId);
   }
}


