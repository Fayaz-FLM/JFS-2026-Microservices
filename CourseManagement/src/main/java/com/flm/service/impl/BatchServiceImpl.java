package com.flm.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flm.builder.BatchBuilder;
import com.flm.dao.BatchRepository;
import com.flm.dao.CourseRepository;
import com.flm.dto.BatchDetailsDTO;
import com.flm.dto.BatchRequestDTO;
import com.flm.entity.Batch;
import com.flm.entity.Course;
import com.flm.enums.BatchStatus;
import com.flm.enums.CourseStatus;
import com.flm.exception.BatchNameAlreadyExistsException;
import com.flm.exception.BatchNotFoundException;
import com.flm.exception.CourseNotFoundException;
import com.flm.exception.InvalidBatchRequestException;
import com.flm.service.BatchService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BatchServiceImpl implements BatchService {

	private final BatchRepository batchRepository;

	private final CourseRepository courseRepository;

	@Override
	@Transactional
	public BatchDetailsDTO addBatch(BatchRequestDTO batchRequestDTO) {

		if (batchRepository.existsByBatchName(batchRequestDTO.batchName())) {
			throw new BatchNameAlreadyExistsException(batchRequestDTO.batchName());
		}

		validateBatchDates(batchRequestDTO);

		Course course = findActiveCourse(batchRequestDTO.courseId());

		Batch batch = BatchBuilder.buildBatchFromBatchRequestDTO(batchRequestDTO, course);

		Batch savedBatch = batchRepository.save(batch);

		return BatchBuilder.buildBatchDetailsDTOFromBatch(savedBatch);

	}

	@Override
	@Transactional(readOnly = true)
	public BatchDetailsDTO getBatchById(Long id) {

		Batch batch = findBatch(id);
		
		return BatchBuilder.buildBatchDetailsDTOFromBatch(batch);

	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchDetailsDTO> getAllBatches(Long courseId) {

		List<Batch> batches = (courseId == null)
				? batchRepository.findByStatusNot(BatchStatus.CANCELLED)
				: batchRepository.findByCourseIdAndStatusNot(courseId, BatchStatus.CANCELLED);

		return batches.stream()
				.map(BatchBuilder::buildBatchDetailsDTOFromBatch)
				.toList();

	}

	@Override
	@Transactional
	public BatchDetailsDTO updateBatch(Long id, BatchRequestDTO batchRequestDTO) {

		Batch batch = findBatch(id);

		if (batchRepository.existsByBatchNameAndIdNot(batchRequestDTO.batchName(), id)) {
			throw new BatchNameAlreadyExistsException(batchRequestDTO.batchName());
		}

		validateBatchDates(batchRequestDTO);

		Course course = findActiveCourse(batchRequestDTO.courseId());

		BatchBuilder.updateBatchFromBatchRequestDTO(batch, batchRequestDTO, course);

		Batch updatedBatch = batchRepository.save(batch);

		return BatchBuilder.buildBatchDetailsDTOFromBatch(updatedBatch);

	}

	@Override
	@Transactional
	public BatchDetailsDTO updateBatchStatus(Long id, BatchStatus status) {

		if (status == BatchStatus.CANCELLED) {
			throw new InvalidBatchRequestException("Use delete API to cancel a batch");
		}

		Batch batch = findBatch(id);

		batch.setStatus(status);

		Batch updatedBatch = batchRepository.save(batch);

		return BatchBuilder.buildBatchDetailsDTOFromBatch(updatedBatch);

	}

	@Override
	@Transactional
	public void deleteBatch(Long id) {

		Batch batch = findBatch(id);

		batch.setStatus(BatchStatus.CANCELLED);

		batchRepository.save(batch);

	}

	private Batch findBatch(Long id) {

		return batchRepository.findByIdAndStatusNot(id, BatchStatus.CANCELLED)
				.orElseThrow(() -> new BatchNotFoundException(id));

	}

	private Course findActiveCourse(Long courseId) {

		return courseRepository.findByIdAndStatus(courseId, CourseStatus.ACTIVE)
				.orElseThrow(() -> new CourseNotFoundException(courseId));

	}

	private void validateBatchDates(BatchRequestDTO batchRequestDTO) {

		if (batchRequestDTO.endDate() != null && batchRequestDTO.endDate().isBefore(batchRequestDTO.startDate())) {
			throw new InvalidBatchRequestException("End date cannot be before start date");
		}

	}

}
