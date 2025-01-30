package ar.com.dispositivos.dto;

public class SenderRequestSignature {

	private String token;
	private String signature;

	public SenderRequestSignature() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getSignature() {
		return signature;
	}

	public void setSignature(String signature) {
		this.signature = signature;
	}

}
