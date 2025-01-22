package com.inco.util;

import java.util.LinkedList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.arq.inco.core.ArqIncoException;
import com.arq.inco.core.ExceptionType;
import com.inco.util.enums.MensajesErrorEnum;

@Service
public class IncoRestClient {
	
	private static final Logger logger = LoggerFactory.getLogger(Utils.class);

	String baseUrl = "http://localhost:8080";
	String token = "aaeyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9.eyJleHAiOjE3MDA1ODg0NzcsImlkIjoibWFtZXp6IiwibmFtZSI6Im1hcmlvIG1lbmRleiIsInBvcnRhbCI6ImFwcCIsInByb2ZpbGVzIjpbIkFETUlOIiwiVVNFUiJdLCJlbWFpbCI6Im1lbmRlemFAZ21haWwuY29tIiwiYXBwIjoiSURFTlRJRklDQSIsImNvbXBhbnkiOiJjZ2kifQ.SH3GhWlyaP75T2Lj_yirDF0q3dep57uzBvMG6Wvzz_fSQBEYIpypZ3jV3k8aQSDo-P2HEinLqfSCDSbY427xNw";
	RestTemplate restTemplate = new RestTemplate();

	public ResponseEntity<?> postRequest(String uri, Object body, Class<?> responseclass) throws ArqIncoException {
		HttpEntity<?> request = new HttpEntity<>(body, getDefaultHeaders());
		try {
			ResponseEntity<String> response = restTemplate.exchange(baseUrl + uri, HttpMethod.POST, request, String.class);
			if(response.getStatusCode()==HttpStatus.OK || response.getStatusCode()==HttpStatus.CREATED) {
				return response;
			}else {
				logger.error(response.getStatusCode().toString()+" - "+response.getBody());
				throw new ArqIncoException(ExceptionType.ERROR_APPLICATION,MensajesErrorEnum.MSG_ERR_REST_CLIENT.getMensaje());
			}
		}catch (Exception e) {
			logger.error(e.getMessage());
			throw new ArqIncoException(ExceptionType.ERROR_APPLICATION,MensajesErrorEnum.MSG_ERR_REST_CLIENT.getMensaje());
		}
	}

	public ResponseEntity<String> getRequest(String uri, LinkedMultiValueMap<String, String> params) throws ArqIncoException{
		HttpEntity<?> request=params.isEmpty()?new HttpEntity<>(getDefaultHeaders()):new HttpEntity<>(params, getDefaultHeaders());
		try {
			ResponseEntity<String> response= restTemplate.getForEntity(baseUrl+uri, String.class,request);
			if(response.getStatusCode()==HttpStatus.OK ) {
				return response;
			}else {
				logger.error(response.getStatusCode().toString()+" - "+response.getBody());
				throw new ArqIncoException(ExceptionType.ERROR_APPLICATION,MensajesErrorEnum.MSG_ERR_REST_CLIENT.getMensaje());
			}
		}catch (Exception e) {
			logger.error(e.getMessage());
			throw new ArqIncoException(ExceptionType.ERROR_APPLICATION,MensajesErrorEnum.MSG_ERR_REST_CLIENT.getMensaje());
		}
		
	}
	
	private HttpHeaders getDefaultHeaders() {
		List<MediaType> mediaTypes = new LinkedList<MediaType>();
		mediaTypes.add(MediaType.APPLICATION_JSON);
		HttpHeaders headers = new HttpHeaders();
		headers.set("Authorization", "Bearer " + token);
		headers.setAccept(mediaTypes);
		headers.setContentType(MediaType.APPLICATION_JSON);
		return headers;
	}

}
