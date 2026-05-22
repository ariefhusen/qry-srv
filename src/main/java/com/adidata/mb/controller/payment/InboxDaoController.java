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
import com.adidata.mb.dao.InboxDao;
import com.adidata.mb.entities.MbInbox;

@RestController
@RequestMapping("${engine-service.rest-uri}/inboxdao")
public class InboxDaoController extends BaseDaoEngineController{
    
    @Autowired
    private InboxDao inboxDao;

@RequestMapping(value = "/deletAllInboxByUserId", method = RequestMethod.DELETE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?>  deletAllInboxByUserId(
        @RequestParam("newStatus") String newStatus, 
        @RequestParam("userId") String userId, 
        @RequestParam("prevStatus") String prevStatus) throws Exception {
        logger.info(">> dropTsamsat {}", new Object[] { newStatus, userId, prevStatus });
		return new ResponseEntity<>(this.inboxDao.deletAllInboxByUserId(newStatus, userId, prevStatus), HttpStatus.OK);
    }

    @RequestMapping(value = "/getInbox", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<?> getInbox( @RequestParam("userId")  String userId) throws Exception{
        logger.info(">> getInbox {}", new Object[] { userId });
		return new ResponseEntity<>(this.inboxDao.getInbox(userId), HttpStatus.OK);
    }

    @RequestMapping(value = "/getInboxId", method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<?> getInboxId()  throws Exception{
        
        logger.info(">> getInbox {}", new Object[] { });
		return new ResponseEntity<>(this.inboxDao.getInboxId(), HttpStatus.OK);
    }

    @RequestMapping(value = "/insertInbox", method = RequestMethod.POST, produces = "application/json")
    public ResponseEntity<?>  insertInbox(@RequestBody MbInbox inbox) throws Exception{
        logger.info(">> insertPaymentTemp - {}", new Object[] { inbox });
		return new ResponseEntity<>(this.inboxDao.insertInbox( inbox), HttpStatus.OK);
    }

    @RequestMapping(value = "/updateInboxStatus", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateInboxStatus(
        @RequestParam("status") String status, 
        @RequestParam("inboxId") String inboxId) throws Exception{
        logger.info(">> updateInboxStatus {}", new Object[] { status, inboxId });
	    return new ResponseEntity<>(this.inboxDao.updateInboxStatus(status, inboxId), HttpStatus.OK);
    }

    @RequestMapping(value = "/updateInboxStatusByUserId", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateInboxStatusByUserId(
            @RequestParam("newStatus") String newStatus, 
            @RequestParam("userId") String userId, 
            @RequestParam("prevStatus") String prevStatus) throws Exception {
        logger.info(">> updateInboxStatusByUserId {}", new Object[] { newStatus, userId, prevStatus });
	    return new ResponseEntity<>(this.inboxDao.updateInboxStatusByUserId(newStatus, userId, prevStatus), HttpStatus.OK);
    }

    @RequestMapping(value = "/updateInboxStatusByUserIdLimited", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateInboxStatusByUserIdLimited(
            @RequestParam("newStatus") String newStatus, 
            @RequestParam("userId") String userId, 
            @RequestParam("prevStatus") String prevStatus) throws Exception {
        
        logger.info(">> updateInboxStatusByUserId {}", new Object[] { newStatus, userId, prevStatus });
	    return new ResponseEntity<>(this.inboxDao.updateInboxStatusByUserIdLimited(newStatus, userId, prevStatus), HttpStatus.OK);
    }



    
}
