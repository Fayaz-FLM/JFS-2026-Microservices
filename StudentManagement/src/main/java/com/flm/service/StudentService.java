package com.flm.service;

import java.util.List;

import com.flm.dto.StudentDetailsDTO;
import com.flm.dto.StudentRequestDTO;

public interface StudentService {

	public StudentDetailsDTO addStudent(StudentRequestDTO studentRequestDTO);

	public StudentDetailsDTO getStudentById(Long id);

	public List<StudentDetailsDTO> getAllStudents();

	public StudentDetailsDTO updateStudent(Long id, StudentRequestDTO studentRequestDTO);

	public void deleteStudent(Long id);

}
