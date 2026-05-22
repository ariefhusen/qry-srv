package com.adidata.mb.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.adidata.mb.dao.GenericMapper;

@RestController
@RequestMapping("${engine-service.rest-uri}")
public class GenericCrudController extends BaseDaoEngineController {

	@Autowired
	private GenericMapper genericMapper;

	@RequestMapping(value = "/genericcruddao", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<?> handleCrud(@RequestBody Map<String, Object> request) {
		logger.debug("request:::" + request);
		String op = (String) request.get("operation");
		String table = (String) request.get("table");
		Map<String, Object> data = (Map<String, Object>) request.get("data");
		Map<String, Object> where = (Map<String, Object>) request.get("where");

		switch (op.toLowerCase()) {

		case "create":
			return ResponseEntity.ok(genericMapper.insertRecord(table, data));
		case "read":
			List<Map<String, Object>> result = null;
			if ((String) request.get("sql") != null) {
				result = genericMapper.customSql((String) request.get("sql"));
				return ResponseEntity.ok(this.HashMapUtility(result));

			} else {
				result = genericMapper.selectRecords(table, where);
				return ResponseEntity.ok(result);
			}
		case "update":
			return ResponseEntity.ok(genericMapper.updateRecord(table, data, where));
		case "delete":
			return ResponseEntity.ok(genericMapper.deleteRecord(table, where));
		default:
			return ResponseEntity.badRequest().body("Unsupported operation");
		}
	}

	List<Map<String, Object>> HashMapUtility(List<Map<String, Object>> listdata) {
		List<Map<String, Object>> result = new ArrayList<>();

		for (Map<String, Object> row : listdata) {
			Map<String, Object> cleanRow = new HashMap<>();
			for (Map.Entry<String, Object> entry : row.entrySet()) {
				Object value = entry.getValue();
				if (value instanceof oracle.sql.TIMESTAMP) {
					try {
						value = ((oracle.sql.TIMESTAMP) value).timestampValue(); // java.sql.Timestamp
					} catch (Exception e) {
						value = null;
					}
				}
				cleanRow.put(entry.getKey(), value);
			}
			result.add(cleanRow);
		}
		return result;

	}
}
