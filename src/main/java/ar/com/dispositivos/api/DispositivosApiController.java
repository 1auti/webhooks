package ar.com.dispositivos.api;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.web.bind.annotation.RestController;

import ar.com.dispositivos.dto.DispositivoDTO;
import ar.com.dispositivos.dto.SenderRequest;
import ar.com.dispositivos.services.DispositivosService;
import io.swagger.annotations.ApiOperation;

@RestController
//@RequestMapping(AbstractBaseController.DOMAIN_API_BASE_URL)
@CrossOrigin(origins = "*")
public class DispositivosApiController extends AbstractBaseController {

	private final Log log = LogFactory.getLog(getClass());

	@Autowired
	private DispositivosService dispositivoService;

	@ApiOperation(value = "Method to list active payments", notes = "Method to list active payments")
	@RequestMapping(value = "/vlr/hasRelay/{serie}", method = RequestMethod.GET)
	public ResponseEntity<Boolean> pruebaLectura(@PathVariable("serie") String serieEquipo, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		Boolean result = dispositivoService.getDispositivosWithRelay(null, null, serieEquipo);
		return new ResponseEntity<Boolean>(result.booleanValue(), HttpStatus.OK);
	}

	@ApiOperation(value = "Method to process sender request", notes = "Method to process sender request")
	@RequestMapping(value = "/vlr/senderRequest", method = RequestMethod.POST)
	public ResponseEntity<String> senderRequest(HttpServletRequest request, HttpServletResponse response,
			@RequestBody SenderRequest requestBody) throws Exception {
		return new ResponseEntity<String>(this.dispositivoService.senderRequest(requestBody), HttpStatus.OK);
	}

	@ApiOperation(value = "Method to list active payments", notes = "Method to list active payments")
	@RequestMapping(value = "/vlr", method = RequestMethod.GET)
	protected ResponseEntity<List<DispositivoDTO>> obtenerEquipos(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		List<DispositivoDTO> pc = dispositivoService.getDispositivos(null, null, false);
		return new ResponseEntity<List<DispositivoDTO>>(pc, HttpStatus.OK);
	}

	@ApiOperation(value = "Method to list active payments", notes = "Method to list active payments")
	@RequestMapping(value = "/vlr/{contexto}", method = RequestMethod.GET)
	protected ResponseEntity<List<DispositivoDTO>> obtenerEquipos(@PathVariable("contexto") String contexto,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<DispositivoDTO> pc = dispositivoService.getDispositivos(null, contexto, false);
		return new ResponseEntity<List<DispositivoDTO>>(pc, HttpStatus.OK);
	}

	@ApiOperation(value = "Method to list active payments", notes = "Method to list active payments")
	@RequestMapping(value = "/radar", method = RequestMethod.GET)
	protected ResponseEntity<List<DispositivoDTO>> obtenerRadar(HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		List<DispositivoDTO> pc = dispositivoService.getDispositivos(null, null, true);
		return new ResponseEntity<List<DispositivoDTO>>(pc, HttpStatus.OK);
	}

	@ApiOperation(value = "Method to list active payments", notes = "Method to list active payments")
	@RequestMapping(value = "/radar/{contexto}", method = RequestMethod.GET)
	protected ResponseEntity<List<DispositivoDTO>> obtenerRadar(@PathVariable("contexto") String contexto,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		List<DispositivoDTO> pc = dispositivoService.getDispositivos(null, contexto, true);
		return new ResponseEntity<List<DispositivoDTO>>(pc, HttpStatus.OK);
	}

	public DispositivosService getDispositivoService() {
		return dispositivoService;
	}

	public void setDispositivoService(DispositivosService dispositivoService) {
		this.dispositivoService = dispositivoService;
	}

	public Log getLog() {
		return log;
	}

}
