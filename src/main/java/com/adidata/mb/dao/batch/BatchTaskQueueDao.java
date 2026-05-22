package com.adidata.mb.dao.batch;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.adidata.mb.entities.MbTaskQueue;

public interface BatchTaskQueueDao {

	public int markAsProcessingByType(@Param("transactionTypeList") List<String> transactionTypeList, @Param("maxRetry") int maxRetry);
	public List<MbTaskQueue> retrieveByType(@Param("transactionTypeList") List<String> transactionTypeList);
	public void markAsDone(MbTaskQueue queue);
	public int removeToday(@Param("taskId") long taskId, @Param("dateTrx") Date dateTrx);

	public int countActive(long taskId);

	public int markMultiSofAsProcessingByType(@Param("transactionType") String transactionType, int maxRetry);
	public List<MbTaskQueue> retrieveMultiSofByType(@Param("transactionType") String transactionType);
	public List<MbTaskQueue> retrieveMultiSofChildrenByParent(@Param("parentRefNo") String parentRefNo, @Param("maxRetry") int maxRetry, @Param("counter") int counter, @Param("dateTrx") Date dateTrx);
}
