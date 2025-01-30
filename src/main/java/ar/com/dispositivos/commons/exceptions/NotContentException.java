package ar.com.dispositivos.commons.exceptions;

public class NotContentException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NotContentException(String message) {
        super(message);
    }

    public NotContentException(String message, Throwable cause) {
        super(message, cause);
    }
}
