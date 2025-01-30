package ar.com.dispositivos.dto;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Component
@AllArgsConstructor
@NoArgsConstructor
public class ServiceConfig {
	private List<ServiceData> services;

	public List<ServiceData> getServices() {
		return services;
	}

	public void setServices(List<ServiceData> services) {
		this.services = services;
	}
	
	
}
