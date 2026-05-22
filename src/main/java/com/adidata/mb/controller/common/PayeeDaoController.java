package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.PayeeDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/payeedao")
public class PayeeDaoController extends BaseDaoEngineController {

	@Autowired
	private PayeeDao payeeDao;

	@RequestMapping(value = "/getPayee", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayee() {
		logger.info(">> getPayee - {}", new Object[] {  });
		return new ResponseEntity<>(this.payeeDao.getPayee(), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getPurchase", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPurchase() {
		logger.info(">> getPurchase - {}", new Object[] {  });
		return new ResponseEntity<>(this.payeeDao.getPurchase(), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getPurchaseByType", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPurchaseByType(@RequestParam("purchaseType") String purchaseType) {
		logger.info(">> getPurchaseByType - {}", new Object[] { purchaseType });
		return new ResponseEntity<>(this.payeeDao.getPurchaseByType(purchaseType), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getPayeePaymentByType", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayeePaymentByType(@RequestParam("paymentType") String paymentType) {
		logger.info(">> getPayeePaymentByType - {}", new Object[] { paymentType });
		return new ResponseEntity<>(this.payeeDao.getPayeePaymentByType(paymentType), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getPayeeByPayeeCode", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayeeByPayeeCode(@RequestParam("payeeCode") String payeeCode) {
		logger.info(">> getPayeeByPayeeCode - {}", new Object[] { payeeCode });
		return new ResponseEntity<>(this.payeeDao.getPayeeByPayeeCode(payeeCode), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getPayeeProductByPayeeProductCode", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayeeProductByPayeeProductCode(@RequestParam("payeeCode") String purchaseType,
			@RequestParam("payeeProductCode")String payeeProductCode) {
		logger.info(">> getPayeeProductByPayeeProductCode - {}", new Object[] { purchaseType ,payeeProductCode});
		return new ResponseEntity<>(this.payeeDao.getPayeeProductByPayeeProductCode(purchaseType,payeeProductCode), HttpStatus.OK);
	}

	
	@RequestMapping(value = "/getPayeeCardless", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayeeCardless() {
		logger.info(">> getPayeeCardless - {}", new Object[] {});
		return new ResponseEntity<>(this.payeeDao.getPayeeCardless(), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getPayeeCardlessByType", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayeeCardlessByType(@RequestParam("cardLessType") String cardLessType) {
		logger.info(">> getPayeeCardlessByType - {}", new Object[] {cardLessType});
		return new ResponseEntity<>(this.payeeDao.getPayeeCardlessByType(cardLessType), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getCardlessByPayeeCode", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getCardlessByPayeeCode(@RequestParam("payeeCode") String payeeCode) {
		logger.info(">> getCardlessByPayeeCode - {}", new Object[] {payeeCode});
		return new ResponseEntity<>(this.payeeDao.getCardlessByPayeeCode(payeeCode), HttpStatus.OK);
	}

	

}
