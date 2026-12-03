package com.flm.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.flm.dto.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler({ EnrollmentNotFoundException.class, PaymentNotFoundException.class })
	public ResponseEntity<ErrorResponseDTO> handleNotFound(RuntimeException ex) {
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
	}

	@ExceptionHandler(EnrollmentAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDTO> handleEnrollmentAlreadyExists(EnrollmentAlreadyExistsException ex) {
		return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage());
	}

	@ExceptionHandler(InvalidEnrollmentStateException.class)
	public ResponseEntity<ErrorResponseDTO> handleInvalidEnrollmentState(InvalidEnrollmentStateException ex) {
		return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
	}

	private ResponseEntity<ErrorResponseDTO> buildErrorResponse(HttpStatus status, String message) {
		ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(status.value(), message, LocalDateTime.now());
		return new ResponseEntity<ErrorResponseDTO>(errorResponseDTO, status);
	}

}
