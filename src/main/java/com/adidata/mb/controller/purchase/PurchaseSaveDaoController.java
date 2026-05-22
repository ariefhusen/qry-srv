package com.adidata.mb.controller.purchase;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.purchase.PurchaseSaveListDao;
import com.adidata.mb.entities.MbMultiSofEscrowPurchase;
import com.adidata.mb.entities.PurchaseSave;

@RestController
@RequestMapping("${engine-service.rest-uri}/PurchaseSaveListDao")
public class PurchaseSaveDaoController extends BaseDaoEngineController {

	@Autowired
	private PurchaseSaveListDao purchaseSaveListDao;

	@RequestMapping(value = "/getPurchaseSaveList", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> PurchaseSave(@RequestParam("userId") String userId) throws Exception {

		logger.info(">> getPurchaseSaveList - {} {} {}", new Object[] { userId });
		return new ResponseEntity<>(purchaseSaveListDao.getPurchaseSaveList(userId), HttpStatus.OK);
	}

	@RequestMapping(value = "/getPurchaseSaveListByType", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPurchaseSaveListByType(@RequestParam("userId") String userId,
			@RequestParam("type") String type) throws Exception {

		logger.info(">> getPurchaseSaveListByType - {} {} {}", new Object[] { userId, type });
		return new ResponseEntity<>(purchaseSaveListDao.getPurchaseSaveListByType(userId, type), HttpStatus.OK);
	}

	@RequestMapping(value = "/getByUserIdAndCustNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getByUserIdAndCustNo(@RequestParam("userId") String userId,
			@RequestParam("custNo") String custNo) throws Exception {
		logger.info(">> getByUserIdAndCustNo - {} {} {}", new Object[] { userId, custNo });
		return new ResponseEntity<>(purchaseSaveListDao.getByUserIdAndCustNo(userId, custNo), HttpStatus.OK);
	}

	@RequestMapping(value = "/updatePurchaseSaveList", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updatePurchaseSaveList(@RequestBody PurchaseSave purchaseSave) throws Exception {
		logger.info(">> getByUserIdAndCustNo - {} {} {}", new Object[] { purchaseSave });
		return new ResponseEntity<Integer>(purchaseSaveListDao.updatePurchaseSaveList(purchaseSave), HttpStatus.OK);
	}

	@RequestMapping(value = "/editPurchaseSaveList", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> editPurchaseSaveList(@RequestBody PurchaseSave purchaseSave) throws Exception {
		logger.info(">> editPurchaseSaveList - {} {} {}", new Object[] { purchaseSave });
		return new ResponseEntity<Integer>(purchaseSaveListDao.editPurchaseSaveList(purchaseSave), HttpStatus.OK);
	}
	
	
	
	@RequestMapping(value = "/insertPurchaseSaveList", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertPurchaseSaveList(@RequestBody PurchaseSave purchaseSave) throws Exception {
		logger.info(">> insertPurchaseSaveList - {} {} {}", new Object[] { purchaseSave });
		return new ResponseEntity<Integer>(purchaseSaveListDao.insertPurchaseSaveList(purchaseSave), HttpStatus.OK);
	}
	
	
	@RequestMapping(value = "/deletePurchaseSaveList", method = RequestMethod.DELETE, produces = "application/json")
	public ResponseEntity<?> deletePurchaseSaveList(@RequestParam("userId") String userId, @RequestParam("custNo") String custNo) throws Exception {
		logger.info(">> deletePurchaseSaveList - {} {} {}", new Object[] { userId,custNo });
		return new ResponseEntity<Integer>(purchaseSaveListDao.deletePurchaseSaveList(userId,custNo), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/deleteAllPurchaseSaveList", method = RequestMethod.DELETE, produces = "application/json")
	public ResponseEntity<?> deleteAllPurchaseSaveList(@RequestParam("userId") String userId) throws Exception {
		logger.info(">> deleteAllPurchaseSaveList - {} {} {}", new Object[] { userId });
		return new ResponseEntity<Integer>(purchaseSaveListDao.deleteAllPurchaseSaveList(userId), HttpStatus.OK);
	}

}
