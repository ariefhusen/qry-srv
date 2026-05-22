package com.adidata.mb.controller.batch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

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

import com.adidata.mb.dao.batch.BatchTaskQueueDao;
import com.adidata.mb.entities.MbTaskQueue;

@RestController
@RequestMapping("${engine-service.rest-uri}/batchtaskqueuedao")
public class BatchTaskQueueDaoController extends BaseDaoEngineController{

    @Autowired
    private BatchTaskQueueDao batchTaskQueueDao;
	
	@RequestMapping(value = "/markAsProcessingByType", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> markAsProcessingByType(@RequestBody Map<String, Object> bodyRequest) throws Exception {
		logger.info(">> markAsProcessingByType - {}", new Object[] { bodyRequest });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(bodyRequest != null && !bodyRequest.isEmpty()){
			List<String> typeList = new ArrayList<>();
			Object transactionTypeList = bodyRequest.get("transactionTypeList");
			if(transactionTypeList != null && transactionTypeList instanceof Iterable){
				List<?> tmpListObj = (List<?>) transactionTypeList;
				for(Object t : tmpListObj){
					typeList.add((String) t);
				}
			}

			Object maxRetryObj = bodyRequest.get("maxRetry");
			int maxRetry = 3;
			if(maxRetryObj instanceof Integer){
				maxRetry = (Integer) maxRetryObj;
			}
			objectModified = this.batchTaskQueueDao.markAsProcessingByType(typeList, maxRetry);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(String.format("%d", objectModified));
	}

	@RequestMapping(value = "/retrieveByType", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> retrieveByType(@RequestParam("transactionTypeList") List<String> transactionTypeList) throws Exception {
		logger.info(">> retrieveByType - {}", new Object[] { transactionTypeList });
		return new ResponseEntity<>(this.batchTaskQueueDao.retrieveByType(transactionTypeList), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/markAsDone", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> markAsDone(@RequestBody MbTaskQueue bodyRequest) throws Exception {
		
		logger.info(">> markAsDone - {}", new Object[] { bodyRequest });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(bodyRequest != null 
			&& bodyRequest.getTask() != null
			&& bodyRequest.getTask().getTaskId() != null
			&& bodyRequest.getDateTrx() != null){

			this.batchTaskQueueDao.markAsDone(bodyRequest);
		}
		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(objectModified);
	}
	
	@RequestMapping(value = "/removeToday", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> removeToday(@RequestBody Map<String, Object> bodyRequest) throws Exception {
		logger.info(">> removeToday - {}", new Object[] { bodyRequest });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(bodyRequest != null && !bodyRequest.isEmpty()){
			Object taskIdObj = bodyRequest.get("taskId");
			long taskId = 0L;
			if(taskIdObj != null && taskIdObj instanceof Long){
				taskId = ((Long)  taskIdObj).longValue();
			}
			
			Object dateTrxObj = bodyRequest.get("dateTrx");
			long dateTrxLong = 0L;
			Date dateTrx = null;

			if(dateTrxObj != null && dateTrxObj instanceof Long){
				dateTrxLong = ((Long) dateTrxObj).longValue();
				dateTrx = new Date(dateTrxLong);
			}

			if(taskId != 0L && dateTrx != null){
				objectModified = this.batchTaskQueueDao.removeToday(taskId, dateTrx);
			}
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(objectModified);
	}

	@RequestMapping(value = "/countActive", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> countActive(@RequestParam("taskId") Long taskId) throws Exception {
		logger.info(">> countActive - {}", new Object[] { taskId });
		int result = this.batchTaskQueueDao.countActive(taskId);
		return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(result);
	}

	@RequestMapping(value = "/markMultiSofAsProcessingByType", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> markMultiSofAsProcessingByType(@RequestBody Map<String, Object> bodyRequest) throws Exception {
		
		logger.info(">> markMultiSofAsProcessingByType - {}", bodyRequest );

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(bodyRequest != null && !bodyRequest.isEmpty()){
			Object transactionTypeObj = bodyRequest.get("transactionType");
			String transactionType = null;
			if(transactionTypeObj != null && transactionTypeObj instanceof String){
				transactionType = (String) transactionTypeObj;
			}else if(transactionTypeObj != null && transactionTypeObj instanceof Integer){
				transactionType = String.valueOf(transactionTypeObj);
			}
			
			if(transactionType == null) transactionType = "";

			int maxRetry = 3;
			Object maxRetryObj = bodyRequest.get("maxRetry");
			if(maxRetryObj != null && maxRetryObj instanceof Integer){
				maxRetry = (Integer) maxRetryObj;
			}

			objectModified = this.batchTaskQueueDao.markMultiSofAsProcessingByType(transactionType, maxRetry);
		}
		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(String.format("%d", objectModified));
	}

	@RequestMapping(value = "/retrieveMultiSofByType", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> retrieveMultiSofByType(@RequestParam("transactionType") String transactionType) throws Exception {
		logger.info(">> retrieveMultiSofByType - {}", new Object[] { transactionType });
		return new ResponseEntity<>(this.batchTaskQueueDao.retrieveMultiSofByType(transactionType), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/retrieveMultiSofChildrenByParent", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> retrieveMultiSofChildrenByParent(
		@RequestParam("parentRefNo") String parentRefNo,
		@RequestParam("maxRetry") Integer maxRetry,
		@RequestParam("counter") Integer counter,
		@RequestParam("dateTrx") Long dateTrx
		) throws Exception {
		logger.info(">> retrieveMultiSofChildrenByParent (parentRefNo/maxRetry/counter/dateTrx)- {}/{}/{}/{}", new Object[] { parentRefNo, maxRetry, counter,dateTrx});
		List<MbTaskQueue> result = null;
		if(parentRefNo != null && maxRetry != null){
			int cntInt = counter != null ? counter.intValue() : 0;
			long dateTrxLng = dateTrx != null ? dateTrx.longValue() : 0L;
			
			Date dateTrxObj = null;
			if(dateTrxLng > 0L){
				dateTrxObj = new Date(dateTrxLng);
			}

			result = this.batchTaskQueueDao.retrieveMultiSofChildrenByParent(parentRefNo, maxRetry.intValue(), cntInt ,dateTrxObj);
		}

		if(result == null){
			result = Collections.emptyList();
		}
		 
		return new ResponseEntity<>(result, HttpStatus.OK);
	}
}
