package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.KkpdUserInformationDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/kkpduserinformationdao")
public class KkpdUserInformationDaoController extends BaseDaoEngineController {

	@Autowired
	private KkpdUserInformationDao kkpdUserInformationDao;

	@GetMapping("/getPreactiveKkpdUserInformation/{hpNo}")
	public ResponseEntity<?> getPreactiveKkpdUserInformation(@PathVariable("hpNo") String hpNo) {
		logger.info("getPreactiveKkpdUserInformation - {}", hpNo);
		return ResponseEntity.ok(kkpdUserInformationDao.getPreactiveKkpdUserInformation(hpNo));
	}
	
	@GetMapping("/getAllKkpdUserInformation/{hpNo}")
	public ResponseEntity<?> getAllKkpdUserInformation(@PathVariable("hpNo") String hpNo) {
		logger.info("getAllKkpdUserInformation - {}", hpNo);
		return ResponseEntity.ok(kkpdUserInformationDao.getAllKkpdUserInformation(hpNo));
	}
}
