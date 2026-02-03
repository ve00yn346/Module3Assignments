package com.app.exception;

public class BookNotFoundException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 6252231217868995314L;

	public BookNotFoundException(String message) {
        super(message);
    }
}
