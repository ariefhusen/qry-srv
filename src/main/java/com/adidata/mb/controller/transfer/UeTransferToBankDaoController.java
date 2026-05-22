package com.adidata.mb.controller.transfer;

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
import com.adidata.mb.dao.transfer.UeTransferToBankDao;
import com.adidata.mb.entities.MbTransaction;
import com.adidata.mb.entities.MbUeTransferToBank;
import com.adidata.mb.util.GeneralHelper;

@RestController
@RequestMapping("${engine-service.rest-uri}/uetransfertobankdao")
public class UeTransferToBankDaoController extends BaseDaoEngineController{
    
    @Autowired
    private UeTransferToBankDao UeTransferToBankDao;

    
	/*
	 * From Batch Service (START)
	 */
	@RequestMapping(value = "/getDetailTaskForExec", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getDetailTaskForExec(@RequestParam("taskId") Long taskId) throws Exception {
		logger.info(">> getDetailTaskForExec - {}", new Object[] { taskId });

		HttpStatus statusResp = HttpStatus.OK;
		MbTransaction result = null;

		if(taskId != null && taskId != 0L){
			result = this.UeTransferToBankDao.getDetailTaskForExec(taskId);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(result);
	}

	@RequestMapping(value = "/updateTaskTransferAmount", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateTaskTransferAmount(@RequestBody MbUeTransferToBank trfUe) {
		logger.info(">> updateTaskTransferAmount {}", new Object[] { trfUe });
		return new ResponseEntity<>(this.UeTransferToBankDao.updateTaskTransferAmount(trfUe), HttpStatus.OK);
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
		return new ResponseEntity<>(this.UeTransferToBankDao.getInquiryTransfer(userId,refNo), HttpStatus.OK);
	}

	@RequestMapping(value = "/getInquiryTransferTemp", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getInquiryTransferTemp(@RequestParam("userId") String userId,
			@RequestParam("refNo") String refNo) throws Exception {
		logger.info(">> getInquiryTransferTemp - {} {}", new Object[] { userId,refNo });
		return new ResponseEntity<>(this.UeTransferToBankDao.getInquiryTransferTemp(userId,refNo), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/insertTask", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> insertTask(@RequestBody MbUeTransferToBank trfUe) {
		logger.info(">> insertTask {}", new Object[] { trfUe });
		return new ResponseEntity<>(this.UeTransferToBankDao.insertTask(trfUe), HttpStatus.OK);
	}
	
	
	/*
	 * FROM PURCHASE ENGINE (END)
	 * 
	 * */
}
