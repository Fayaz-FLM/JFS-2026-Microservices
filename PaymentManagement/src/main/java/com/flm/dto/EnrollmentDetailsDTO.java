package com.flm.dto;

import com.flm.enums.EnrollmentStatus;

import lombok.Builder;

@Builder
public record EnrollmentDetailsDTO(Long id,

		Long studentId,

		Long batchId,

		Double amount,

		EnrollmentStatus status

) {

}
