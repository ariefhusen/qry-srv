package com.adidata.mb.controller.batch;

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
import com.adidata.mb.dao.batch.MultiSofEscrowPurchaseDao;
import com.adidata.mb.entities.MbMultiSofEscrowPurchase;

@RestController
@RequestMapping("${engine-service.rest-uri}/multisofescrowpurchasedao")
public class MultiSofEscrowPurchaseDaoController extends BaseDaoEngineController {
    @Autowired
    private MultiSofEscrowPurchaseDao multiSofEscrowPurchaseDao;   

	@RequestMapping(value = "/insertPurchase", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> insertPurchase(@RequestBody MbMultiSofEscrowPurchase request) throws Exception {
		logger.info(">> insertPurchase - {}", new Object[] { request });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(request != null){
			objectModified = this.multiSofEscrowPurchaseDao.insertPurchase(request);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(String.format("%d", objectModified));
	}

	@RequestMapping(value = "/updatePurchase", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updatePurchase(@RequestBody MbMultiSofEscrowPurchase request) throws Exception {
		logger.info(">> updatePurchase - {}", new Object[] { request });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(request != null){
			objectModified = this.multiSofEscrowPurchaseDao.updatePurchase(request);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(String.format("%d", objectModified));
	}

	@RequestMapping(value = "/insertTask", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> insertTask(@RequestBody MbMultiSofEscrowPurchase request) throws Exception {
		logger.info(">> insertTask - {}", new Object[] { request });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(request != null){
			objectModified = this.multiSofEscrowPurchaseDao.insertTask(request);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(String.format("%d", objectModified));
	}

	@RequestMapping(value = "/insertPurchaseTemp", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> insertPurchaseTemp(@RequestBody MbMultiSofEscrowPurchase request) throws Exception {
		logger.info(">> insertPurchaseTemp - {}", new Object[] { request });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(request != null){
			objectModified = this.multiSofEscrowPurchaseDao.insertPurchaseTemp(request);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(String.format("%d", objectModified));
	}

    
	@RequestMapping(value = "/getPayeeCodeByTaskId", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getPayeeCodeByTaskId(@RequestParam("taskId") String taskId) throws Exception {
		logger.info(">> getPayeeCodeByTaskId - {}", new Object[] { taskId });

		HttpStatus statusResp = HttpStatus.OK;
		String result = "";

		if(taskId != null && !taskId.isBlank()){
			result = this.multiSofEscrowPurchaseDao.getPayeeCodeByTaskId(taskId);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(String.format("%s", result));
	}
    
	@RequestMapping(value = "/updateTaskPaymentAmount", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateTaskPaymentAmount(@RequestBody MbMultiSofEscrowPurchase request) throws Exception {
		logger.info(">> updateTaskPaymentAmount - {}", new Object[] { request });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(request != null){
			objectModified = this.multiSofEscrowPurchaseDao.updateTaskPaymentAmount(request);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body( objectModified);
	}

    
	@RequestMapping(value = "/getDetailTaskForExec", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getDetailTaskForExec(@RequestParam("taskId") Long taskId) throws Exception {
		logger.info(">> getDetailTaskForExec - {}", new Object[] { taskId });

		HttpStatus statusResp = HttpStatus.OK;
		Object result = null;

		if(taskId != null && taskId != 0L){
            try {
                result = (Object) this.multiSofEscrowPurchaseDao.getDetailTaskForExec(taskId);    
            } catch (Exception e) {
                logger.error(">\t Exception occured: ", e);
            }
			
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(result);
	}
    
}
