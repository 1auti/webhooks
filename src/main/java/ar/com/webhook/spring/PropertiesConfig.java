package ar.com.webhook.spring;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.gson.Gson;

import ar.com.algtech.commons.api.helper.ApiHelper;
import ar.com.webhook.commons.exceptions.BusinessException;
import ar.com.webhook.dto.ServiceConfig;
import ar.com.webhook.dto.ServiceData;
import lombok.extern.log4j.Log4j2;

/**
 * 
 * @author Ing. Diego G. Farias
 *
 */
@Configuration
@Log4j2
public class PropertiesConfig {

    private final static String DIALECT = "";
    private final static String HBM2DDL_AUTO = "";
    
    private Gson gson = new Gson();

    @Value("#{systemProperties['PROPERTY_DIR'] ?: '/opt/APP/WEBHOOKES'}")
    private String PROPERTIES_DIRECTORY;
    
    @Bean
    public ApiHelper getApiHelper() {
    	return new ApiHelper();
    }
    

    @Bean
    public ar.com.webhook.commons.Configuration loadConfiguration() throws BusinessException {
        ar.com.webhook.commons.Configuration configuration = ar.com.webhook.commons.Configuration.getInstance();

        String pathProperties = String.format("%s/contextos.json", PROPERTIES_DIRECTORY);
        URI uri = null;
        try {
            uri = new URI("file://" + pathProperties);
        } catch (URISyntaxException e) {
            throw new BusinessException(e.getMessage());
        }
        

        try {
            //String content = FileUtils.readFileToString(new File(uri), "UTF-8");
        	File file = new File(pathProperties);
        	String content = FileUtils.readFileToString(file, "UTF-8");
            
            if (StringUtils.isNotEmpty(content)) {
            	ServiceConfig config = gson.fromJson(content, ServiceConfig.class);
            
            	if (config!=null && !config.getServices().isEmpty()) {
            		for (ServiceData sd : config.getServices()) {
            			System.out.println(String.format("CONTEXT: %s ",sd.getContext()));
            			System.out.println(String.format("Base URL: %s \n\n",sd.getBaseUrl()));
            		}
            	}
            	
            	configuration.setConfig(config);
            }
            
        } catch (IOException e) {
            throw new BusinessException(e.getMessage());
        }

        return configuration;
    }
}
