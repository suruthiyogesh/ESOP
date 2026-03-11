package com.jsp.ESOP.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class AppResponseDTO {
    private String statusCode;
    private String error_message;
    private String status;
    private  Object data;



}
