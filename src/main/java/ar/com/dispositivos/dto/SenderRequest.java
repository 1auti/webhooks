package ar.com.dispositivos.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SenderRequest {

	private Date ts;
	private String event;
	private SenderRequestMail mail;
	@JsonProperty("metadata")
	private SenderRequestMetadata metaData;
	private SenderRequestSignature signature;

	public SenderRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Date getTs() {
		return ts;
	}

	public void setTs(Date ts) {
		this.ts = ts;
	}

	public String getEvent() {
		return event;
	}

	public void setEvent(String event) {
		this.event = event;
	}

	public SenderRequestMail getMail() {
		return mail;
	}

	public void setMail(SenderRequestMail mail) {
		this.mail = mail;
	}

	public SenderRequestMetadata getMetaData() {
		return metaData;
	}

	public void setMetaData(SenderRequestMetadata metaData) {
		this.metaData = metaData;
	}

	public SenderRequestSignature getSignature() {
		return signature;
	}

	public void setSignature(SenderRequestSignature signature) {
		this.signature = signature;
	}

}
