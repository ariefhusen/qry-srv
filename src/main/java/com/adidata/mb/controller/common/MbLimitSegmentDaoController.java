package com.adidata.mb.controller.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.controller.BaseDaoEngineController;
import com.adidata.mb.dao.MbLimitSegmentDao;

@RestController
@RequestMapping("${engine-service.rest-uri}/common/mblimitsegmentdao")
public class MbLimitSegmentDaoController extends BaseDaoEngineController {

	@Autowired
	private MbLimitSegmentDao mbLimitSegmentDao;

	@GetMapping("/getLimitSegment")
	public ResponseEntity<?> getLimitSegment(
			@RequestParam(name="transactionType",required=false) String transactionType,
			@RequestParam(name="subTransactionType",required=false) String subTransactionType,
			@RequestParam(name="segmentId",required=false) String segmentId
			) {
		logger.info("getLimitSegment - {}/{}/{}", transactionType, subTransactionType, segmentId);
		return ResponseEntity.ok(mbLimitSegmentDao.getLimitSegment(transactionType, subTransactionType, segmentId));
	}
}
