package com.adidata.mb.controller.escrowtransfer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.escrowtransfer.EtMultiSofTransactionDao;
import com.adidata.mb.entities.MbMultiSofTransaction;

@RestController(value="escrowtransfer-multisoftransactiondaocontroller")
@RequestMapping("${engine-service.rest-uri}/escrowtransfer/multisoftransactiondao")
public class MultiSofTransactionDaoController extends BaseDaoEngineController{
    
    @Autowired
    private EtMultiSofTransactionDao etMultiSofTransactionDao;    

	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody MbMultiSofTransaction mst) {
		logger.info("create - {}", mst);
		etMultiSofTransactionDao.create(mst);
		return ResponseEntity.ok(mst);
	}

	@GetMapping("/getByRefNoAndActivityType")
	public ResponseEntity<?> getByRefNoAndActivityType(
			@RequestParam(name="refNo") String refNo,
			@RequestParam(name="userId") String userId,
			@RequestParam(name="activityType") String activityType) {
		logger.info(">> getByRefNoAndActivityType - {} {} {}", new Object[] { refNo, userId, activityType });
        String actType = activityType;
        if(actType != null && actType.isBlank()){
            actType = null;
        }
		return ResponseEntity.ok(etMultiSofTransactionDao.getByRefNoAndActivityType(refNo, userId, actType));
	}
}
