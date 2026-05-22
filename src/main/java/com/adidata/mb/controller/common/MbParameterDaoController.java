package com.adidata.mb.controller.common;

import org.patimura.util.datatype.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.MbParameterDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/mbparameterdao")
public class MbParameterDaoController extends BaseDaoEngineController {

	@Autowired
	private MbParameterDao mbParameterDao;
	
	@GetMapping("/getTemplates")
	public ResponseEntity<?> getTemplates(@RequestParam(name="appFlag", required=false) Integer appFlag) {
		logger.info("getTemplates - {}", appFlag);
		return ResponseEntity.ok(mbParameterDao.getTemplates(appFlag));
	}
	
	@GetMapping("/getProperties")
	public ResponseEntity<?> getProperties(@RequestParam(name="appFlag", required=false) Integer appFlag) {
		logger.info("getProperties - {}", appFlag);
		return ResponseEntity.ok(mbParameterDao.getProperties(appFlag));
	}

	@GetMapping("/getProperty")
	public ResponseEntity<?> getProperty(@RequestParam(name="propertyKey") String propertyKey,
			@RequestParam(name="appFlag", required=false) Integer appFlag) {
		logger.info("getProperty - {}, {}", propertyKey, appFlag);
		return ResponseEntity.ok(mbParameterDao.getProperty(propertyKey, appFlag));
	}

	@GetMapping("/getTemplate")
	public ResponseEntity<?> getTemplate(@RequestParam(name="templateKey") String templateKey,
			@RequestParam(name="appFlag", required=false) Integer appFlag) {
		logger.info("getProperty - {}, {}", templateKey, appFlag);
		return ResponseEntity.ok(mbParameterDao.getTemplate(templateKey, appFlag));
	}
	
	@PostMapping("/updateProperty")
	public ResponseEntity<?> updateProperty(@RequestBody Parameter parameter) {
		logger.info("updateProperty - {}", parameter);
		return ResponseEntity.ok(mbParameterDao.updateProperty(
				parameter.getModule(), parameter.getName(), parameter.getValue(), parameter.getAppFlag()));
	}

	@PostMapping("/getDetailParameter")
	public ResponseEntity<?> getDetailParameter(@RequestBody Parameter parameter) {
		logger.info("getDetailParameter - {}", parameter);
		return ResponseEntity.ok(mbParameterDao.getDetailParameter(parameter));
	}
}
