package com.adidata.mb.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

public interface GenericMapper {
	int insertRecord(@Param("table") String table, @Param("data") Map<String, Object> data);

	List<Map<String, Object>> selectRecords(@Param("table") String table, @Param("where") Map<String, Object> where);

	int updateRecord(@Param("table") String table, @Param("data") Map<String, Object> data,
			@Param("where") Map<String, Object> where);

	int deleteRecord(@Param("table") String table, @Param("where") Map<String, Object> where);

	List<Map<String, Object>> customSql(@Param("sql") String sql);
}
