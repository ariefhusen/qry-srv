package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.ActivityMethodDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/activitymethoddao")
public class ActivityMethodDaoController extends BaseDaoEngineController {

	@Autowired
	private ActivityMethodDao activityMethodDao;

	@RequestMapping(value = "/getActivityMethod", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getActivityMethod(@RequestParam("classMethod") String classMethod) {
		logger.info(">> ActivityMethodDao - {}", classMethod);
		return new ResponseEntity<>(this.activityMethodDao.getActivityMethod(classMethod), HttpStatus.OK);
	}
	
}
