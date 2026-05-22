package com.adidata.mb.controller.purchase;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.purchase.MbLRTStationDao;
import com.adidata.mb.entities.MbKAIRegion;
import com.adidata.mb.entities.MbLRTStation;

@RestController
@RequestMapping("${engine-service.rest-uri}/mblrtstationDao")
public class MbLRTStationDaoController extends BaseDaoEngineController {

	@Autowired
	private MbLRTStationDao mbLRTStationDao;

	@RequestMapping(value = "/insertNewRegion", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertNewRegion(@RequestBody MbKAIRegion mbKAIRegion) throws Exception {
		logger.info(">> insertNewRegion - {} {} {}", new Object[] { mbKAIRegion });
		return new ResponseEntity<>(mbLRTStationDao.insertNewRegion(mbKAIRegion), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/insertNewLRTStation", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> insertNewLRTStation(@RequestBody MbLRTStation mbLRTStation) throws Exception {
		logger.info(">> insertNewLRTStation - {} {} {}", new Object[] { mbLRTStation });
		return new ResponseEntity<>(mbLRTStationDao.insertNewLRTStation(mbLRTStation), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getStationByStationCodeAndRegionCode", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> getStationByStationCodeAndRegionCode(@RequestBody MbLRTStation mbLRTStation) throws Exception {
		logger.info(">> getStationByStationCodeAndRegionCode - {} {} {}", new Object[] { mbLRTStation });
		return new ResponseEntity<>(mbLRTStationDao.getStationByStationCodeAndRegionCode(mbLRTStation), HttpStatus.OK);
	}

	
	@RequestMapping(value = "/getStationsByRegionCode", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> getStationsByRegionCode(@RequestBody MbKAIRegion obj) throws Exception {
		logger.info(">> getStationsByRegionCode - {} {} {}", new Object[] { obj });
		return new ResponseEntity<>(mbLRTStationDao.getStationsByRegionCode(obj), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getAllActiveStations", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getAllActiveStations() throws Exception {
		logger.info(">> getAllActiveStations - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.getAllActiveStations(), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getAllStations", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getAllStations() throws Exception {
		logger.info(">> getAllStations - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.getAllStations(), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/countStationByStationCodeAndRegionCode", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> countStationByStationCodeAndRegionCode(@RequestBody MbLRTStation obj) throws Exception {
		logger.info(">> countStationByStationCodeAndRegionCode - {} {} {}", new Object[] { obj });
		return new ResponseEntity<>(mbLRTStationDao.countStationByStationCodeAndRegionCode(obj), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getRegionByCode", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> getRegionByCode(@RequestBody MbKAIRegion obj) throws Exception {
		logger.info(">> getRegionByCode - {} {} {}", new Object[] { obj });
		return new ResponseEntity<>(mbLRTStationDao.getRegionByCode(obj), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/getAllRegion", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getAllRegion() throws Exception {
		logger.info(">> getAllRegion - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.getAllRegion(), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/countRegionByCode", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> countRegionByCode(@RequestBody MbKAIRegion obj) throws Exception {
		logger.info(">> countRegionByCode - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.countRegionByCode(obj), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/markStationInactive", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> markStationInactive(@RequestBody MbLRTStation obj) throws Exception {
		logger.info(">> markStationInactive - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.markStationInactive(obj), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/updateRegionData", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> updateRegionData(@RequestBody MbKAIRegion obj) throws Exception {
		logger.info(">> updateRegionData - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.updateRegionData(obj), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/updateLRTStationData", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> updateLRTStationData(@RequestBody MbLRTStation obj) throws Exception {
		logger.info(">> updateLRTStationData - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.updateLRTStationData(obj), HttpStatus.OK);
	}
	
	@RequestMapping(value = "/deleteLRTStationData", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> deleteLRTStationData(@RequestBody MbLRTStation obj) throws Exception {
		logger.info(">> deleteLRTStationData - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.deleteLRTStationData(obj), HttpStatus.OK);
	}

	@RequestMapping(value = "/getRandomUser", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<?> getRandomUser(Date startInterval, Date endInterval) throws Exception {
		logger.info(">> getRandomUser - {} {} {}", new Object[] {  });
		return new ResponseEntity<>(mbLRTStationDao.getRandomUser(startInterval,endInterval), HttpStatus.OK);
	}
}
