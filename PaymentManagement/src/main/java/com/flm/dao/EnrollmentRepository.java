package com.flm.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flm.entity.Enrollment;
import com.flm.enums.EnrollmentStatus;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

	Optional<Enrollment> findByIdAndStatusNot(Long id, EnrollmentStatus status);

	List<Enrollment> findByStatusNot(EnrollmentStatus status);

	List<Enrollment> findByStudentIdAndStatusNot(Long studentId, EnrollmentStatus status);

	boolean existsByStudentIdAndBatchIdAndStatusNot(Long studentId, Long batchId, EnrollmentStatus status);

}
