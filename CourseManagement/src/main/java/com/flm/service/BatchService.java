package com.flm.service;

import java.util.List;

import com.flm.dto.BatchDetailsDTO;
import com.flm.dto.BatchRequestDTO;
import com.flm.enums.BatchStatus;

public interface BatchService {

	public BatchDetailsDTO addBatch(BatchRequestDTO batchRequestDTO);

	public BatchDetailsDTO getBatchById(Long id);

	public List<BatchDetailsDTO> getAllBatches(Long courseId);

	public BatchDetailsDTO updateBatch(Long id, BatchRequestDTO batchRequestDTO);

	public BatchDetailsDTO updateBatchStatus(Long id, BatchStatus status);

	public void deleteBatch(Long id);

}
