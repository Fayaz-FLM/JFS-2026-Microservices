package com.flm.builder;

import com.flm.dto.StudentDetailsDTO;
import com.flm.dto.StudentRequestDTO;
import com.flm.entity.Student;

public class StudentBuilder {
	
	public static Student buildStudentFromStudentRequestDTO(StudentRequestDTO studentRequestDTO) {
		
		return Student.builder()
			.firstName(studentRequestDTO.firstName())
			.lastName(studentRequestDTO.lastName())
			.phone(studentRequestDTO.phone())
			.email(studentRequestDTO.email())
			.build();
		
	}
	
	public static StudentDetailsDTO buildStudentDetailsDTOFronStudent(Student student) {
		
		return StudentDetailsDTO.builder()
			.id(student.getId())
			.studentCode(student.getStudentCode())
			.firstName(student.getFirstName())
			.lastName(student.getLastName()) 
			.phone(student.getPhone())
			.email(student.getEmail())
			.status(student.getStatus())
			.build();

	}

	public static void updateStudentFromStudentRequestDTO(Student student, StudentRequestDTO studentRequestDTO) {

		student.setFirstName(studentRequestDTO.firstName());
		student.setLastName(studentRequestDTO.lastName());
		student.setEmail(studentRequestDTO.email());
		student.setPhone(studentRequestDTO.phone());

	}

}
