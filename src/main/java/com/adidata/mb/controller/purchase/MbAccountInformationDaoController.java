package com.adidata.mb.controller.purchase;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.MbAccountInformationDao;
import com.adidata.mb.entities.MbAccountInformation;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@RequestMapping("${engine-service.rest-uri}/mbaccountinformationdao")
public class MbAccountInformationDaoController extends BaseDaoEngineController {
	protected static Logger logger = LoggerFactory.getLogger(MbAccountInformationDaoController.class);

	@Autowired
	private MbAccountInformationDao mbAccountInformationDao;

	@RequestMapping(value = "/insertAccountInformation", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertAccountInformation(@RequestBody MbAccountInformation account) {
		logEvaluateRequest(account);
		logger.info(">> insertAccountInformation - {}", new Object[] { account });
		return new ResponseEntity<>(this.mbAccountInformationDao.insertAccountInformation(account),
				HttpStatus.OK);
		
	}
	

	@RequestMapping(value = "/updateAccountInformation", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateAccountInformation(@RequestBody MbAccountInformation account) throws Exception {
		logger.info(">> updateAccountInformation - {}", new Object[] { account });
		return new ResponseEntity<>(this.mbAccountInformationDao.updateAccountInformation(account), HttpStatus.OK);
	}

	
	@RequestMapping(value = "/getAccountInformation", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<List<MbAccountInformation>> getAccountInformation(@RequestParam("userId") String userId) throws Exception {
		logger.info(">> getAccountInformation - {}", new Object[] { userId });
		return new ResponseEntity<>(this.mbAccountInformationDao.getAccountInformation(userId), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getAllAccountInformation", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<List<MbAccountInformation>> getAllAccountInformation(@RequestParam("userId") String userId) throws Exception {
		logger.info(">> getAllAccountInformation - {}", new Object[] { userId });
		return new ResponseEntity<>(this.mbAccountInformationDao.getAllAccountInformation(userId), HttpStatus.OK);
	}



	@RequestMapping(value = "/getTotalByUserIdAndAccountNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTotalByUserIdAndAccountNo(
			@RequestParam("userId") String userId,
			@RequestParam("accountNo") String accountNo) throws Exception {
		logger.info(">> getTotalByUserIdAndAccountNo - {} {}", new Object[] { userId,accountNo });
		return new ResponseEntity<>(this.mbAccountInformationDao.getTotalByUserIdAndAccountNo(userId,accountNo), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getByUserIdAndAccountNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getByUserIdAndAccountNo(
			@RequestParam("userId") String userId,
			@RequestParam("accountNo") String accountNo) throws Exception {
		logger.info(">> getByUserIdAndAccountNo - {} {}", new Object[] { userId,accountNo });
		return new ResponseEntity<>(this.mbAccountInformationDao.getByUserIdAndAccountNo(userId,accountNo), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getAccProductByUserIdAndAccNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getAccProductByUserIdAndAccNo(
			@RequestParam("userId") String userId,
			@RequestParam("accountNo") String accountNo) throws Exception {
		logger.info(">> getAccProductByUserIdAndAccNo - {} {}", new Object[] { userId,accountNo });
		return new ResponseEntity<>(this.mbAccountInformationDao.getAccProductByUserIdAndAccNo(userId,accountNo), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/getByUserIdAndCurrencyCode", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getByUserIdAndCurrencyCode(
			@RequestParam("userId") String userId,
			@RequestParam("currencyCode") String currencyCode) throws Exception {
		
		logger.info(">> getByUserIdAndCurrencyCode - {} {}", new Object[] { userId,currencyCode });
		return new ResponseEntity<>(this.mbAccountInformationDao.getByUserIdAndCurrencyCode(userId,currencyCode), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/deleteAccount", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> deleteAccount(
			@RequestParam("userId") String userId,
			@RequestParam("accountNo") String accountNo) throws Exception {
		
		logger.info(">> deleteAccount - {} {}", new Object[] { userId,accountNo });
		return new ResponseEntity<>(this.mbAccountInformationDao.deleteAccount(userId,accountNo), HttpStatus.OK);
	}
	
	

	public static void logEvaluateRequest(Object params) {
		ObjectMapper obj=new ObjectMapper();
    	try {
			
			String sb = obj.writeValueAsString(params);
			logger.debug("Request [{}]",sb);
		} catch (JsonProcessingException e) {
			logger.error("ERROR JsonProcessingException"+e);
		}
	}
    public static void logEvaluateResponse(Object response) {
    	ObjectMapper obj=new ObjectMapper();
    	try {
			
			String sb = obj.writeValueAsString(response);
			logger.debug("Response [{}]",sb);
		} catch (JsonProcessingException e) {
			logger.error("ERROR JsonProcessingException"+e);
		}
	}  
}
