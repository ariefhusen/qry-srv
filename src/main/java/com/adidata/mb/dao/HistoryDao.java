package com.adidata.mb.dao;

import java.util.List;

import com.adidata.mb.entities.MBHistory;

public interface HistoryDao {
	public Long generateHistoryId();
	
	public List<MBHistory> getHistoryList(String userId);
	
	public int saveHistory (MBHistory mbhistory);
	
	public MBHistory getHistoryByRefNo(String refNo);
	
	public Integer updateStatusHistory(MBHistory mbHistory);
	
}
