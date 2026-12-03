package com.flm.service.impl;

import org.springframework.stereotype.Service;

import com.flm.builder.StudentBuilder;
import com.flm.dao.StudentRepository;
import com.flm.dto.StudentDetailsDTO;
import com.flm.dto.StudentRequestDTO;
import com.flm.entity.Student;
import com.flm.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{
	
	private final StudentRepository studentRepository;

	@Override
	public StudentDetailsDTO addStudent(StudentRequestDTO studentRequestDTO) {
		
		Student student = StudentBuilder.buildStudentFromStudentRequestDTO(studentRequestDTO);
		
		Student savedStudent = studentRepository.save(student);
		
		return StudentBuilder.buildStudentDetailsDTOFronStudent(savedStudent);
	
	}
	
	
}
