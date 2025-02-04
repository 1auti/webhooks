package ar.com.webhook.services.impl;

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
import ar.com.webhook.commons.Configuration;
import ar.com.webhook.commons.exceptions.NotFoundException;
import ar.com.webhook.dto.DispositivoDTO;
import ar.com.webhook.dto.SenderRequest;
import ar.com.webhook.dto.ServiceData;
import ar.com.webhook.services.WebhookService;


/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
@Service
public class WebhookServiceImpl implements WebhookService {
	private static final Logger logger = LoggerFactory.getLogger(WebhookServiceImpl.class);
	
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
