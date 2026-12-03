package com.flm.service;

import com.flm.dto.StudentDetailsDTO;
import com.flm.dto.StudentRequestDTO;

public interface StudentService {
	
	public StudentDetailsDTO addStudent(StudentRequestDTO studentRequestDTO);

}
