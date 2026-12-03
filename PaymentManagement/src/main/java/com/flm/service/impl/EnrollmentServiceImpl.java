package com.flm.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flm.builder.EnrollmentBuilder;
import com.flm.dao.EnrollmentRepository;
import com.flm.dto.EnrollmentDetailsDTO;
import com.flm.dto.EnrollmentRequestDTO;
import com.flm.entity.Enrollment;
import com.flm.enums.EnrollmentStatus;
import com.flm.exception.EnrollmentAlreadyExistsException;
import com.flm.exception.EnrollmentNotFoundException;
import com.flm.exception.InvalidEnrollmentStateException;
import com.flm.service.EnrollmentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

	private final EnrollmentRepository enrollmentRepository;

	@Override
	public EnrollmentDetailsDTO addEnrollment(EnrollmentRequestDTO enrollmentRequestDTO) {

		if (enrollmentRepository.existsByStudentIdAndBatchIdAndStatusNot(enrollmentRequestDTO.studentId(),
				enrollmentRequestDTO.batchId(), EnrollmentStatus.CANCELLED)) {
			throw new EnrollmentAlreadyExistsException(enrollmentRequestDTO.studentId(), enrollmentRequestDTO.batchId());
		}

		Enrollment enrollment = EnrollmentBuilder.buildEnrollmentFromEnrollmentRequestDTO(enrollmentRequestDTO);

		Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

		return EnrollmentBuilder.buildEnrollmentDetailsDTOFromEnrollment(savedEnrollment);

	}

	@Override
	public EnrollmentDetailsDTO getEnrollmentById(Long id) {

		Enrollment enrollment = findEnrollment(id);

		return EnrollmentBuilder.buildEnrollmentDetailsDTOFromEnrollment(enrollment);

	}

	@Override
	public List<EnrollmentDetailsDTO> getAllEnrollments(Long studentId) {

		List<Enrollment> enrollments = (studentId == null)
				? enrollmentRepository.findByStatusNot(EnrollmentStatus.CANCELLED)
				: enrollmentRepository.findByStudentIdAndStatusNot(studentId, EnrollmentStatus.CANCELLED);

		return enrollments.stream()
				.map(EnrollmentBuilder::buildEnrollmentDetailsDTOFromEnrollment)
				.toList();

	}

	@Override
	@Transactional
	public void cancelEnrollment(Long id) {

		Enrollment enrollment = findEnrollment(id);

		if (enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
			throw new InvalidEnrollmentStateException("Paid enrollment cannot be cancelled");
		}

		enrollment.setStatus(EnrollmentStatus.CANCELLED);

		enrollmentRepository.save(enrollment);

	}

	private Enrollment findEnrollment(Long id) {

		return enrollmentRepository.findByIdAndStatusNot(id, EnrollmentStatus.CANCELLED)
				.orElseThrow(() -> new EnrollmentNotFoundException(id));

	}

}
