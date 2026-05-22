package com.adidata.mb.controller.purchase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.purchase.PurchaseCancellationDao;
import com.adidata.mb.entities.MbPurchase;

@RestController
@RequestMapping("${engine-service.rest-uri}/purchasecancellationdao")
public class PurchaseCancellationDaoController extends BaseDaoEngineController {

	@Autowired
	private PurchaseCancellationDao purchaseCancellationDao;

	@RequestMapping(value = "/insertTransaction", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertTransaction(@RequestBody MbPurchase purchase) {
		logger.info(">> insertTransaction - {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseCancellationDao.insertTransaction(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/insertTransactionEscrow", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> insertTransactionEscrow(@RequestBody MbPurchase purchase) throws Exception {
		logger.info(">> insertTransactionEscrow - {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseCancellationDao.insertTransactionEscrow(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateTransaction", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateTransaction(@RequestBody MbPurchase purchase) throws Exception {
		logger.info(">> updateTransaction - {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseCancellationDao.updateTransaction(purchase), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/updateTransactionEscrow", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateTransactionEscrow(@RequestBody MbPurchase purchase) throws Exception {
		logger.info(">> updateTransactionEscrow - {}", new Object[] { purchase });
		return new ResponseEntity<>(this.purchaseCancellationDao.updateTransactionEscrow(purchase), HttpStatus.OK);
	}

	@RequestMapping(value = "/getEscrowTransaction", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getEscrowTransaction(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId) throws Exception {
		logger.info(">> getEscrowTransaction - {}", new Object[] { refNo });
		return new ResponseEntity<>(this.purchaseCancellationDao.getEscrowTransaction(refNo,userId), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getTransaction", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTransaction(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId) throws Exception {
		logger.info(">> getTransaction - {}", new Object[] { refNo });
		return new ResponseEntity<>(this.purchaseCancellationDao.getTransaction(refNo,userId), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getEscrowTransactionByRefRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getEscrowTransactionByRefRefNo(@RequestParam("refRefNo") String refRefNo,
			@RequestParam("userId") String userId) throws Exception {
		logger.info(">> getEscrowTransactionByRefRefNo - {}", new Object[] { refRefNo,userId });
		return new ResponseEntity<>(this.purchaseCancellationDao.getEscrowTransactionByRefRefNo(refRefNo,userId), HttpStatus.OK);
	}
	@RequestMapping(value = "/getTransactionByRefRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTransactionByRefRefNo(@RequestParam("refRefNo") String refRefNo,
			@RequestParam("userId") String userId) throws Exception {
		logger.info(">> getTransactionByRefRefNo - {}", new Object[] { refRefNo,userId });
		return new ResponseEntity<>(this.purchaseCancellationDao.getTransactionByRefRefNo(refRefNo,userId), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/countEscrowTransactionByRefRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> countEscrowTransactionByRefRefNo(@RequestParam("refRefNo") String refRefNo,
			@RequestParam("userId") String userId) throws Exception {
		logger.info(">> countEscrowTransactionByRefRefNo - {}", new Object[] { refRefNo,userId });
		return new ResponseEntity<>(this.purchaseCancellationDao.countEscrowTransactionByRefRefNo(refRefNo,userId), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/countTransactionByRefRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> countTransactionByRefRefNo(@RequestParam("refRefNo") String refRefNo,
			@RequestParam("userId") String userId) throws Exception {
		logger.info(">> countTransactionByRefRefNo - {}", new Object[] { refRefNo,userId });
		return new ResponseEntity<>(this.purchaseCancellationDao.countTransactionByRefRefNo(refRefNo,userId), HttpStatus.OK);
	}

}
