package ar.com.dispositivos.services.impl;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import ar.com.algtech.commons.api.helper.ApiHelper;
import ar.com.algtech.dto.UserLoggedDTO;
import ar.com.algtech.exceptions.BackendException;
import ar.com.dispositivos.commons.Configuration;
import ar.com.dispositivos.commons.exceptions.NotFoundException;
import ar.com.dispositivos.dto.DispositivoDTO;
import ar.com.dispositivos.dto.SenderRequest;
import ar.com.dispositivos.dto.ServiceData;
import ar.com.dispositivos.services.DispositivosService;


/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
@Service
public class DispositivosServiceImpl implements DispositivosService {
	private static final Logger logger = LoggerFactory.getLogger(DispositivosServiceImpl.class);
	
	@Autowired
	private ApplicationContext applicationContext;
	
	@Autowired
	private ApiHelper apiHelper;
	
	private Gson gson = new Gson();
	
	private Configuration serviceConfig =  Configuration.getInstance();
	
	@PostConstruct
	public void init(){
		logger.info("DominioService: init method.");
	}		
	
	@Override
	public List<DispositivoDTO> obtenerDatos(UserLoggedDTO userLogged, String contexto, String url) throws Exception {
		ResponseEntity<String> response=null;
		try {
			response = apiHelper.GET(url, null, null, null, new ParameterizedTypeReference<String>(){});
		} catch (Exception e) {
			logger.error("Error: {}",e);
		}

		if (response!=null) {
			if (!response.getStatusCode().is2xxSuccessful()) {
				System.out.println(response.getBody());
				throw new Exception(response.getStatusCode().getReasonPhrase());
			}
			
			String body = response.getBody();
			if (body!=null) {
				Type listOfDispositivos = new TypeToken<ArrayList<DispositivoDTO>>() {}.getType();
								
				List<DispositivoDTO> result = gson.fromJson(body, listOfDispositivos);
				
				result.stream().forEach(x -> x.setContexto(contexto));
				
				return result;
			}
		}
		
		
		return null;
	}
	
	private boolean hasRelay(UserLoggedDTO userLogged, String contexto, String url) throws Exception {
		ResponseEntity<String> response=null;
		try {
			response = apiHelper.GET(url, null, null, null, new ParameterizedTypeReference<String>(){});
		} catch (BackendException e) {
			//logger.error("Error: {}",e);
			
			if (e.getMessage().contains("404 Not Found")) throw new NotFoundException();
		}

		if (response!=null) {
			
			if (response.getStatusCode().is4xxClientError() && response.getStatusCodeValue()==404) {
				throw new NotFoundException();
			}
			
			if (!response.getStatusCode().is2xxSuccessful()) {
				System.out.println(response.getBody());
				throw new Exception(response.getStatusCode().getReasonPhrase());
			}
			
			String body = response.getBody();
			if (body!=null) {				
				return Boolean.parseBoolean(body.trim());
			}
		}
		
		
		return false;
	}
	
	
	@Override
	public boolean getDispositivosWithRelay(UserLoggedDTO userLogged, String contexto, String serieEquipo) {
		if (serviceConfig!=null && !serviceConfig.getConfig().getServices().isEmpty()) {
			List<ServiceData> filtrado = serviceConfig.getConfig().getServices();
			
			if (contexto!=null) {
				filtrado = filtrado.stream().filter(x -> x.getContext().equalsIgnoreCase(contexto)).collect(Collectors.toList());
			}
			
			if (filtrado!=null && !CollectionUtils.isEmpty(filtrado)) {
				for (ServiceData data: filtrado) {
					String url = String.format("%s%s%s", data.getBaseUrl(),"/public/vlr/hasRelay/",serieEquipo);
					
					try {
						System.out.println("Calling to ##-> "+url);
						Boolean result = hasRelay(userLogged,data.getContext(), url);
						
						return result;
					} catch (Exception e) {
						e.printStackTrace();
					}
					
				}
			}
		}
		
		return false;
	}
	

	@Override
	public List<DispositivoDTO> getDispositivos(UserLoggedDTO userLogged, String contexto, boolean isRadar) {
		if (serviceConfig!=null && !serviceConfig.getConfig().getServices().isEmpty()) {
			List<DispositivoDTO> result = new ArrayList<DispositivoDTO>();
			
			List<ServiceData> filtrado = serviceConfig.getConfig().getServices();
			
			if (contexto!=null) {
				filtrado = filtrado.stream().filter(x -> x.getContext().equalsIgnoreCase(contexto)).collect(Collectors.toList());
			}
			
			
			if (filtrado!=null && !CollectionUtils.isEmpty(filtrado)) {
				for (ServiceData data: filtrado) {
					String url = String.format("%s%s", data.getBaseUrl(),"/public/vlr");
					
					try {
						System.out.println("Calling to ##-> "+url);
						List<DispositivoDTO> dto = obtenerDatos(userLogged,data.getContext(), url);
						
						if (!CollectionUtils.isEmpty(dto)) {
							if (isRadar) {
								dto = dto.stream().filter(x -> ( x.getTipoDeDispositivoId()==1 || x.getTipoDeDispositivoId()==2 )).collect(Collectors.toList());
							}
							
							result.addAll(dto);
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
					
				}
			}
			
			return result;
		}
		
		return null;
	}

	@Override
	public String senderRequest(SenderRequest senderRequest) throws Exception {
		//Valido que haya request
		if(senderRequest != null) {
			Map<String, Object> variables = (senderRequest.getMail() != null && senderRequest.getMail().getUserVariables() != null) ? senderRequest.getMail().getUserVariables() : null;
	        if (variables != null) {
	        	if(this.serviceConfig.getConfig() != null && this.serviceConfig.getConfig().getServices() != null && this.serviceConfig.getConfig().getServices().size() > 0){
	        		Optional<ServiceData> service = this.serviceConfig.getConfig().getServices().stream().filter(s -> s.getContext().equals(variables.get("contexto").toString())).findFirst();
	        		if(service.isPresent()) {
	        			String nroInfraccion = variables.get("nroInfra").toString();
	  		            Integer idInfraccion =  (Integer) variables.get("idInfra");
	  		            String url = service.get().getBaseUrl();
	  		            //Armar petición a sistema del contexto obtenido
	  		            return  url;
	        		}else {
	        			return "No se obtuvo el contexto solicitado";
	        		}
	        	}else {
	        		return "No hay contextos configurados";
	        	}  
	        }else {
	        	return "No se obtuvieron variables de usuario en la solicitud";
	        }
		}else {
			return "La petición llegó vacía";
		}
	}
}
