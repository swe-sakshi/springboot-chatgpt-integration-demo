package com.learning.springboot.chatgpt.integration.demo.exceptions;

public class ResourceNotFoundException extends Exception {

	public ResourceNotFoundException(String cause) {
		super(cause);
	}
}
