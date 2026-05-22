package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.PhonePrefixDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/phoneprefixdao")
public class PhonePrefixDaoController extends BaseDaoEngineController {

	@Autowired
	private PhonePrefixDao phonePrefixDao;

	@RequestMapping(value = "/getPhonePrefix", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPhonePrefix() {
		logger.info(">> getPhonePrefix - {}", new Object[] {  });
		return new ResponseEntity<>(this.phonePrefixDao.getPhonePrefix(), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getPhonePrefixByPayeeCode", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPhonePrefixByPayeeCode(@RequestParam("payeeCode") String payeeCode) {
		logger.info(">> getPhonePrefixByPayeeCode - {}", new Object[] {  });
		return new ResponseEntity<>(this.phonePrefixDao.getPhonePrefixByPayeeCode(payeeCode), HttpStatus.OK);
	}

}
