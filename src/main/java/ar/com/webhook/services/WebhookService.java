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

	List<DispositivoDTO> getDispositivos(UserLoggedDTO userLogged, String contexto, boolean isRadar);

	boolean getDispositivosWithRelay(UserLoggedDTO userLogged, String contexto, String serieEquipo);
	
	String senderRequest(SenderRequest senderRequest) throws Exception;

}
