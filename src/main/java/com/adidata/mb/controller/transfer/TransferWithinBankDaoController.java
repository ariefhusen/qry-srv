package com.adidata.mb.controller.transfer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.transfer.TransferWithinBankDao;
import com.adidata.mb.entities.MbTransaction;
import com.adidata.mb.entities.MbTransferWithinBank;


@RestController
@RequestMapping("${engine-service.rest-uri}/transferwithinbankdao")
public class TransferWithinBankDaoController extends BaseDaoEngineController {
    
    @Autowired
    private TransferWithinBankDao transferWithinBankDao;

    
	/*
	 * From Batch Service (START)
	 */
	@RequestMapping(value = "/getDetailTaskForExec", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getDetailTaskForExec(@RequestParam("taskId") Long taskId) throws Exception {
		logger.info(">> getDetailTaskForExec - {}", new Object[] { taskId });

		HttpStatus statusResp = HttpStatus.OK;
		MbTransaction result = null;

		if(taskId != null && taskId != 0L){
			result = this.transferWithinBankDao.getDetailTaskForExec(taskId);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(result);
	}
	/*
	 * From Batch Service (END)
	 */

	
	
	/*
	 * FROM PURCHASE ENGINE (START)
	 * 
	 * */
	
	@RequestMapping(value = "/getInquiryTransfer", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getInquiryTransfer(@RequestParam("userId") String userId,
			@RequestParam("refNo") String refNo) throws Exception {
		logger.info(">> getInquiryTransfer - {} {}", new Object[] { userId,refNo });
		return new ResponseEntity<>(this.transferWithinBankDao.getInquiryTransfer(userId,refNo), HttpStatus.OK);
	}

	@RequestMapping(value = "/getInquiryTransferTemp", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getInquiryTransferTemp(@RequestParam("userId") String userId,
			@RequestParam("refNo") String refNo) throws Exception {
		logger.info(">> getInquiryTransferTemp - {} {}", new Object[] { userId,refNo });
		return new ResponseEntity<>(this.transferWithinBankDao.getInquiryTransferTemp(userId,refNo), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/insertTask", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> insertTask(@RequestBody MbTransferWithinBank trfBank) {
		logger.info(">> insertTask {}", new Object[] { trfBank });
		return new ResponseEntity<>(this.transferWithinBankDao.insertTask(trfBank), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/updateTransfer", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateTransfer(@RequestBody MbTransferWithinBank trfBank) {
		logger.info(">> updateTransfer {}", new Object[] { trfBank });
		return new ResponseEntity<>(this.transferWithinBankDao.updateTransfer(trfBank), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getTask/{taskId}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getTask(@PathVariable("userId") Long taskId) throws Exception {
		logger.info(">> getTask - {} {}", new Object[] { taskId });
		return new ResponseEntity<>(this.transferWithinBankDao.getTask(taskId), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getSumAmountTodayTransfer/{userId}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getTask(@PathVariable("userId") String userId) throws Exception {
		logger.info(">> getSumAmountTodayTransfer - {} {}", new Object[] { userId });
		return new ResponseEntity<>(this.transferWithinBankDao.getSumAmountTodayTransfer(userId), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getSuccessTransaction/{refNo}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getSuccessTransaction(@PathVariable("refNo") String refNo) throws Exception {
		logger.info(">> getSuccessTransaction - {} {}", new Object[] { refNo });
		return new ResponseEntity<>(this.transferWithinBankDao.getSuccessTransaction(refNo), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/insertTransferTemp/{refNo}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> insertTransferTemp(@RequestBody MbTransferWithinBank trfBank) throws Exception {
		logger.info(">> insertTransferTemp - {} {}", new Object[] { trfBank });
		return new ResponseEntity<>(this.transferWithinBankDao.insertTransferTemp(trfBank), HttpStatus.OK);
	}
	
	
	/*
	 * FROM PURCHASE ENGINE (END)
	 * 
	 * */
}
