package com.flm.builder;

import com.flm.dto.BatchDetailsDTO;
import com.flm.dto.BatchRequestDTO;
import com.flm.entity.Batch;
import com.flm.entity.Course;

public class BatchBuilder {

	public static Batch buildBatchFromBatchRequestDTO(BatchRequestDTO batchRequestDTO, Course course) {

		return Batch.builder()
			.batchName(batchRequestDTO.batchName())
			.startDate(batchRequestDTO.startDate())
			.endDate(batchRequestDTO.endDate())
			.course(course)
			.build();

	}

	public static BatchDetailsDTO buildBatchDetailsDTOFromBatch(Batch batch) {

		return BatchDetailsDTO.builder()
			.id(batch.getId())
			.batchName(batch.getBatchName())
			.startDate(batch.getStartDate())
			.endDate(batch.getEndDate())
			.status(batch.getStatus())
			.courseId(batch.getCourse().getId())
			.courseTitle(batch.getCourse().getTitle())
			.build();

	}

	public static void updateBatchFromBatchRequestDTO(Batch batch, BatchRequestDTO batchRequestDTO, Course course) {

		batch.setBatchName(batchRequestDTO.batchName());
		batch.setStartDate(batchRequestDTO.startDate());
		batch.setEndDate(batchRequestDTO.endDate());
		batch.setCourse(course);

	}

}
