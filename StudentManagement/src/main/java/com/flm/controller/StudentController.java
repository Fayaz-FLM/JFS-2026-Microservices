package com.flm.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flm.dto.StudentDetailsDTO;
import com.flm.dto.StudentRequestDTO;
import com.flm.service.StudentService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
	
	private final StudentService studentService;
	
	@PostMapping
	public ResponseEntity<StudentDetailsDTO> addStudent(@RequestBody StudentRequestDTO stuRequestDTO) {
		
		StudentDetailsDTO studentDetailsDTO = studentService.addStudent(stuRequestDTO);
		return new ResponseEntity<StudentDetailsDTO>(studentDetailsDTO, HttpStatus.CREATED);
	
	}

}
