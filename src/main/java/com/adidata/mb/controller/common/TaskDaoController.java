package com.adidata.mb.controller.common;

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
import com.adidata.mb.dao.TaskDao;
import com.adidata.mb.entities.MbTask;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/taskdao")
public class TaskDaoController extends BaseDaoEngineController{
    
    @Autowired
    private TaskDao taskDao;    

	@RequestMapping(value = "/getTask", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getTask(@RequestParam("userId") String userId) throws Exception {
		logger.info(">> getTask - {}", new Object[] { userId });
		return new ResponseEntity<>(this.taskDao.getTask(userId), HttpStatus.OK);
	}

    @RequestMapping(value = "/insert", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> insert(@RequestBody MbTask task) throws Exception {
		logger.info(">> insert - {}", new Object[] { task });
        int result = this.taskDao.insert(task);
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(result);
	}
    
	@RequestMapping(value = "/deleteTask", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> deleteTask(@RequestBody Map<String, Object> bodyRequest) throws Exception {
		logger.info(">> deleteTask - {}", new Object[] { bodyRequest });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(bodyRequest != null && !bodyRequest.isEmpty()){
			Object taskIdObj = bodyRequest.get("taskId");
			long taskId = 0L;
			if(taskIdObj != null && taskIdObj instanceof Long){
				taskId = ((Long)  taskIdObj).longValue();
			}
			
			Object userIdObj = bodyRequest.get("userId");
            String userId = null;
			if(userIdObj != null ){
				userId = (String) userIdObj;
			}

			if(taskId != 0L && userId != null){
				objectModified = this.taskDao.deleteTask(taskId, userId);
			}
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(objectModified);
	}


	@RequestMapping(value = "/getDetailForExec", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getDetailForExec(@RequestParam(name="taskId", required=true) Long taskId) throws Exception {
		logger.info(">> getDetailForExec - {}", new Object[] { taskId });
		return new ResponseEntity<>(this.taskDao.getDetailForExec(taskId), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateStatus", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateStatus(@RequestBody Map<String, Object> bodyRequest) throws Exception {
		logger.info(">> updateStatus - {}", new Object[] { bodyRequest });

		HttpStatus statusResp = HttpStatus.OK;
		int objectModified = 0;

		if(bodyRequest != null && !bodyRequest.isEmpty()){
			Object taskIdObj = bodyRequest.get("taskId");
			long taskId = 0L;
			if(taskIdObj != null && taskIdObj instanceof Long){
				taskId = ((Long)  taskIdObj).longValue();
			}else if(taskIdObj != null && taskIdObj instanceof String){
				taskId = Long.valueOf((String) taskIdObj);
			}else{
				logger.debug(">\t taskIdObj: {}/{}", taskIdObj, taskIdObj != null? taskIdObj.getClass() : "null");
			}
			
			Object statusObj = bodyRequest.get("status");
            Byte status = null;
			if(statusObj != null && statusObj instanceof Byte){
				status= (Byte) statusObj;
			}else if(statusObj != null && statusObj instanceof String){
				status = Byte.valueOf((String) statusObj);
			}else{
				logger.debug(">\t statusObj: {}/{}", statusObj, statusObj != null? statusObj.getClass() : "null");
			}

			if(taskId != 0L && status != null){
				objectModified = this.taskDao.updateStatus(taskId, status.byteValue());
			}else{
				logger.debug(">\t Task Id / Status: [{}]/[{}]", taskId, status);
			}
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(objectModified);
	}

    


    
}
