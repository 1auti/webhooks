package ar.com.dispositivos.services;

import java.util.List;

import ar.com.algtech.dto.UserLoggedDTO;
import ar.com.dispositivos.dto.DispositivoDTO;
import ar.com.dispositivos.dto.SenderRequest;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
public interface DispositivosService {

	List<DispositivoDTO> obtenerDatos(UserLoggedDTO userLogged, String contexto, String url) throws Exception;

	List<DispositivoDTO> getDispositivos(UserLoggedDTO userLogged, String contexto, boolean isRadar);

	boolean getDispositivosWithRelay(UserLoggedDTO userLogged, String contexto, String serieEquipo);
	
	String senderRequest(SenderRequest senderRequest) throws Exception;

}
