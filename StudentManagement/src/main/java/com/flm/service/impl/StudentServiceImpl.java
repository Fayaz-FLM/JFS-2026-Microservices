package com.flm.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flm.builder.StudentBuilder;
import com.flm.dao.StudentRepository;
import com.flm.dto.StudentDetailsDTO;
import com.flm.dto.StudentRequestDTO;
import com.flm.entity.Student;
import com.flm.enums.StudentStatus;
import com.flm.exception.EmailAlreadyExistsException;
import com.flm.exception.StudentNotFoundException;
import com.flm.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{

	private final StudentRepository studentRepository;

	@Override
	public StudentDetailsDTO addStudent(StudentRequestDTO studentRequestDTO) {

		if (studentRepository.existsByEmail(studentRequestDTO.email())) {
			throw new EmailAlreadyExistsException(studentRequestDTO.email());
		}

		Student student = StudentBuilder.buildStudentFromStudentRequestDTO(studentRequestDTO);

		Student savedStudent = studentRepository.save(student);

		return StudentBuilder.buildStudentDetailsDTOFronStudent(savedStudent);

	}

	@Override
	public StudentDetailsDTO getStudentById(Long id) {

		Student student = findActiveStudent(id);

		return StudentBuilder.buildStudentDetailsDTOFronStudent(student);

	}

	@Override
	public List<StudentDetailsDTO> getAllStudents() {

		return studentRepository.findByStatus(StudentStatus.ACTIVE)
				.stream()
				.map(StudentBuilder::buildStudentDetailsDTOFronStudent)
				.toList();

	}

	@Override
	@Transactional
	public StudentDetailsDTO updateStudent(Long id, StudentRequestDTO studentRequestDTO) {

		Student student = findActiveStudent(id);

		if (studentRepository.existsByEmailAndIdNot(studentRequestDTO.email(), id)) {
			throw new EmailAlreadyExistsException(studentRequestDTO.email());
		}

		StudentBuilder.updateStudentFromStudentRequestDTO(student, studentRequestDTO);

		Student updatedStudent = studentRepository.save(student);

		return StudentBuilder.buildStudentDetailsDTOFronStudent(updatedStudent);

	}

	@Override
	@Transactional
	public void deleteStudent(Long id) {

		Student student = findActiveStudent(id);

		student.setStatus(StudentStatus.INACTIVE);

		studentRepository.save(student);

	}

	private Student findActiveStudent(Long id) {

		return studentRepository.findByIdAndStatus(id, StudentStatus.ACTIVE)
				.orElseThrow(() -> new StudentNotFoundException(id));

	}

}
