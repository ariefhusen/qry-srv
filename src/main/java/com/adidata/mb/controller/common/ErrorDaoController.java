package com.adidata.mb.controller.common;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.MbErrorDao;
import com.adidata.mb.entities.ErrorCust;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/mberrordao")
public class ErrorDaoController extends BaseDaoEngineController {

	@Autowired
	private MbErrorDao mbErrorDao;
	
	@GetMapping("/getListErrorByErrorCode")
	public ResponseEntity<?> getListErrorByErrorCode(@RequestParam(name="appFlag", required=false)  Integer appFlag,@RequestParam(name="errorCode", required=false)String errorCode) {
		logger.info("getListErrorByErrorCode - {} {}", appFlag,errorCode);
		List<ErrorCust> result=mbErrorDao.getListErrorByErrorCode(appFlag ,errorCode);
		return new ResponseEntity<>(result, HttpStatus.OK);
	}

	@GetMapping("/getDetailErrorMessageBy")
	public ResponseEntity<?> getDetailErrorMessageBy(@RequestParam("errorCode") String errorCode,@RequestParam("errorType")String errorType) {
		logger.info("getDetailErrorMessageBy - {} {}",errorCode, errorType);
		return ResponseEntity.ok(mbErrorDao.getDetailErrorMessageBy(errorType,errorCode));
	}
	
	@GetMapping("/getListErrorType")
	public ResponseEntity<?> getListErrorType() {
		logger.info("getListErrorType");
		return ResponseEntity.ok(mbErrorDao.getListErrorType());
	}
	
	@GetMapping("/getErrorMessage")
	public ResponseEntity<?> getErrorMessage( @RequestParam("errorCode") String arg0, @RequestParam("appFlag") Integer arg1) {
		logger.info("getErrorMessage - {} {}",arg0,arg1);
		return ResponseEntity.ok(mbErrorDao.getErrorMessage(arg0,arg1));
	}
	
	@GetMapping("/getListAll")
	public ResponseEntity<?> getListAll( @RequestParam("appFlag") String arg0) {
		logger.info("getListAll - {}",arg0);
		return ResponseEntity.ok(mbErrorDao.getListAll(Integer.parseInt(arg0)));
	}
	
	@GetMapping("/getListAllErrorByProblemOwner")
	public ResponseEntity<?> getListAllErrorByProblemOwner( @RequestParam("owner") String arg0) {
		logger.info("getListAllErrorByProblemOwner {}",arg0);
		return ResponseEntity.ok(mbErrorDao.getListAllErrorByProblemOwner(arg0));
	}
	
	
}
