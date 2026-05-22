package com.adidata.mb.dao.payment;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.adidata.mb.dao.ExecutionDao;
import com.adidata.mb.entities.MbMultiSofEscrowPayment;
import com.adidata.mb.entities.MbMultiSofTransaction;

public interface PaymentMultiSofTransactionDao extends ExecutionDao{

	public Integer create(MbMultiSofTransaction mst);

	public List<MbMultiSofTransaction> getByRefNoAndActivityType(
			@Param("refNo") String refNo,
			@Param("userId") String userId,
			@Param("activityType") String activityType);

	public MbMultiSofTransaction getWithinBankByRefNoAndActivityType(
			@Param("refNo") String refNo,
			@Param("userId") String userId,
			@Param("activityType") String activityType);

	// --- trx

	public Integer createTransaction(MbMultiSofEscrowPayment mset);

	public MbMultiSofEscrowPayment getTransaction(@Param("refNo") String refNo);

	public Integer updateTransaction(MbMultiSofEscrowPayment mset);

	public Integer createTransactionTemp(MbMultiSofEscrowPayment mset);

	public Integer createTransactionTask(MbMultiSofEscrowPayment mset);

	public MbMultiSofEscrowPayment getTransactionTemp(@Param("refNo") String refNo);

	public Integer checkExistingTransaction(@Param("refNo") String refNo);

	public MbMultiSofEscrowPayment getPaymentRePrint(@Param("ntb") String ntb, @Param("userId") String userId, @Param("customerNo") String customerNo );
	
	public Integer updateReprintKey(MbMultiSofEscrowPayment mset );

	public List<MbMultiSofTransaction> getByRefNo(@Param("refNo")String refNo, @Param("userId")String userId);

	public Integer checkIsMultiSof(@Param("refNo") String refNo, @Param("userId") String userId );
	
	public Integer checkIsMultiSofSch(@Param("refNo") String refNo, @Param("userId") String userId );
	
	public Integer updateTaskPaymentAmount(MbMultiSofEscrowPayment payment);
	
	public List<MbMultiSofTransaction> getBatchUserMultiSofTrxByRefNo(@Param("refNo")String refNo, @Param("userId")String userId);
}
