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
import com.adidata.mb.dao.payment.PaymentSaveListDao;
import com.adidata.mb.entities.PaymentSave;

@RestController
@RequestMapping("${engine-service.rest-uri}/paymentsavelistdao")
public class PaymentSaveListDaoController extends BaseDaoEngineController {

    @Autowired
    private PaymentSaveListDao paymentSaveListDao;
    
    
    @RequestMapping(value = "/getPaymentSaveList", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getPaymentSaveList(@RequestParam("userId") String userId)  throws Exception{
        logger.info(">> getPaymentSaveList - {}", new Object[] { userId });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.paymentSaveListDao.getPaymentSaveList(userId));
    }

    @RequestMapping(value = "/getPaymentSaveListByType", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getPaymentSaveListByType(@RequestParam("userId") String userId, @RequestParam("type")  String type) throws Exception {
        logger.info(">> getPaymentSaveListByType - {}", new Object[] { userId, type });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.paymentSaveListDao.getPaymentSaveListByType(userId, type));
    }

    @RequestMapping(value = "/getByUserIdAndCustNo", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getByUserIdAndCustNo(@RequestParam("userId") String userId, @RequestParam("custNo") String custNo) throws Exception  {
        logger.info(">> getPaymentSaveListByType - {}", new Object[] { userId, custNo });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.paymentSaveListDao.getByUserIdAndCustNo(userId, custNo));
    }

    @RequestMapping(value = "/updatePaymentSaveList", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updatePaymentSaveList(@RequestBody PaymentSave paymentSave) throws Exception{
        logger.info(">> updatePaymentSaveList - {}", new Object[] { paymentSave });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.paymentSaveListDao.updatePaymentSaveList(paymentSave));
    }

    @RequestMapping(value = "/editPaymentSaveList", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> editPaymentSaveList(PaymentSave paymentSave) { logger.info(">> updatePaymentSaveList - {}", new Object[] { paymentSave });
        logger.info(">> editPaymentSaveList - {}", new Object[] { paymentSave });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.paymentSaveListDao.updatePaymentSaveList(paymentSave));
    }

    @RequestMapping(value = "/insertPaymentSaveList", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?>  insertPaymentSaveList(@RequestBody PaymentSave paymentSave) throws Exception {
        logger.info(">> insertPaymentSaveList - {}", new Object[] { paymentSave });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.paymentSaveListDao.insertPaymentSaveList(paymentSave));
    }

    @RequestMapping(value = "/deletePaymentSaveList", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?>  deletePaymentSaveList(@RequestParam("userId") String userId, @RequestParam("custNo")  String custNo) throws Exception{
        logger.info(">> deletePaymentSaveList - {}", new Object[] { userId,  custNo});
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.paymentSaveListDao.deletePaymentSaveList(userId, custNo));
    }

    @RequestMapping(value = "/deleteAllPaymentSaveList", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?>  deleteAllPaymentSaveList(@RequestParam("userId") String userId) throws Exception{
        logger.info(">> deleteAllPaymentSaveList - {}", new Object[] { userId});
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.paymentSaveListDao.deleteAllPaymentSaveList(userId));
    }

    
}
