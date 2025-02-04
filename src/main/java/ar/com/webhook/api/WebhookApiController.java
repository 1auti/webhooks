package ar.com.webhook.api;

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

import ar.com.webhook.dto.DispositivoDTO;
import ar.com.webhook.dto.SenderRequest;
import ar.com.webhook.services.WebhookService;
import io.swagger.annotations.ApiOperation;

@RestController
//@RequestMapping(AbstractBaseController.DOMAIN_API_BASE_URL)
@CrossOrigin(origins = "*")
public class WebhookApiController extends AbstractBaseController {
	@Autowired
	private WebhookService dispositivoService;

	@ApiOperation(value = "Method to process sender request", notes = "Method to process sender request")
	@RequestMapping(value = "/senderRequest", method = RequestMethod.POST)
	public ResponseEntity<String> senderRequest(HttpServletRequest request, HttpServletResponse response,
			@RequestBody SenderRequest requestBody) throws Exception {
		return new ResponseEntity<String>(this.dispositivoService.senderRequest(requestBody), HttpStatus.OK);
	}

}
