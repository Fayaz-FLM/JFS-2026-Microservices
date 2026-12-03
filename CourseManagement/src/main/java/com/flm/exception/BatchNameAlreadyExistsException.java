package com.flm.exception;

public class BatchNameAlreadyExistsException extends RuntimeException {

	public BatchNameAlreadyExistsException(String batchName) {
		super("Batch already exists with name: " + batchName);
	}

}
