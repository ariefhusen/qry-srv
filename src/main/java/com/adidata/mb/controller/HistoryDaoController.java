package com.adidata.mb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.dao.HistoryDao;
import com.adidata.mb.dao.MbUserInformationDao;
import com.adidata.mb.entities.MBHistory;
import com.adidata.mb.entities.MbUserInformation;

@RestController
@RequestMapping("${engine-service.rest-uri}/historydao")
public class HistoryDaoController extends BaseDaoEngineController {

	@Autowired
	private HistoryDao historyDao;
	
	@GetMapping("/generateHistoryId")
	public ResponseEntity<?> generateHistoryId() {
		logger.info("generateHistoryId");
		return ResponseEntity.ok(historyDao.generateHistoryId());
	}
	
	@GetMapping("/getHistoryList")
	public ResponseEntity<?> getHistoryList(@RequestParam("userId") String userId) {
		logger.info("getHistoryList - {}", userId);
		return ResponseEntity.ok(historyDao.getHistoryList(userId));
	}
	
	@PostMapping("/saveHistory")
	public ResponseEntity<?> saveHistory(@RequestBody MBHistory mbHistory) {
		logger.info("saveHistory - {}", mbHistory);
		return ResponseEntity.ok(historyDao.saveHistory(mbHistory));
	}
	
	@PutMapping("/updateStatusHistory")
	public ResponseEntity<?> updateStatusHistory(@RequestBody MBHistory mbHistory) {
		logger.info("updateStatusHistory - {}", mbHistory);
		return ResponseEntity.ok(historyDao.updateStatusHistory(mbHistory));
	}
	
	@GetMapping("/getHistoryByRefNo")
	public ResponseEntity<?> getHistoryByRefNo(@RequestParam("refNo") String refNo) {
		logger.info("getHistoryByRefNo - {}", refNo);
		return ResponseEntity.ok(historyDao.getHistoryByRefNo(refNo));
	}
}
