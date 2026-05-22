package com.adidata.mb.controller.common;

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
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.MbUserInformationDao;
import com.adidata.mb.entities.MbUserInformation;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/mbuserinformationdao")
public class MbUserInformationDaoController extends BaseDaoEngineController {

	@Autowired
	private MbUserInformationDao mbUserInformationDao;
	
	@GetMapping("/getAllUserInformation/{hpNo}")
	public ResponseEntity<?> getAllUserInformation(@PathVariable("hpNo") String hpNo) {
		logger.info("getAllUserInformation - {}", hpNo);
		return ResponseEntity.ok(mbUserInformationDao.getAllUserInformation(hpNo));
	}
	
	@GetMapping("/getByUserId/{userId}")
	public ResponseEntity<?> getByUserId(@PathVariable("userId") String userId) {
		logger.info("getByUserId - {}", userId);
		return ResponseEntity.ok(mbUserInformationDao.getByUserId(userId));
	}
	
	@PutMapping("/updateNumFailedInputPin")
	public ResponseEntity<?> updateNumFailedInputPin(@RequestBody MbUserInformation ui) {
		logger.info("updateNumFailedInputPin - {}", ui);
		return ResponseEntity.ok(mbUserInformationDao.updateNumFailedInputPin(ui));
	}
	
	@PutMapping("/updateStatus")
	public ResponseEntity<?> updateStatus(@RequestBody MbUserInformation ui) {
		logger.info("updateStatus - {}", ui);
		return ResponseEntity.ok(mbUserInformationDao.updateStatus(ui));
	}
	
	
	@PutMapping("/updatePin")
	public ResponseEntity<?> updatePin(@RequestBody MbUserInformation ui) {
		logger.info("updatePin - {}", ui);
		return ResponseEntity.ok(mbUserInformationDao.updatePin(ui));
	}
	
	@PutMapping("/activateUser")
	public ResponseEntity<?> activateUser(@RequestBody MbUserInformation ui) {
		logger.info("activateUser - {}", ui);
		return ResponseEntity.ok(mbUserInformationDao.activateUser(ui));
	}
	
	@PutMapping("/updateSuccessfulOar/{userId}")
	public ResponseEntity<?> updateSuccessfulOar(@PathVariable("userId") String userId) {
		logger.info("updateSuccessfulOar - {}", userId);
		return ResponseEntity.ok(mbUserInformationDao.updateSuccessfulOar(userId));
	}
	
	@PutMapping("/updateDateLastLogin/{userId}")
	public ResponseEntity<?> updateDateLastLogin(@PathVariable("userId") String userId) {
		logger.info("updateDateLastLogin - {}", userId);
		return ResponseEntity.ok(mbUserInformationDao.updateDateLastLogin(userId));
	}
	
	@PostMapping("/getCountUserByHpNoOrEmail")
	public ResponseEntity<?> getCountUserByHpNoOrEmail(@RequestBody MbUserInformation ui) {
		logger.info("getCountUserByHpNoOrEmail - {}", ui);
		return ResponseEntity.ok(mbUserInformationDao.getCountUserByHpNoOrEmail(ui));
	}
	
	@PutMapping("/updateSegment")
	public ResponseEntity<?> updateSegment(@RequestBody MbUserInformation ui) {
		logger.info("updateDateLastLogin - {}", ui);
		return ResponseEntity.ok(mbUserInformationDao.updateSegment(ui));
	}
	
	@GetMapping("/getProfile/{userId}")
	public ResponseEntity<?> getProfile(@PathVariable("userId") String userId) {
		logger.info("getProfile - {}", userId);
		return ResponseEntity.ok(mbUserInformationDao.getProfile(userId));
	}
	
	@PostMapping("/insertUserInformation")
	public ResponseEntity<?> insertUserInformation(@RequestBody MbUserInformation ui) {
		logger.info("insertUserInformation - {}", ui);
		return new ResponseEntity<>(this.mbUserInformationDao.insertUserInformation(ui), HttpStatus.OK);
	}
	
	@PutMapping("/updateUserInformation")
	public ResponseEntity<?> updateUserInformation(@RequestBody MbUserInformation ui) {
		logger.info("updateUserInformation - {}", ui);
		return new ResponseEntity<>(this.mbUserInformationDao.updateUserInformation(ui), HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteUserInformation/{userId}")
	public ResponseEntity<?> deleteUserInformation(@PathVariable("userId") String userId) {
		logger.info("deleteUserInformation - {}", userId);
		return new ResponseEntity<>(this.mbUserInformationDao.deleteUserInformation(userId), HttpStatus.OK);
	}

	@GetMapping("/getUserAddresses/{hpNo}/{userId}")
	public ResponseEntity<?> getUserAddresses(@PathVariable("hpNo") String hpNo, @PathVariable("userId") String userId) {
		logger.info("getProfile - {}", userId);
		MbUserInformation ui = new MbUserInformation();
		ui.setHpNo(hpNo);
		ui.setUserId(userId);
		return ResponseEntity.ok(mbUserInformationDao.getUserAddresses(ui));
	}
	
	@GetMapping("/getStatusUser/{hpNo}")
	public ResponseEntity<?> getStatusUser(@PathVariable("hpNo") String hpNo) {
		logger.info("getStatusUser - [{}]", hpNo);
		return ResponseEntity.ok(mbUserInformationDao.getStatusUser(hpNo));
	}
	
	
}
