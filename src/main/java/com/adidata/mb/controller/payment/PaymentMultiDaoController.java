package com.adidata.mb.controller.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.payment.PaymentMultiSofTransactionDao;
import com.adidata.mb.entities.MbMultiSofEscrowPayment;
import com.adidata.mb.entities.MbMultiSofTransaction;
import com.adidata.mb.entities.MbTransaction;

@RestController
@RequestMapping("${engine-service.rest-uri}/paymentmultidao")
public class PaymentMultiDaoController extends BaseDaoEngineController{
    
	@Autowired
	private PaymentMultiSofTransactionDao multiSofTransactionDao;

    /**
     * Same function and result with the in Purchase.
     * @param mst
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/create", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> createTransaction(@RequestBody MbMultiSofTransaction mst)
			throws Exception {

		logger.info(">> create - {} {} {}", new Object[] { mst });
		return new ResponseEntity<>(multiSofTransactionDao.create(mst),HttpStatus.OK);
	}

    /**
     * Same function and result with the in Purchase.
     * @param refNo
     * @param userId
     * @param activityType
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/getByRefNoAndActivityType", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getByRefNoAndActivityType(
            @RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId, 
            @RequestParam("activityType") String activityType) throws Exception {

		logger.info(">> getByRefNoAndActivityType - {} {} {}", new Object[] { refNo, userId, activityType });
        String actType = activityType;
        if(actType != null && actType.isBlank()){
            actType = null;
        }
		return new ResponseEntity<>(multiSofTransactionDao.getByRefNoAndActivityType(refNo, userId, actType),
				HttpStatus.OK);
	}

    /**
     * CURRENTLY NOT USED IN PAYMENT SERVICE
     * 
     * @param refNo
     * @param userId
     * @param activityType
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/getWithinBankByRefNoAndActivityType", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getWithinBankByRefNoAndActivityType(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId, @RequestParam("activityType") String activityType) throws Exception {

		logger.info(">> getWithinBankByRefNoAndActivityType - {} {} {}", new Object[] { refNo, userId, activityType });
		return new ResponseEntity<>(
				multiSofTransactionDao.getWithinBankByRefNoAndActivityType(refNo, userId, activityType), HttpStatus.OK);
	}

    /**
     * Same function and result with the in Purchase.
     * @param refNo
     * @param userId
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/getByRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getByRefNo(@RequestParam("refNo") String refNo, @RequestParam("userId") String userId)
			throws Exception {

		logger.info(">> getByRefNo - {} {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<>(multiSofTransactionDao.getByRefNo(refNo, userId), HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param mbMultiSofEscrowPayment
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/createTransaction", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> createTransaction(@RequestBody MbMultiSofEscrowPayment mbMultiSofEscrowPayment)
			throws Exception {

		logger.info(">> createTransaction - {} {} {}", new Object[] { mbMultiSofEscrowPayment });
		return new ResponseEntity<Integer>(multiSofTransactionDao.createTransaction(mbMultiSofEscrowPayment), HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param refNo
     * @return
     * @throws Exception
     */
	@RequestMapping(value = "/getTransaction", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTransaction(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> getTransaction - {} {} {}", new Object[] { refNo });
		return new ResponseEntity<>(multiSofTransactionDao.getTransaction(refNo), HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param mbMultiSofEscrowPayment
     * @return
     * @throws Exception
     */
	@RequestMapping(value = "/updateTransaction", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> updateTransaction(@RequestBody MbMultiSofEscrowPayment mbMultiSofEscrowPayment)
			throws Exception {

		logger.info(">> updateTransaction - {} {} {}", new Object[] { mbMultiSofEscrowPayment });
		return new ResponseEntity<Integer>(multiSofTransactionDao.updateTransaction(mbMultiSofEscrowPayment),
				HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param mbMultiSofEscrowPayment
     * @return
     * @throws Exception
     */
	@RequestMapping(value = "/createTransactionTemp", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> createTransactionTemp(@RequestBody MbMultiSofEscrowPayment mbMultiSofEscrowPayment)
			throws Exception {

		logger.info(">> createTransactionTemp - {} {} {}", new Object[] { mbMultiSofEscrowPayment });
		return new ResponseEntity<Integer>(multiSofTransactionDao.createTransactionTemp(mbMultiSofEscrowPayment), HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param mbMultiSofEscrowPayment
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/createTransactionTask", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> createTransactionTask(@RequestBody MbMultiSofEscrowPayment mbMultiSofEscrowPayment) throws Exception {

        logger.info(">> createTransactionTask - {} {} {}", new Object[] { mbMultiSofEscrowPayment });
        return new ResponseEntity<Integer>(multiSofTransactionDao.createTransactionTask(mbMultiSofEscrowPayment), HttpStatus.OK);
    }

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param refNo
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/getTransactionTemp", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTransactionTemp(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> getTransactionTemp - {} {} {}", new Object[] { refNo });
		return new ResponseEntity<MbMultiSofEscrowPayment>(multiSofTransactionDao.getTransactionTemp(refNo), HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param refNo
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/checkExistingTransaction", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> checkExistingTransaction(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> checkExistingTransaction - {} {} {}", new Object[] { refNo });
		return new ResponseEntity<Integer>(multiSofTransactionDao.checkExistingTransaction(refNo), HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param ntb
     * @param userId
     * @param customerNo
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/getPaymentRePrint", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPaymentRePrint(@RequestParam("ntb") String ntb,
        @RequestParam("userId") String userId,
        @RequestParam("customerNo") String customerNo) throws Exception {

		logger.info(">> getPaymentRePrint - {} {} {}", new Object[] { ntb,  userId, customerNo});
		return new ResponseEntity<MbMultiSofEscrowPayment>(multiSofTransactionDao.getPaymentRePrint(ntb, userId, customerNo), HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param mbMultiSofEscrowPayment
     * @return
     */
    @RequestMapping(value = "/updateReprintKey", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> updateReprintKey(@RequestBody MbMultiSofEscrowPayment mbMultiSofEscrowPayment) {
        logger.info(">> updateReprintKey - {} {} {}", new Object[] { mbMultiSofEscrowPayment });
		return new ResponseEntity<Integer>(multiSofTransactionDao.updateReprintKey(mbMultiSofEscrowPayment), HttpStatus.OK);
    }

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param refNo
     * @param userId
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/checkIsMultiSof", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> checkIsMultiSof(@RequestParam("refNo") String refNo, @RequestParam("userId") String userId)
			throws Exception {

		logger.info(">> checkIsMultiSof - {} {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<Integer>(multiSofTransactionDao.checkIsMultiSof(refNo, userId), HttpStatus.OK);
	}

    /**
     * SPECIFIC FOR PAYMENT MULTISOF
     * @param refNo
     * @param userId
     * @return
     * @throws Exception
     */
	@RequestMapping(value = "/checkIsMultiSofSch", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> checkIsMultiSofSch(@RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId) throws Exception {

		logger.info(">> checkIsMultiSofSch - {} {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<Integer>(multiSofTransactionDao.checkIsMultiSofSch(refNo, userId), HttpStatus.OK);
	}

    /**
     * Method to get inquiry multisof transaction reference numbers for batch user
     * @param refNo
     * @param userId
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/getBatchUserMultiSofTrxByRefNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getBatchUserMultiSofTrxByRefNo(
            @RequestParam("refNo") String refNo,
			@RequestParam("userId") String userId) throws Exception {

		logger.info(">> getBatchUserMultiSofTrxByRefNo - {} {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<>(multiSofTransactionDao.getBatchUserMultiSofTrxByRefNo(refNo, userId), HttpStatus.OK);
	}


    /*
	 * From Batch Service (START)
	 */
	@RequestMapping(value = "/getDetailTaskForExec", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getDetailTaskForExec(@RequestParam("taskId") Long taskId) throws Exception {
		logger.info(">> getDetailTaskForExec - {}", new Object[] { taskId });

		HttpStatus statusResp = HttpStatus.OK;
		MbTransaction result = null;

		if(taskId != null && taskId != 0L){
			result = this.multiSofTransactionDao.getDetailTaskForExec(taskId);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(result);
	}

	@RequestMapping(value = "/updateTaskPaymentAmount", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateTaskPaymentAmount(@RequestBody MbMultiSofEscrowPayment mbMultiSofEscrowPayment) {
		logger.info(">> updateTaskPaymentAmount {}", new Object[] { mbMultiSofEscrowPayment });
		return new ResponseEntity<>(this.multiSofTransactionDao.updateTaskPaymentAmount(mbMultiSofEscrowPayment), HttpStatus.OK);
	}
	/*
	 * From Batch Service (END)
	 */
}
