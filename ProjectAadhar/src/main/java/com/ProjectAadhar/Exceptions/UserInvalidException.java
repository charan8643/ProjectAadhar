package com.ProjectAadhar.Exceptions;

public class UserInvalidException extends RuntimeException{
	
	public UserInvalidException (String msg) {
		super(msg);
	}

	public static class DuplicateException extends RuntimeException {
		
		public DuplicateException(String msg) {
		super (msg);
	}

}
}
