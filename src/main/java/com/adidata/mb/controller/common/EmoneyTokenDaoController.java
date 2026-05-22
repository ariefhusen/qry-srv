package com.adidata.mb.controller.common;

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
import com.adidata.mb.dao.EmoneyTokenDao;
import com.adidata.mb.entities.MbEmoneyAccounts;
import com.adidata.mb.entities.MbEmoneyTokens;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/emoneytokendao")
public class EmoneyTokenDaoController extends BaseDaoEngineController{

    @Autowired
    private EmoneyTokenDao emoneyTokenDao;

    @RequestMapping(value = "/getEmoneyAccount", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<MbEmoneyAccounts> getEmoneyAccount(@RequestParam("userId") String userId, @RequestParam("msisdn") String msisdn) throws Exception{
        logger.info(">> getEmoneyAccount - {}", new Object[] { userId, msisdn });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.emoneyTokenDao.getEmoneyAccount(userId, msisdn));
    }

    @RequestMapping(value = "/getToken", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<MbEmoneyTokens> getToken(@RequestParam("username") String username) throws Exception{
        logger.info(">> getToken - {}", new Object[] { username });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.emoneyTokenDao.getToken(username));
    }

    @RequestMapping(value = "/removeToken", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Integer> removeToken(@RequestParam("username") String username)  throws Exception{
        logger.info(">> getToken - {}", new Object[] { username });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.emoneyTokenDao.removeToken(username));
    }

    @RequestMapping(value = "/saveEmoneyToken", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Integer> saveEmoneyToken(@RequestBody MbEmoneyTokens arg0) throws Exception{
        logger.info(">> saveEmoneyToken - {}", new Object[] { arg0 });
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.emoneyTokenDao.saveEmoneyToken(arg0));
    }
    
}
