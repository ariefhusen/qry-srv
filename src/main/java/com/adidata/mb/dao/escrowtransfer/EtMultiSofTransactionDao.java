package com.adidata.mb.dao.escrowtransfer;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.adidata.mb.entities.MbMultiSofTransaction;

public interface EtMultiSofTransactionDao {

	public void create(MbMultiSofTransaction mst);
	public List<MbMultiSofTransaction> getByRefNoAndActivityType(
			@Param("refNo") String refNo,
			@Param("userId") String userId,
			@Param("activityType") String activityType);
}
