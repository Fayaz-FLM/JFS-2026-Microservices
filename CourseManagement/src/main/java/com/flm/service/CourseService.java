package com.flm.service;

import java.util.List;

import com.flm.dto.CourseDetailsDTO;
import com.flm.dto.CourseRequestDTO;

public interface CourseService {

	public CourseDetailsDTO addCourse(CourseRequestDTO courseRequestDTO);

	public CourseDetailsDTO getCourseById(Long id);

	public List<CourseDetailsDTO> getAllCourses();

	public CourseDetailsDTO updateCourse(Long id, CourseRequestDTO courseRequestDTO);

	public void deleteCourse(Long id);

}
