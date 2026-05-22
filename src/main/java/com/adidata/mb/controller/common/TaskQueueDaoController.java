package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.TaskQueueDao;
import com.adidata.mb.entities.MbTaskQueue;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/taskqueuedao")
public class TaskQueueDaoController extends BaseDaoEngineController {

	@Autowired
	private TaskQueueDao taskQueueDao;

	@RequestMapping(value = "/insert", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insert(@RequestBody MbTaskQueue queue) {
		logger.info(">> insert - {}", new Object[] {  });
		return new ResponseEntity<>(this.taskQueueDao.insert(queue), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/remove", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> remove(@RequestParam("taskId") String taskId, 
			@RequestParam("userId") String userId) {
		logger.info(">> remove - {}", new Object[] {  });
		return new ResponseEntity<>(this.taskQueueDao.remove(Long.parseLong(taskId),  userId), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/removeToday", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> removeToday(@RequestParam("taskId") String taskId) {
		logger.info(">> removeToday - {}", new Object[] {  });
		return new ResponseEntity<>(this.taskQueueDao.removeToday(Long.parseLong(taskId)), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/markAsProcessing", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> markAsProcessing() {
		logger.info(">> markAsProcessing - {}", new Object[] {  });
		return new ResponseEntity<>(this.taskQueueDao.markAsProcessing(), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/retrieve", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> retrieve() {
		logger.info(">> markAsProcessing - {}", new Object[] {  });
		return new ResponseEntity<>(this.taskQueueDao.retrieve(), HttpStatus.OK);
	}

	@RequestMapping(value = "/markAsDone", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> markAsDone(@RequestBody MbTaskQueue queue) {
		logger.info(">> markAsDone - {}", new Object[] {  });
		return new ResponseEntity<>(this.taskQueueDao.markAsDone(queue), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/countActive", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> countActive(@RequestParam("taskId") String taskId) {
		logger.info(">> countActive - {}", new Object[] {  });
		return new ResponseEntity<>(this.taskQueueDao.countActive(Long.parseLong(taskId)), HttpStatus.OK);
	}
	
	
}
