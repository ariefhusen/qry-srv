package com.adidata.mb.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GeneralHelper {
	private static final Logger logger = LoggerFactory.getLogger(GeneralHelper.class);
	
	
	
	
	
	public static void logEvaluateRequest(Object params) {
		ObjectMapper obj=new ObjectMapper();
    	try {
			
			String sb = obj.writerWithDefaultPrettyPrinter().writeValueAsString(params);
			logger.debug("Request [{}]",sb);
		} catch (JsonProcessingException e) {
			logger.error("ERROR JsonProcessingException"+e);
		}
	}
    public static void logEvaluateResponse(Object response) {
    	ObjectMapper obj=new ObjectMapper();
    	try {
			
			String sb = obj.writerWithDefaultPrettyPrinter().writeValueAsString(response);
			logger.debug("Response [{}]",sb);
		} catch (JsonProcessingException e) {
			logger.error("ERROR JsonProcessingException"+e);
		}
	} 
}
