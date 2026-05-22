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
import com.adidata.mb.dao.escrowtransfer.EtTransferWithinBankDao;
import com.adidata.mb.entities.MbTransferWithinBank;

@RestController(value="escrowtransfer-transferwithinbankdaocontroller")
@RequestMapping("${engine-service.rest-uri}/escrowtransfer/transferwithinbankdao")
public class TransferWithinBankDaoController extends BaseDaoEngineController{
    
    @Autowired
    private EtTransferWithinBankDao etTransferWithinBankDao;    

	@PostMapping("/insertTransfer")
	public ResponseEntity<?> insertTransfer(@RequestBody MbTransferWithinBank transfer) {
		logger.info("insertTransfer - {}", transfer);
		etTransferWithinBankDao.insertTransfer(transfer);
		return ResponseEntity.ok(null);
	}

	@PostMapping("/insertTransferTemp")
	public ResponseEntity<?> insertTransferTemp(@RequestBody MbTransferWithinBank transfer) {
		logger.info("insertTransferTemp - {}", transfer);
		etTransferWithinBankDao.insertTransferTemp(transfer);
		return ResponseEntity.ok(null);
	}
    
	@PutMapping("/updateTransfer")
	public ResponseEntity<?> updateTransfer(@RequestBody MbTransferWithinBank transfer) {
		logger.info("updateTransfer - {}", transfer);
		etTransferWithinBankDao.updateTransfer(transfer);
		return ResponseEntity.ok(null);
	}
    
	@GetMapping("/getInquiryTransfer")
	public ResponseEntity<?> getInquiryTransfer(@RequestParam(name="userId") String userId, @RequestParam(name="refNo") String refNo) {
		logger.info("getInquiryTransfer - {}/{}", userId, refNo);
		return ResponseEntity.ok(etTransferWithinBankDao.getInquiryTransfer(userId, refNo));
	}
}
