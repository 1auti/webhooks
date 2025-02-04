package ar.com.webhook.commons.exceptions;

public class JwtExpiredTokenException extends RuntimeException {

    private static final long serialVersionUID = 1L;

	public JwtExpiredTokenException(String message) {
        super(message);
    }

    public JwtExpiredTokenException(String message, Throwable cause) {
        super(message, cause);
    }
}
