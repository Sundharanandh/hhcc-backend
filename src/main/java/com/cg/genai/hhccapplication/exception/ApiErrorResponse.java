package com.cg.genai.hhccapplication.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class ApiErrorResponse {
    private String code;
    private String message;
    private Object details;
	public ApiErrorResponse(String code, String message, Object details) {
		super();
		this.code = code;
		this.message = message;
		this.details = details;
	}
    
}
