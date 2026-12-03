package com.flm.exception;

public class BatchNotFoundException extends RuntimeException {

	public BatchNotFoundException(Long id) {
		super("Batch not found with id: " + id);
	}

}
