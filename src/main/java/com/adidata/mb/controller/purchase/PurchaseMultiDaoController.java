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
import com.adidata.mb.dao.purchase.MultiSofTransactionDao;
import com.adidata.mb.entities.MbMultiSofEscrowPurchase;
import com.adidata.mb.entities.MbMultiSofTransaction;

@RestController
@RequestMapping("${engine-service.rest-uri}/purchasemultidao")
public class PurchaseMultiDaoController extends BaseDaoEngineController {

	@Autowired
	private MultiSofTransactionDao multiSofTransactionDao;
	
	
	
	@RequestMapping(value = "/create", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> createTransaction(@RequestBody MbMultiSofTransaction mst)
			throws Exception {

		logger.info(">> create - {} {} {}", new Object[] { mst });
		return new ResponseEntity<>(multiSofTransactionDao.create(mst),HttpStatus.OK);
	}

	@RequestMapping(value = "/getByRefNoAndActivityType", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getByRefNoAndActivityType(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId, @RequestParam("activityType") String activityType) throws Exception {

		logger.info(">> getByRefNoAndActivityType - {} {} {}", new Object[] { refNo, userId, activityType });
			if (activityType != null && activityType.isBlank() || activityType.equals("null")) {
				activityType = null;
			}
		return new ResponseEntity<>(multiSofTransactionDao.getByRefNoAndActivityType(refNo, userId, activityType),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/getWithinBankByRefNoAndActivityType", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getWithinBankByRefNoAndActivityType(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId, @RequestParam("activityType") String activityType) throws Exception {

		logger.info(">> getWithinBankByRefNoAndActivityType - {} {} {}", new Object[] { refNo, userId, activityType });
		return new ResponseEntity<>(
				multiSofTransactionDao.getWithinBankByRefNoAndActivityType(refNo, userId, activityType), HttpStatus.OK);
	}

	@RequestMapping(value = "/getByRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getByRefNo(@RequestParam("refNo") String refNo, @RequestParam("userId") String userId)
			throws Exception {

		logger.info(">> getByRefNo - {} {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<>(multiSofTransactionDao.getByRefNo(refNo, userId), HttpStatus.OK);
	}

	@RequestMapping(value = "/createTransaction", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> createTransaction(@RequestBody MbMultiSofEscrowPurchase mbMultiSofEscrowPurchase)
			throws Exception {

		logger.info(">> createTransaction - {} {} {}", new Object[] { mbMultiSofEscrowPurchase });
		return new ResponseEntity<Integer>(multiSofTransactionDao.createTransaction(mbMultiSofEscrowPurchase),
				HttpStatus.OK);
	}
	
	@RequestMapping(value = "/createTransactionTask", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> createTransactionTask(@RequestBody MbMultiSofEscrowPurchase mbMultiSofEscrowPurchase)
			throws Exception {

		logger.info(">> createTransactionTask - {} {} {}", new Object[] { mbMultiSofEscrowPurchase });
		return new ResponseEntity<Integer>(multiSofTransactionDao.createTransactionTask(mbMultiSofEscrowPurchase),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/getTransaction", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTransaction(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> getTransaction - {} {} {}", new Object[] { refNo });
		return new ResponseEntity<>(multiSofTransactionDao.getTransaction(refNo), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateTransaction", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateTransaction(@RequestBody MbMultiSofEscrowPurchase mbMultiSofEscrowPurchase)
			throws Exception {

		logger.info(">> updateTransaction - {} {} {}", new Object[] { mbMultiSofEscrowPurchase });
		return new ResponseEntity<Integer>(multiSofTransactionDao.updateTransaction(mbMultiSofEscrowPurchase),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/updateRRN", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateRRN(@Param("refNo") String refNo, @Param("userId") String userId,
			@Param("retrievalRefNo") String rrn) throws Exception {

		logger.info(">> updateRRN - {} {} {}", new Object[] { refNo, userId, rrn });
		return new ResponseEntity<Integer>(multiSofTransactionDao.updateRRN(refNo, userId, rrn), HttpStatus.OK);
	}

	@RequestMapping(value = "/createTransactionTemp", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> createTransactionTemp(@RequestBody MbMultiSofEscrowPurchase mbMultiSofEscrowPurchase)
			throws Exception {

		logger.info(">> createTransactionTemp - {} {} {}", new Object[] { mbMultiSofEscrowPurchase });
		return new ResponseEntity<Integer>(multiSofTransactionDao.createTransactionTemp(mbMultiSofEscrowPurchase),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/getTransactionTemp", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTransactionTemp(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> getTransactionTemp - {} {} {}", new Object[] { refNo });
		return new ResponseEntity<MbMultiSofEscrowPurchase>(multiSofTransactionDao.getTransactionTemp(refNo),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/checkExistingTransaction", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> checkExistingTransaction(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> checkExistingTransaction - {} {} {}", new Object[] { refNo });
		return new ResponseEntity<Integer>(multiSofTransactionDao.checkExistingTransaction(refNo), HttpStatus.OK);
	}

	@RequestMapping(value = "/getSumAmountTodayPurchaseMultiSof", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSumAmountTodayPurchaseMultiSof(@RequestParam("userId") String userId) throws Exception {

		logger.info(">> getSumAmountTodayPurchaseMultiSof - {} {} {}", new Object[] { userId });
		return new ResponseEntity<String>(multiSofTransactionDao.getSumAmountTodayPurchaseMultiSof(userId),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/getSuccessCount", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSuccessCount(@RequestParam("userId") String userId,
			@RequestParam(name="payeeCode",required = false) String payeeCode) throws Exception {

		logger.info(">> getSuccessCount - {} {} {}", new Object[] { userId, payeeCode });
		return new ResponseEntity<Long>(multiSofTransactionDao.getSuccessCount(userId, payeeCode), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateCheckStatus", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateCheckStatus(@RequestBody MbMultiSofEscrowPurchase mbMultiSofEscrowPurchase)
			throws Exception {

		logger.info(">> updateCheckStatus - {} {} {}", new Object[] { mbMultiSofEscrowPurchase });
		return new ResponseEntity<Integer>(multiSofTransactionDao.updateCheckStatus(mbMultiSofEscrowPurchase),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/updateTransactionStatus", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateTransactionStatus(@RequestBody MbMultiSofEscrowPurchase mbMultiSofEscrowPurchase)
			throws Exception {

		logger.info(">> updateTransactionStatus - {} {} {}", new Object[] { mbMultiSofEscrowPurchase });
		return new ResponseEntity<Integer>(multiSofTransactionDao.updateTransactionStatus(mbMultiSofEscrowPurchase),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/getTransactionById", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTransactionById(@RequestParam("transactionId") String transactionId) throws Exception {

		logger.info(">> getTransactionById - {} {} {}", new Object[] { transactionId });
		return new ResponseEntity<MbMultiSofEscrowPurchase>(multiSofTransactionDao.getTransactionById(transactionId),
				HttpStatus.OK);
	}

	@RequestMapping(value = "/checkIsMultiSof", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> checkIsMultiSof(@RequestParam("refNo") String refNo, @RequestParam("userId") String userId)
			throws Exception {

		logger.info(">> checkIsMultiSof - {} {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<Integer>(multiSofTransactionDao.checkIsMultiSof(refNo, userId), HttpStatus.OK);
	}

	@RequestMapping(value = "/checkIsMultiSofSch", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> checkIsMultiSofSch(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId) throws Exception {

		logger.info(">> checkIsMultiSofSch - {} {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<Integer>(multiSofTransactionDao.checkIsMultiSofSch(refNo, userId), HttpStatus.OK);
	}

	@RequestMapping(value = "/getBatchUserMultiSofTrxByRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getByRefNoAndActivityType(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId) throws Exception {

		logger.info(">> getBatchUserMultiSofTrxByRefNo - {} {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<>(multiSofTransactionDao.getBatchUserMultiSofTrxByRefNo(refNo, userId),
				HttpStatus.OK);
	}
}
