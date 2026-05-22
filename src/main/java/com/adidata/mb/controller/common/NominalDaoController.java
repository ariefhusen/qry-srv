package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.NominalDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/nominaldao")
public class NominalDaoController extends BaseDaoEngineController {

	@Autowired
	private NominalDao nominalDao;

	@RequestMapping(value = "/getNominal", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayee(@RequestParam("serviceCode") String serviceCode) {
		
		logger.info(">> serviceCode - {}", new Object[] {serviceCode});
		return new ResponseEntity<>(this.nominalDao.getNominal(serviceCode), HttpStatus.OK);
	}
	
}
