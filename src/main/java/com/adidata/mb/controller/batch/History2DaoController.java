package com.adidata.mb.controller.batch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.History2Dao;
import com.adidata.mb.entities.MbHistory2;

@RestController
@RequestMapping("${engine-service.rest-uri}/history2dao")
public class History2DaoController extends BaseDaoEngineController {
    
    @Autowired
    private History2Dao history2Dao; 

    @RequestMapping(value = "/saveHistory", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?>saveHistory(@RequestBody MbHistory2 arg0) {
        logger.info(">> saveHistory - {}", new Object[] { arg0 });
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.APPLICATION_JSON).body(this.history2Dao.saveHistory(arg0));
    }
}
