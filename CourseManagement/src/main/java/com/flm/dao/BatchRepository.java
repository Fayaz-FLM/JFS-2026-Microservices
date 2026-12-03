package com.flm.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flm.entity.Batch;
import com.flm.enums.BatchStatus;

@Repository
public interface BatchRepository extends JpaRepository<Batch, Long> {

	Optional<Batch> findByIdAndStatusNot(Long id, BatchStatus status);

	List<Batch> findByStatusNot(BatchStatus status);

	List<Batch> findByCourseIdAndStatusNot(Long courseId, BatchStatus status);

	boolean existsByBatchName(String batchName);

	boolean existsByBatchNameAndIdNot(String batchName, Long id);

}
