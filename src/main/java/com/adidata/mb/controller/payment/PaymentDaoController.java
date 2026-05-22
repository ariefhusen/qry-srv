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
import com.adidata.mb.dao.payment.PaymentDao;
import com.adidata.mb.entities.MbMultiSofEscrowPayment;
import com.adidata.mb.entities.MbPayment;
import com.adidata.mb.entities.MbTransaction;

@RestController
@RequestMapping("${engine-service.rest-uri}/paymentdao")
public class PaymentDaoController extends BaseDaoEngineController{

    @Autowired
    private PaymentDao paymentDao;
    /*
	 * From Batch Service (START)
	 */
	@RequestMapping(value = "/getDetailTaskForExec", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getDetailTaskForExec(@RequestParam("taskId") Long taskId) throws Exception {
		logger.info(">> getDetailTaskForExec - {}", new Object[] { taskId });

		HttpStatus statusResp = HttpStatus.OK;
		MbTransaction result = null;

		if(taskId != null && taskId != 0L){
			result = this.paymentDao.getDetailTaskForExec(taskId);
		}

		return ResponseEntity.status(statusResp).contentType(MediaType.APPLICATION_JSON).body(result);
	}

	@RequestMapping(value = "/updateTaskPaymentAmount", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateTaskPaymentAmount(@RequestBody MbPayment payment) {
		logger.info(">> updateTaskPaymentAmount {}", new Object[] { payment });
		return new ResponseEntity<>(this.paymentDao.updateTaskPaymentAmount(payment), HttpStatus.OK);
	}
	/*
	 * From Batch Service (END)
	 */

     
    /*
	 * From Payment Service (START)
	 */
    
    @RequestMapping(value = "/dropTsamsat", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> dropTsamsat(@RequestBody MbPayment payment) {
		logger.info(">> dropTsamsat {}", new Object[] { payment });
		return new ResponseEntity<>(this.paymentDao.dropTsamsat(payment), HttpStatus.OK);
	}
    
    @RequestMapping(value = "/getAccNo", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getAccNo(@RequestParam("userId") String userId,
        @RequestParam("payeeCode") String payeeCode) throws Exception {

		logger.info(">> getAccNo - {} {}", new Object[] {  userId , payeeCode});
		return new ResponseEntity<>(this.paymentDao.getAccNo( userId, payeeCode), HttpStatus.OK);
	}

    @RequestMapping(value = "/getBillData", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getBillData(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> getBillData - {}", new Object[] {  refNo});
		return new ResponseEntity<>(this.paymentDao.getBillData( refNo), HttpStatus.OK);
	}

    @RequestMapping(value = "/getInquiryPayment", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getInquiryPayment(@RequestParam("refNo") String refNo,
        @RequestParam("userId") String userId) throws Exception {

		logger.info(">> getInquiryPayment - {} {}", new Object[] {  refNo, userId});
		return new ResponseEntity<>(this.paymentDao.getInquiryPayment( refNo, userId), HttpStatus.OK);
	}

    @RequestMapping(value = "/getInquiryPaymentTemp", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getInquiryPaymentTemp(@RequestParam("refNo") String refNo,
        @RequestParam("userId") String userId) throws Exception {

		logger.info(">> getInquiryPaymentTemp - {} {}", new Object[] {  refNo, userId});
		return new ResponseEntity<>(this.paymentDao.getInquiryPaymentTemp( refNo, userId), HttpStatus.OK);
	}


    @RequestMapping(value = "/getMultisofSuccessCount", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getMultisofSuccessCount(@RequestParam("userId") String userId,
        @RequestParam("payeeCode") String payeeCode) throws Exception {

		logger.info(">> getMultisofSuccessCount - {} {}", new Object[] {  userId , payeeCode});
		return new ResponseEntity<>(this.paymentDao.getMultisofSuccessCount( userId, payeeCode), HttpStatus.OK);
	}
    
    @RequestMapping(value = "/getMultisofSumAmountTodayPayment", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getMultisofSumAmountTodayPayment(@RequestParam("userId") String userId) throws Exception {

		logger.info(">> getMultisofSumAmountTodayPayment - {}", new Object[] {  userId });
		return new ResponseEntity<>(this.paymentDao.getMultisofSumAmountTodayPayment( userId), HttpStatus.OK);
	}

    @RequestMapping(value = "/getPayment", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPayment(@RequestParam("refNo") String refNo, @RequestParam("userId") String userId) throws Exception {

		logger.info(">> getPayment - {} {}", new Object[] {  refNo, userId });
		return new ResponseEntity<>(this.paymentDao.getPayment( refNo, userId), HttpStatus.OK);
	}

    @RequestMapping(value = "/getPaymentRePrint", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPaymentRePrint(@RequestParam("ntb") String ntb, 
        @RequestParam("userId") String userId,
        @RequestParam("customerNo") String customerNo) throws Exception {

		logger.info(">> getPaymentRePrint - {} {} {}", new Object[] {  ntb, userId, customerNo });
		return new ResponseEntity<>(this.paymentDao.getPaymentRePrint( ntb, userId, customerNo), HttpStatus.OK);
	}

    @RequestMapping(value = "/getPembatalanPayment", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getPembatalanPayment(@RequestParam("refNo") String refNo,
         @RequestParam("userId") String userId) throws Exception {

		logger.info(">> getPembatalanPayment - {} {}", new Object[] {  refNo, userId });
		return new ResponseEntity<>(this.paymentDao.getPembatalanPayment( refNo, userId), HttpStatus.OK);
	}
    
    @RequestMapping(value = "/getSuccessCount", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSuccessCount(@RequestParam("userId") String userId, @RequestParam(name= "payeeCode", required = false) String payeeCode) throws Exception {

		logger.info(">> getSuccessCount(userId, payeeCode) - {} {}", new Object[] {  userId, payeeCode });
		return new ResponseEntity<>(this.paymentDao.getSuccessCount( userId, payeeCode), HttpStatus.OK);
	}

    @RequestMapping(value = "/getSuccessTransaction", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSuccessTransaction(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> getSuccessTransaction - {}", new Object[] {  refNo });
		return new ResponseEntity<>(this.paymentDao.getSuccessTransaction( refNo), HttpStatus.OK);
	}

    @RequestMapping(value = "/getSumAmountTodayPayment", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getSumAmountTodayPayment(@RequestParam("userId") String userId) throws Exception {

		logger.info(">> getSumAmountTodayPayment - {}", new Object[] {  userId });
		return new ResponseEntity<>(this.paymentDao.getSumAmountTodayPayment( userId), HttpStatus.OK);
	}

    @RequestMapping(value = "/getTask", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTask(@RequestParam("taskId") String taskId) throws Exception {

		logger.info(">> getTask - {}", new Object[] {  taskId });
        Long taskIdL =  0L;
        if(taskId != null && !taskId.isBlank()){
            taskIdL = Long.valueOf(taskId);
        }
        
		return new ResponseEntity<>(this.paymentDao.getTask( taskIdL), HttpStatus.OK);
	}
    
    @RequestMapping(value = "/getTotalAmount", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTotalAmount(@RequestParam("refNo") String refNo) throws Exception {

		logger.info(">> getTotalAmount - {}", new Object[] {  refNo });
		return new ResponseEntity<>(this.paymentDao.getTotalAmount( refNo), HttpStatus.OK);
	}
    
    @RequestMapping(value = "/getTsamsatPayment", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getTsamsatPayment(@RequestParam("customerNo") String customerNo,
        @RequestParam("userId") String userId,
        @RequestParam("payeeCode") String payeeCode) throws Exception {

		logger.info(">> getTsamsatPayment - {} {} {}", new Object[] { customerNo, userId, payeeCode });
		return new ResponseEntity<>(this.paymentDao.getTsamsatPayment( customerNo, userId, payeeCode), HttpStatus.OK);
	}

    @RequestMapping(value = "/getUpdateAroPayment", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getUpdateAroPayment(@RequestParam("refNo") String refNo,
        @RequestParam("userId") String userId) throws Exception {

		logger.info(">> getUpdateAroPayment - {} {}", new Object[] { refNo, userId });
		return new ResponseEntity<>(this.paymentDao.getUpdateAroPayment( refNo, userId), HttpStatus.OK);
	}

    @RequestMapping(value = "/insertPayment", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertPayment(@RequestBody MbPayment mbPayment) throws Exception {

		logger.info(">> insertPayment - {}", new Object[] { mbPayment });
		return new ResponseEntity<>(this.paymentDao.insertPayment( mbPayment), HttpStatus.OK);
	}
    
    @RequestMapping(value = "/insertPaymentTemp", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertPaymentTemp(@RequestBody MbPayment mbPayment) throws Exception {

		logger.info(">> insertPaymentTemp - {}", new Object[] { mbPayment });
		return new ResponseEntity<>(this.paymentDao.insertPaymentTemp( mbPayment), HttpStatus.OK);
	}

    @RequestMapping(value = "/insertTask", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertTask(@RequestBody MbPayment mbPayment) throws Exception {

		logger.info(">> insertTask - {}", new Object[] { mbPayment });
		return new ResponseEntity<>(this.paymentDao.insertTask( mbPayment), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateCashBackPayment", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateCashBackPayment(@RequestBody MbPayment payment) {
		logger.info(">> updateCashBackPayment {}", new Object[] { payment });

		return new ResponseEntity<>(this.paymentDao.updateCashBackPayment(payment.getRefNo(), payment.getUser().getUserId(), payment.getAmount()), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateMetadata", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateMetadata(@RequestBody MbPayment payment) {
		logger.info(">> updateMetadata {}", new Object[] { payment });

		return new ResponseEntity<>(this.paymentDao.updateMetadata(payment), HttpStatus.OK);
	}

    public void updateMultisofTaskMetadata(MbMultiSofEscrowPayment arg0) {
        throw new UnsupportedOperationException("Unimplemented method 'updateMultisofTaskMetadata'");
    }

	@RequestMapping(value = "/updatePayment", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updatePayment(@RequestBody MbPayment payment) {
		logger.info(">> updatePayment {}", new Object[] { payment });

		return new ResponseEntity<>(this.paymentDao.updatePayment(payment), HttpStatus.OK);
	}

	@RequestMapping(value = "/updatePaymentTsamsat", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updatePaymentTsamsat(@RequestBody MbPayment payment) {
		logger.info(">> updatePaymentTsamsat {}", new Object[] { payment });

		return new ResponseEntity<>(this.paymentDao.updatePaymentTsamsat(payment), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateReprintKey", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateReprintKey(@RequestBody MbPayment payment) {
		logger.info(">> updateReprintKey {}", new Object[] { payment });

		return new ResponseEntity<>(this.paymentDao.updateReprintKey(payment), HttpStatus.OK);
	}

	@RequestMapping(value = "/updateTaskMetadata", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> updateTaskMetadata(@RequestBody MbPayment payment) {
		logger.info(">> updateTaskMetadata {}", new Object[] { payment });

		return new ResponseEntity<>(this.paymentDao.updateTaskMetadata(payment), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/selectAggregatedPaymentToday", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> selectAggregatedPurchaseToday(@RequestParam("userId") String userId,
			@RequestParam(name="payeeCode",required = false) String payeeCode) {
		logger.info(">> selectAggregatedPurchaseToday - {}", new Object[] { userId,payeeCode });
		return new ResponseEntity<>(this.paymentDao.getSelectAggregatedPaymentToday(userId, payeeCode), HttpStatus.OK);
	}
    
    /*
	 * From Payment Service (END)
	 */
    
}
