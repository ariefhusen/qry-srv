package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.AmountTrxOutDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/amounttrxoutdao")
public class AmountTrxOutDaoController extends BaseDaoEngineController {
    
    @Autowired
    private AmountTrxOutDao amountTrxOutDao;

    @RequestMapping(value = "/getSumAmountTodayTransaction", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getSumAmountTodayTransaction(@RequestParam("userId") String userId) throws Exception {
		logger.info(">> getSumAmountTodayTransaction - {}", new Object[] { userId });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.amountTrxOutDao.getSumAmountTodayTransaction(userId));
	}
}
