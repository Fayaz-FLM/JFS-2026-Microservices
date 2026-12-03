package com.flm.dto;

import com.flm.enums.CourseStatus;

import lombok.Builder;

@Builder
public record CourseDetailsDTO(Long id,

		String title,

		String description,

		Double price,

		CourseStatus status

) {

}
