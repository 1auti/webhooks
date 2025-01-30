package ar.com.dispositivos.commons.exceptions;

public class JwtDecodeTokenException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public JwtDecodeTokenException(String message) {
        super(message);
    }

    public JwtDecodeTokenException(String message, Throwable cause) {
        super(message, cause);
    }
}
