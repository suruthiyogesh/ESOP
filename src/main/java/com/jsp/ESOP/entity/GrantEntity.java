package com.jsp.ESOP.entity;

import com.jsp.ESOP.dto.GrantDTO;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Data
@Entity
@Table(name="grants_master")
public class GrantEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="alt_key")
    private Long altKey;   // Prefer Long instead of BigInteger

    @Column(name = "emp_id")
    private BigInteger empId;

    @Column(name = "grant_number")
    private Long grantNumber;

    @Column(name = "grant_price")
    private Double grantPrice;

    @Column(name = "grant_status")
    private String grantStatus = "PENDING";

    @Column(name = "allocation_status")
    private String allocationStatus = "PENDING";

    @Column(name="grant_date")
    private Date grantDate;

    @Column(name="is_accepted")
    private String isAccepted = "NO";

    @Column(name = "accepted_date")
    private Date acceptedDate;

    @Column(name="plan_id")
    private BigInteger planId;

    @Column(name="frequency")
    private Long frequency;

    @Column(name = "create_date")
    private Date createDate = new Date();

    @Column(name = "modified_date")
    private Date modifiedDate;

    public GrantEntity(GrantDTO grantDTO){
        this.grantNumber=grantDTO.getGrantnumber();
        this.grantPrice=grantDTO.getGrantPrice();
        this.frequency=grantDTO.getFrequency();
        this.planId=grantDTO.getPlanId();
        this.empId=grantDTO.getEmpId();

    }

}