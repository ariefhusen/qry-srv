package com.adidata.mb.dao.purchase;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.adidata.mb.entities.MbMultiSofEscrowPurchase;
import com.adidata.mb.entities.MbMultiSofTransaction;

public interface MultiSofTransactionDao {

	public Integer create(MbMultiSofTransaction mst);
	
	public List<MbMultiSofTransaction> getByRefNoAndActivityType(
			@Param("refNo") String refNo,
			@Param("userId") String userId,
			@Param("activityType") String activityType); //
	
	public MbMultiSofTransaction getWithinBankByRefNoAndActivityType(
			@Param("refNo") String refNo,
			@Param("userId") String userId,
			@Param("activityType") String activityType); //
	
	public List<MbMultiSofTransaction> getByRefNo(
			@Param("refNo") String refNo,
			@Param("userId") String userId); //
	// --- trx
	
	public Integer createTransaction(MbMultiSofEscrowPurchase mset); //
	
	public MbMultiSofEscrowPurchase getTransaction(@Param("refNo") String refNo); //
	
	
	public Integer updateTransaction(MbMultiSofEscrowPurchase mset); // 
	public Integer updateRRN(@Param("refNo") String refNo,@Param("userId") String userId,@Param("retrievalRefNo") String rrn); //
	
	
	public Integer createTransactionTemp(MbMultiSofEscrowPurchase mset); //
	public Integer createTransactionTask(MbMultiSofEscrowPurchase mset); //
	public MbMultiSofEscrowPurchase getTransactionTemp(@Param("refNo") String refNo); //
	
    public int checkExistingTransaction(@Param("refNo") String refNo); //
    
    public String getSumAmountTodayPurchaseMultiSof(String userId); //
	public Long getSuccessCount(String userId, String payeeCode); //

    public Integer updateCheckStatus(MbMultiSofEscrowPurchase mset); //
    public Integer updateTransactionStatus(MbMultiSofEscrowPurchase mset); // 
	public MbMultiSofEscrowPurchase getTransactionById(@Param("transactionId") String transactionId); //
	public Integer checkIsMultiSof(@Param("refNo") String refNo,@Param("userId") String userId); //
	public Integer checkIsMultiSofSch(@Param("refNo") String refNo,@Param("userId") String userId); //

	public List<MbMultiSofTransaction> getBatchUserMultiSofTrxByRefNo(@Param("refNo") String refNo,
			@Param("userId") String userId);
}
