package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.StanIdLastDao;
import com.adidata.mb.entities.MbStan;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/stanidlastdao")
public class StanIdLastDaoController extends BaseDaoEngineController {

	@Autowired
	private StanIdLastDao stanIdLastDao;

	@RequestMapping(value = "/insert", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insert(@RequestBody MbStan stan) {
		logger.info(">> insert - {}", new Object[] { stan });
		return new ResponseEntity<>(this.stanIdLastDao.insert(stan), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getById/{id}", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getById(@PathVariable("id") Integer id) {
		logger.info(">> getById - {}", new Object[] {  id});
		return new ResponseEntity<>(this.stanIdLastDao.getById(id), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> update(@RequestBody MbStan stan) {
		logger.info(">> update - {}", new Object[] {  stan});
		return new ResponseEntity<>(this.stanIdLastDao.update(stan), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/deleteById/{id}", method = RequestMethod.DELETE, produces = "application/json")
	public ResponseEntity<?> deleteById(@PathVariable("id")Integer id) {
		logger.info(">> deleteById - {}", new Object[] {  id});
		return new ResponseEntity<>(this.stanIdLastDao.deleteById(id), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/increment/{id}", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<?> increment(@PathVariable("id")Integer id) {
		logger.info(">> increment - {}", new Object[] {  id});
		return new ResponseEntity<>(this.stanIdLastDao.increment(id), HttpStatus.OK);
	}

}
