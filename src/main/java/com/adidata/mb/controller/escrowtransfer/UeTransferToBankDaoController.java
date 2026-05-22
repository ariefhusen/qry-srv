package com.adidata.mb.controller.escrowtransfer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.escrowtransfer.EtUeTransferToBankDao;
import com.adidata.mb.entities.MbUeTransferToBank;

@RestController(value="escrowtransfer-uetransfertobankdaocontroller")
@RequestMapping("${engine-service.rest-uri}/escrowtransfer/uetransfertobankdao")
public class UeTransferToBankDaoController extends BaseDaoEngineController{
    
    @Autowired
    private EtUeTransferToBankDao etUeTransferToBankDao;    

	@PostMapping("/insertTransferUeToBank")
	public ResponseEntity<?> insertTransferUeToBank(@RequestBody MbUeTransferToBank transfer) {
		logger.info("insertTransferUeToBank - {}", transfer);
		etUeTransferToBankDao.insertTransferUeToBank(transfer);
		return ResponseEntity.ok(null);
	}

	@PostMapping("/insertTransferUeToBankTemp")
	public ResponseEntity<?> insertTransferUeToBankTemp(@RequestBody MbUeTransferToBank transfer) {
		logger.info("insertTransferUeToBankTemp - {}", transfer);
		etUeTransferToBankDao.insertTransferUeToBankTemp(transfer);
		return ResponseEntity.ok(null);
	}

	@PutMapping("/updateECSDataForUETransfer")
	public ResponseEntity<?> updateECSDataForUETransfer(@RequestBody MbUeTransferToBank transfer) {
		logger.info("updateECSDataForUETransfer - {}", transfer);
		etUeTransferToBankDao.updateECSDataForUETransfer(transfer);
		return ResponseEntity.ok(null);
	}
    
	@PutMapping("/updateECSDataForUETransferTemp")
	public ResponseEntity<?> updateECSDataForUETransferTemp(@RequestBody MbUeTransferToBank transfer) {
		logger.info("updateECSDataForUETransferTemp - {}", transfer);
		etUeTransferToBankDao.updateECSDataForUETransferTemp(transfer);
		return ResponseEntity.ok(null);
	}

	@GetMapping("/getInquiryTransferUeToBank")
	public ResponseEntity<?> getInquiryTransferUeToBank(@RequestParam(name="userId") String userId, @RequestParam(name="refNo") String refNo) {
		logger.info("getInquiryTransferUeToBank - {}/{}", userId, refNo);
		return ResponseEntity.ok(etUeTransferToBankDao.getInquiryTransferUeToBank(userId, refNo));
	}

	@PutMapping("/updateTransferUeToBank")
	public ResponseEntity<?> updateTransferUeToBank(@RequestBody MbUeTransferToBank transfer) {
		logger.info("updateTransferUeToBank - {}", transfer);
		etUeTransferToBankDao.updateTransferUeToBank(transfer);
		return ResponseEntity.ok(null);
	}
}
