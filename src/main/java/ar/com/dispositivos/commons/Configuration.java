/**
 * 
 */
package ar.com.dispositivos.commons;

import ar.com.dispositivos.dto.ServiceConfig;

/**
 * 
 */
public class Configuration {
	private static Configuration ourInstance;
	private ServiceConfig config;
	
	private Configuration() {
	}
	
	public static Configuration getInstance() {
		if (ourInstance==null) {
			ourInstance=new Configuration();
		}				
		return ourInstance;
	}

	public ServiceConfig getConfig() {
		return config;
	}

	public void setConfig(ServiceConfig config) {
		this.config = config;
	}
	
	
	
}
