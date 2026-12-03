package com.flm.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flm.builder.CourseBuilder;
import com.flm.dao.CourseRepository;
import com.flm.dto.CourseDetailsDTO;
import com.flm.dto.CourseRequestDTO;
import com.flm.entity.Course;
import com.flm.enums.CourseStatus;
import com.flm.exception.CourseNotFoundException;
import com.flm.service.CourseService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

	private final CourseRepository courseRepository;

	@Override
	public CourseDetailsDTO addCourse(CourseRequestDTO courseRequestDTO) {

		Course course = CourseBuilder.buildCourseFromCourseRequestDTO(courseRequestDTO);

		Course savedCourse = courseRepository.save(course);

		return CourseBuilder.buildCourseDetailsDTOFromCourse(savedCourse);

	}

	@Override
	public CourseDetailsDTO getCourseById(Long id) {

		Course course = findActiveCourse(id);

		return CourseBuilder.buildCourseDetailsDTOFromCourse(course);

	}

	@Override
	public List<CourseDetailsDTO> getAllCourses() {

		return courseRepository.findByStatus(CourseStatus.ACTIVE)
				.stream()
				.map(CourseBuilder::buildCourseDetailsDTOFromCourse)
				.toList();

	}

	@Override
	@Transactional
	public CourseDetailsDTO updateCourse(Long id, CourseRequestDTO courseRequestDTO) {

		Course course = findActiveCourse(id);

		CourseBuilder.updateCourseFromCourseRequestDTO(course, courseRequestDTO);

		Course updatedCourse = courseRepository.save(course);

		return CourseBuilder.buildCourseDetailsDTOFromCourse(updatedCourse);

	}

	@Override
	@Transactional
	public void deleteCourse(Long id) {

		Course course = findActiveCourse(id);

		course.setStatus(CourseStatus.INACTIVE);

		courseRepository.save(course);

	}

	private Course findActiveCourse(Long id) {

		return courseRepository.findByIdAndStatus(id, CourseStatus.ACTIVE)
				.orElseThrow(() -> new CourseNotFoundException(id));

	}

}
