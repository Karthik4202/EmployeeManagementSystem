package com.pgsnsofttech.ems.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.pgsnsofttech.ems.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>>
    handleEmployeeNotFoundException(
            EmployeeNotFoundException ex) {

        return buildErrorResponse(
                ex.getMessage(),
                HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>> handleUsernameAlreadyExistsException(
    		UsernameAlreadyExistsException ex){
    	
    	return buildErrorResponse(
    			ex.getMessage(),
    			HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(InvalidUserException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>> handleInvalidUserException(
    		InvalidUserException ex) {
    	
    	return buildErrorResponse(
    			ex.getMessage(),
    			HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>>
    handleDepartmentNotFoundException(
            DepartmentNotFoundException ex) {

        return buildErrorResponse(
                ex.getMessage(),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>>
    handleDuplicateEmailException(
            DuplicateEmailException ex) {

        return buildErrorResponse(
                ex.getMessage(),
                HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DepartmentAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>>
    handleDepartmentAlreadyExistsException(
            DepartmentAlreadyExistsException ex) {

        return buildErrorResponse(
                ex.getMessage(),
                HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(ReportNotFoundException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>>
    handleReportNotFoundException(
    		ReportNotFoundException ex) {
    	
    	return buildErrorResponse(
    			ex.getMessage(),
    			HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>>
    handleValidationException(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        return buildErrorResponse(
                message,
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<ErrorResponse>>
    handleGenericException(
            Exception ex) {
    	ex.printStackTrace();

        return buildErrorResponse(
                "Something went wrong",
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<String>> handleAccessDeniedException(
            AccessDeniedException ex) {

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(
                        ApiResponse.<String>builder()
                                .success(false)
                                .message("Access Denied")
                                .data(null)
                                .build()
                );
    }

    private ResponseEntity<ApiResponse<ErrorResponse>> buildErrorResponse(
            String message,
            HttpStatus status) {

        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(status)
                .body(
                        ApiResponse.<ErrorResponse>builder()
                                .success(false)
                                .message("Request Failed")
                                .data(errorResponse)
                                .build()
                );
    }
}