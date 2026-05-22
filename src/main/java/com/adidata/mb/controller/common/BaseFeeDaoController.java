package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.BaseFeeDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/basefeedao")
public class BaseFeeDaoController extends BaseDaoEngineController {

	@Autowired
	private BaseFeeDao baseFeeDao;

	@RequestMapping(value = "/getBaseFee", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayee(@RequestParam("transactionType") String transactionType,
			@RequestParam("subTransactionType") String subTransactionType) {
		
		if(subTransactionType.equalsIgnoreCase("null"))
			subTransactionType=null;
		
		logger.info(">> getBaseFee - {}", new Object[] {transactionType,subTransactionType});
		return new ResponseEntity<>(this.baseFeeDao.getBaseFee(transactionType, subTransactionType), HttpStatus.OK);
	}

	@RequestMapping(value = "/getBaseFeeByMethod", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPurchase(@RequestParam("transactionType") String transactionType,
			@RequestParam("subTransactionType") String subTransactionType) {
		if(subTransactionType.equalsIgnoreCase("null"))
			subTransactionType=null;
		
		logger.info(">> getBaseFeeByMethod - {}", new Object[] {transactionType,subTransactionType});
		
		return new ResponseEntity<>(this.baseFeeDao.getBaseFeeByMethod(transactionType, subTransactionType),
				HttpStatus.OK);
	}

}
