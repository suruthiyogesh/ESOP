package com.jsp.ESOP.repository;

import com.jsp.ESOP.entity.GrantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
@Repository
public interface GrantRepository extends JpaRepository <GrantEntity , BigInteger> {

    @Query(value = "from GrantEntity where planId=:planId")
    List<GrantEntity> getGrantByPlanId(BigInteger planId);

    @Query(value = "from GrantEntity where planId=:pId and  grantStatus=:gs and allocationStatus=:as ")
    List<GrantEntity> getGrantByPlanIdAndGrantStatusAndAllocationStatus(@Param("pId") BigInteger planId,
                                                                        @Param("gs") String grantStatus,
                                                                        @Param("as") String allocationStatus);

    @Modifying
    @Transactional
    @Query(value = "update GrantEntity set grantStatus=:grantStatus,"+"grantDate=:grantDate where altKey IN: List")
    List<GrantEntity> updateGrantStatusAndGrantDate(
            @Param("grantStatus") String grantStatus,
            @Param("grantDate") Date grantDate,
            @Param("altKey") List<BigInteger>altKey);

    @Modifying
    @Transactional
    @Query(value = "update GrantEntity set isAccepted=:ia,"+"acceptedDate=:ad where" +" altKey IN:list")

    void processAcceptGrants(@Param("ia") String isAccepted,
                             @Param("ad") Date acceptedDate,
                             @Param("list") List<BigInteger> altKeyList);
    @Modifying
    @Transactional
    @Query(value = "from GrantEntity where grantStatus=:approved and allocationStatus=:pending and isAccepted=:yes")

    List<GrantEntity> approved(
                  @Param("approved")String grantStatus,
                  @Param("pending") String allocationStatus,
                  @Param("yes") String isAccepted
                  );

}

