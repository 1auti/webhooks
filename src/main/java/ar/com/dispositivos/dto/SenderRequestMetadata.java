package ar.com.dispositivos.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SenderRequestMetadata {

	private String ip;
	@JsonProperty("device_class")
	private String deviceClass;
	@JsonProperty("ua_class")
	private String uaClass;
	@JsonProperty("ua_family")
	private String uaFamily;
	private String url;

	public SenderRequestMetadata() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getDeviceClass() {
		return deviceClass;
	}

	public void setDeviceClass(String deviceClass) {
		this.deviceClass = deviceClass;
	}

	public String getUaClass() {
		return uaClass;
	}

	public void setUaClass(String uaClass) {
		this.uaClass = uaClass;
	}

	public String getUaFamily() {
		return uaFamily;
	}

	public void setUaFamily(String uaFamily) {
		this.uaFamily = uaFamily;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

}
