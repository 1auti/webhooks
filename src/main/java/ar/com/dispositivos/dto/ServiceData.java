/**
 * 
 */
package ar.com.dispositivos.dto;

import com.google.gson.annotations.SerializedName;

/**
 * 
*/

public class ServiceData {
	private String context;
	private String description;
	@SerializedName("baseURL")
	private String baseUrl;

	public String getContext() {
		return context;
	}

	public void setContext(String context) {
		this.context = context;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getBaseUrl() {
		return baseUrl;
	}

	public void setBaseUrl(String baseUrl) {
		this.baseUrl = baseUrl;
	}

}
