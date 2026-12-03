package com.flm.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flm.entity.Student;
import com.flm.enums.StudentStatus;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

	Optional<Student> findByIdAndStatus(Long id, StudentStatus status);

	List<Student> findByStatus(StudentStatus status);

	boolean existsByEmail(String email);

	boolean existsByEmailAndIdNot(String email, Long id);

}
