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
import com.adidata.mb.dao.BankDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/bankdao")
public class BankDaoController extends BaseDaoEngineController{
    
    @Autowired
    private BankDao bankDao;    

	@RequestMapping(value = "/getClearingBank", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getTask() throws Exception {
		logger.info(">> getClearingBank - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getClearingBank(), HttpStatus.OK);
	}

	
	@RequestMapping(value = "/getRealtimeBank", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getRealtimeBank() throws Exception {
		logger.info(">> getClearingBank - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getRealtimeBank(), HttpStatus.OK);
	}
    
	
	@RequestMapping(value = "/getFlipBank", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getFlipBank() throws Exception {
		logger.info(">> getFlipBank - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getFlipBank(), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getAllBank", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getAllBank() throws Exception {
		logger.info(">> getAllBank - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getAllBank(), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getInternalBank", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getInternalBank() throws Exception {
		logger.info(">> getInternalBank - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getInternalBank(), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getBifastBank", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getBifastBank() throws Exception {
		logger.info(">> getBifastBank - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getBifastBank(), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getBifastBank2", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getBifastBank2() throws Exception {
		logger.info(">> getBifastBank2 - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getBifastBank2(), HttpStatus.OK);
	}
    
	@RequestMapping(value = "/getBifastBankByBICCode", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getBifastBankByBICCode(@RequestParam("biCode")String biCode) throws Exception {
		logger.info(">> getBifastBankByBICCode - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getBifastBankByBICCode(biCode), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getBankByBiCode", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getBankByBiCode(@RequestParam("biCode")String biCode) throws Exception {
		logger.info(">> getBankByBiCode - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getBankByBiCode(biCode), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getBankByBicCode", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getBankByBicCode(@RequestParam("biCode")String biCode) throws Exception {
		logger.info(">> getBankByBicCode - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getBankByBicCode(biCode), HttpStatus.OK);
	}
	

	@RequestMapping(value = "/getBankByFlipCode", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getBankByFlipCode(@RequestParam("biCode")String biCode) throws Exception {
		logger.info(">> getBankByFlipCode - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getBankByFlipCode(biCode), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getBank", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getBank(@RequestParam("bankId")String biCode) throws Exception {
		logger.info(">> getBank - {}", new Object[] {  });
		return new ResponseEntity<>(this.bankDao.getBank(Long.parseLong(biCode)), HttpStatus.OK);
	}
    
}
