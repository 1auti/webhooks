package ar.com.webhook.services;

import java.util.List;

import ar.com.algtech.dto.UserLoggedDTO;
import ar.com.webhook.dto.DispositivoDTO;
import ar.com.webhook.dto.SenderRequest;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
public interface WebhookService {

	List<DispositivoDTO> obtenerDatos(UserLoggedDTO userLogged, String contexto, String url) throws Exception;

	String senderRequest(SenderRequest senderRequest) throws Exception;

}
