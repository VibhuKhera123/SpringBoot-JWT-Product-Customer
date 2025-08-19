package com.hcl.exception;

public class PhoneNumberAlreadyInUseException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public PhoneNumberAlreadyInUseException(String message){
        super(message);
    }
}
