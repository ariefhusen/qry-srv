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
import com.adidata.mb.dao.TransactionTypeDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/transactiontypedao")
public class TransactionTypeDaoController extends BaseDaoEngineController{

    @Autowired
    private TransactionTypeDao transactionTypeDao;
    @RequestMapping(value = "/getTransactionDetailByType", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getTransactionDetailByType(@RequestParam("trxType") String trxType) {
        logger.info(">> getTransactionDetailByType - {}", new Object[] { trxType });
		return new ResponseEntity<>(this.transactionTypeDao.getTransactionDetailByType(trxType), HttpStatus.OK);
    }
}
