package com.flm.builder;

import com.flm.dto.EnrollmentDetailsDTO;
import com.flm.dto.EnrollmentRequestDTO;
import com.flm.entity.Enrollment;

public class EnrollmentBuilder {

	public static Enrollment buildEnrollmentFromEnrollmentRequestDTO(EnrollmentRequestDTO enrollmentRequestDTO) {

		return Enrollment.builder()
			.studentId(enrollmentRequestDTO.studentId())
			.batchId(enrollmentRequestDTO.batchId())
			.amount(enrollmentRequestDTO.amount())
			.build();

	}

	public static EnrollmentDetailsDTO buildEnrollmentDetailsDTOFromEnrollment(Enrollment enrollment) {

		return EnrollmentDetailsDTO.builder()
			.id(enrollment.getId())
			.studentId(enrollment.getStudentId())
			.batchId(enrollment.getBatchId())
			.amount(enrollment.getAmount())
			.status(enrollment.getStatus())
			.build();

	}

}
