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
import com.adidata.mb.dao.CurrencyDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/currencydao")
public class CurrencyDaoController extends BaseDaoEngineController {

    @Autowired
    private CurrencyDao currencyDao;

    @RequestMapping(value = "/getByCurrencyCode", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getByCurrencyCode(@RequestParam("currencyCode") String currencyCode) throws Exception {
        logger.info(">> getByCurrencyCode - {}", new Object[] { currencyCode });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.currencyDao.getByCurrencyCode(currencyCode));
    }

    @RequestMapping(value = "/getByIsoCurrencyId", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getByIsoCurrencyId(@RequestParam("isoCurrencyId") String isoCurrencyId) throws Exception {
        logger.info(">> getByIsoCurrencyId - {}", new Object[] { isoCurrencyId });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.currencyDao.getByIsoCurrencyId(isoCurrencyId));
    }

    @RequestMapping(value = "/getCurrency", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getByIsoCurrencyId() throws Exception {
        logger.info(">> getCurrency");
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.currencyDao.getCurrency());
    }

}
