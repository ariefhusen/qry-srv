package com.adidata.mb.controller.purchase;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.adidata.mb.dao.purchase.PurchaseDao;
import com.adidata.mb.entities.MbPurchase;
import com.adidata.mb.entities.MbTransaction;
import com.adidata.mb.entities.PayeeProduct;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
@RestController
@RequestMapping("${engine-service.rest-uri}/purchasedao")
public class PurchaseDaoController extends BaseDaoEngineController {
	protected static Logger logger = LoggerFactory.getLogger(PurchaseDaoController.class);

	@Autowired
	private PurchaseDao purchaseDao;

	@RequestMapping(value = "/insertPurchase", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertPurchase(@RequestBody MbPurchase purchase) {
		logEvaluateRequest(purchase);
		logger.info(">> getInsertPurchase - {} - ");// new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseDao.insertPurchase(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/updatePurchase", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updatePurchase(@RequestBody MbPurchase purchase) throws Exception {
		logger.info(">> updatePurchase - {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseDao.updatePurchase(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/getSuccessTransaction", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSuccessTransaction(@RequestParam("refNo") String refNo) throws Exception {
		logger.info(">> getSuccessTransaction - {}", new Object[] { refNo });
		return new ResponseEntity<>(this.purchaseDao.getSuccessTransaction(refNo), HttpStatus.OK);
	}

	@RequestMapping(value = "/getSuccessTransactionMultiSof", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSuccessTransactionMultiSof(@RequestParam("refNo") String refNo) throws Exception {
		logger.info(">> getSuccessTransactionMultiSof - {}", new Object[] { refNo });
		return new ResponseEntity<>(this.purchaseDao.getSuccessTransactionMultiSof(refNo), HttpStatus.OK);
	}

	@RequestMapping(value = "/getPurchase", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPurchase(@RequestParam("refNo") String refNo, @RequestParam("userId") String userId) {
		logger.info("getPurchase - {} {}", refNo, userId);
		return new ResponseEntity<>(this.purchaseDao.getPurchase(refNo, userId), HttpStatus.OK);
	}

	@RequestMapping(value = "/getPurchaseTemp", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPurchaseTemp(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId) {
		logger.info(">> getPurchaseTemp {}", new Object[] { refNo });
		return new ResponseEntity<>(this.purchaseDao.getPurchaseTemp(refNo, userId), HttpStatus.OK);
	}

	@RequestMapping(value = "/getTotalAmount", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTotalAmount(@RequestParam("refNo") String refNo) {
		logger.info(">> getTotalAmount {}", new Object[] { refNo });
		return new ResponseEntity<>(this.purchaseDao.getTotalAmount(refNo), HttpStatus.OK);
	}

	@RequestMapping(value = "/insertTask", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertTask(@RequestBody MbPurchase purchase) {
		logger.info(">> insertTask {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseDao.insertTask(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/getTask", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTask(@RequestParam("taskId") Long taskId) {
		logger.info(">> getTask {}", new Object[] { taskId });
		return new ResponseEntity<>(this.purchaseDao.getTask(taskId), HttpStatus.OK);
	}

	@RequestMapping(value = "/insertPurchaseTemp", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertPurchaseTemp(@RequestBody MbPurchase purchase) {
		logger.info(">> insertPurchaseTemp {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseDao.insertPurchaseTemp(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/getInquiryPurchaseTemp", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getInquiryPurchaseTemp(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId) {
		logger.info(">> getInquiryPurchaseTemp {}", new Object[] { refNo });
		return new ResponseEntity<>(this.purchaseDao.getInquiryPurchaseTemp(refNo, userId), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateMetadata", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateMetadata(@RequestBody MbPurchase purchase) {
		logger.info(">> getInquiryPurchaseTemp {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseDao.updateMetadata(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/getSuccessCount", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSuccessCount(@RequestParam("userId") String userId,
			@RequestParam(name="payeeCode",required = false) String payeeCode) {
		logger.info(">> getSuccessCount {}", new Object[] {userId, payeeCode });
		return new ResponseEntity<>(this.purchaseDao.getSuccessCount(userId, payeeCode), HttpStatus.OK);
	}

	@RequestMapping(value = "/getSumAmountTodayPurchase", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSumAmountTodayPurchase(@RequestParam("userId") String userId) {
		logger.info(">> getSumAmountTodayPurchase {}", new Object[] { userId });
		return new ResponseEntity<>(this.purchaseDao.getSumAmountTodayPurchase(userId), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateTransactionStatus", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateTransactionStatus(@RequestBody MbPurchase purchase) {
		logger.info(">> updateTransactionStatus {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseDao.updateTransactionStatus(purchase), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/updateCheckStatus", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateCheckStatus(@RequestBody MbPurchase purchase) {
		logger.info(">> updateCheckStatus {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseDao.updateCheckStatus(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/getPurchaseByTransactionId", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPurchaseByTransactionId(@RequestParam("transactionId") String transactionId) {
		logger.info(">> getPurchaseByTransactionId - {}", new Object[] { transactionId });
		return new ResponseEntity<>(this.purchaseDao.getPurchaseByTransactionId(transactionId), HttpStatus.OK);
	}

	@RequestMapping(value = "/deletePayeeProduct", method = RequestMethod.DELETE, produces = "application/json")
	public ResponseEntity<?> deletePayeeProduct(@RequestParam("payeeCode") String payeeCode) {
		logger.info(">> deletePayeeProduct - {}", new Object[] { payeeCode });
		return new ResponseEntity<>(this.purchaseDao.deletePayeeProduct(payeeCode), HttpStatus.OK);
	}

	@RequestMapping(value = "/insertPayeeProduct", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertPayeeProduct(@RequestBody PayeeProduct payeeProduct) {
		logger.info(">> insertPayeeProduct - {}", new Object[] { payeeProduct });
		return new ResponseEntity<>(this.purchaseDao.insertPayeeProduct(payeeProduct), HttpStatus.OK);
	}

	@RequestMapping(value = "/getSumAmountTodayPurchasePulsa", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSumAmountTodayPurchasePulsa(@RequestParam("userId") String userId,
			@RequestParam("purchasePulsaType") String purchasePulsaType) {
		logger.info(">> getSumAmountTodayPurchasePulsa - {}", new Object[] { purchasePulsaType });
		return new ResponseEntity<>(this.purchaseDao.getSumAmountTodayPurchasePulsa(userId, purchasePulsaType),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/getSumAmountTodayPurchaseExcludePulsa", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSumAmountTodayPurchaseExcludePulsa(@RequestParam("userId") String userId,
			@RequestParam("purchasePulsaType") String purchasePulsaType) {
		logger.info(">> getSumAmountTodayPurchaseExcludePulsa - {}", new Object[] { purchasePulsaType });
		return new ResponseEntity<>(this.purchaseDao.getSumAmountTodayPurchaseExcludePulsa(userId, purchasePulsaType),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/selectPurchaseData", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> selectPurchaseData(@RequestParam("refNo") String refNo) {
		logger.info(">> selectPurchaseData - {}", new Object[] { refNo });
		return new ResponseEntity<>(this.purchaseDao.selectPurchaseData(refNo), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/selectAggregatedPurchaseToday", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> selectAggregatedPurchaseToday(@RequestParam("userId") String userId,
			@RequestParam(name="payeeCode",required = false) String payeeCode) {
		logger.info(">> selectAggregatedPurchaseToday - {}", new Object[] { userId,payeeCode });
		return new ResponseEntity<>(this.purchaseDao.getSelectAggregatedPurchaseToday(userId,payeeCode), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getCheckSuccessTransactionByRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSuccessTransactionByRefNo(@RequestParam("userId") String userId,
			@RequestParam("refNo") String refNo) {
		logger.info(">> getCheckSuccessTransactionByRefNo - {} {}", new Object[] { userId,refNo });
		return new ResponseEntity<>(this.purchaseDao.getCheckSuccessTransactionByRefNo(userId,refNo), HttpStatus.OK);
	}

	/*
	 * From Batch Service (START)
	 */
	@RequestMapping(value = "/getDetailTaskForExec", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getDetailTaskForExec(@RequestParam("taskId") Long taskId) throws Exception {
		logger.info(">> getDetailTaskForExec - {}", new Object[] { taskId });

		HttpStatus statusResp = HttpStatus.OK;
		MbTransaction result = null;

		if(taskId != null && taskId != 0L){
			result = this.purchaseDao.getDetailTaskForExec(taskId);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(result);
	}

	@RequestMapping(value = "/updateTaskPaymentAmount", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateTaskPaymentAmount(@RequestBody MbPurchase purchase) {
		logger.info(">> updateTaskPaymentAmount {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseDao.updateTaskPaymentAmount(purchase), HttpStatus.OK);
	}
	/*
	 * From Batch Service (END)
	 */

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
