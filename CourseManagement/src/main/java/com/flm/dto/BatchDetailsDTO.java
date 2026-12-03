package com.flm.dto;

import java.time.LocalDate;

import com.flm.enums.BatchStatus;

import lombok.Builder;

@Builder
public record BatchDetailsDTO(Long id,

		String batchName,

		LocalDate startDate,

		LocalDate endDate,

		BatchStatus status,

		Long courseId,

		String courseTitle

) {

}
