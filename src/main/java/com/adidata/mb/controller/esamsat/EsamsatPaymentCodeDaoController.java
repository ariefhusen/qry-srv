package com.adidata.mb.controller.esamsat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.esamsat.EsamsatPaymentCodeDao;
import com.adidata.mb.entities.MbEsamsatPaymentCode;

@RestController
@RequestMapping("${engine-service.rest-uri}/esamsatpaymentcodedao")
public class EsamsatPaymentCodeDaoController extends BaseDaoEngineController {

	@Autowired
	private EsamsatPaymentCodeDao esamsatPaymentCodeDao;

	@RequestMapping(value = "/create", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE,
			consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> create(@RequestBody MbEsamsatPaymentCode paymentCode) {
		logger.info(">> esamsat payment code create - {}", new Object[] { paymentCode });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatPaymentCodeDao.insertPaymentCode(paymentCode));
	}

	@RequestMapping(value = "/update", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE,
			consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> update(@RequestBody MbEsamsatPaymentCode paymentCode) {
		logger.info(">> esamsat payment code update - {}", new Object[] { paymentCode });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatPaymentCodeDao.updatePaymentCode(paymentCode));
	}

	@RequestMapping(value = "/getById", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getById(@RequestParam("id") String id) {
		logger.info(">> esamsat payment code getById - {}", new Object[] { id });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatPaymentCodeDao.getPaymentCodeById(id));
	}

	@RequestMapping(value = "/getByKodeBayar", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getByKodeBayar(@RequestParam("kodeBayar") String kodeBayar) {
		logger.info(">> esamsat payment code getByKodeBayar - {}", new Object[] { kodeBayar });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatPaymentCodeDao.getPaymentCodeByKodeBayar(kodeBayar));
	}

	@RequestMapping(value = "/getByInquiryId", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getByInquiryId(@RequestParam("inquiryId") String inquiryId) {
		logger.info(">> esamsat payment code getByInquiryId - {}", new Object[] { inquiryId });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatPaymentCodeDao.getPaymentCodeByInquiryId(inquiryId));
	}

	@RequestMapping(value = "/getByUserId", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getByUserId(@RequestParam("userId") String userId) {
		logger.info(">> esamsat payment code getByUserId - {}", new Object[] { userId });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatPaymentCodeDao.getPaymentCodesByUserId(userId));
	}
}
