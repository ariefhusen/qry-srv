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
import com.adidata.mb.dao.esamsat.EsamsatInquiryDao;
import com.adidata.mb.entities.MbEsamsatInquiry;

@RestController
@RequestMapping("${engine-service.rest-uri}/esamsatinquirydao")
public class EsamsatInquiryDaoController extends BaseDaoEngineController {

	@Autowired
	private EsamsatInquiryDao esamsatInquiryDao;

	@RequestMapping(value = "/create", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE,
			consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> create(@RequestBody MbEsamsatInquiry inquiry) {
		logger.info(">> esamsat inquiry create - {}", new Object[] { inquiry });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatInquiryDao.insertInquiry(inquiry));
	}

	@RequestMapping(value = "/update", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE,
			consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> update(@RequestBody MbEsamsatInquiry inquiry) {
		logger.info(">> esamsat inquiry update - {}", new Object[] { inquiry });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatInquiryDao.updateInquiry(inquiry));
	}

	@RequestMapping(value = "/getById", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getById(@RequestParam("id") String id) {
		logger.info(">> esamsat inquiry getById - {}", new Object[] { id });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatInquiryDao.getInquiryById(id));
	}

	@RequestMapping(value = "/getByIdAndUserId", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getByIdAndUserId(@RequestParam("id") String id, @RequestParam("userId") String userId) {
		logger.info(">> esamsat inquiry getByIdAndUserId - {} {}", new Object[] { id, userId });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatInquiryDao.getInquiryByIdAndUserId(id, userId));
	}

	@RequestMapping(value = "/getByUserId", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getByUserId(@RequestParam("userId") String userId) {
		logger.info(">> esamsat inquiry getByUserId - {}", new Object[] { userId });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON)
				.body(this.esamsatInquiryDao.getInquiryByUserId(userId));
	}
}
