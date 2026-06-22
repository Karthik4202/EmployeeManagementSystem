package com.pgsnsofttech.ems.exception;

public class DuplicateEmailException extends RuntimeException{
	
	public DuplicateEmailException(String message) {
		super(message);
	}
}
