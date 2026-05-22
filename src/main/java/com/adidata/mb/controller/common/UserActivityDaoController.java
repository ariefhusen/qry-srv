package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.UserActivityDao;
import com.adidata.mb.entities.UserActivity;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/useractivitydao")
public class UserActivityDaoController extends BaseDaoEngineController {

	@Autowired
	private UserActivityDao userActivityDao;
	
	@PostMapping("/insertUserActivity")
	public ResponseEntity<?> insertUserActivity(@RequestBody UserActivity activity) {
		logger.info("insertUserActivity - {}",activity.getRefNo());
		userActivityDao.insertUserActivity(activity);
		return ResponseEntity.ok(activity);
	}

	@PostMapping("/updateUserActivity")
	public ResponseEntity<?> updateUserActivity(@RequestBody UserActivity activity) {
		logger.info("updateUserActivity - {}", activity.getRefNo());
		userActivityDao.updateUserActivity(activity);
		return ResponseEntity.ok(activity);
	}
}
