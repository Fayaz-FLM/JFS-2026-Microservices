package com.flm.service;

import java.util.List;

import com.flm.dto.EnrollmentDetailsDTO;
import com.flm.dto.EnrollmentRequestDTO;

public interface EnrollmentService {

	public EnrollmentDetailsDTO addEnrollment(EnrollmentRequestDTO enrollmentRequestDTO);

	public EnrollmentDetailsDTO getEnrollmentById(Long id);

	public List<EnrollmentDetailsDTO> getAllEnrollments(Long studentId);

	public void cancelEnrollment(Long id);

}
