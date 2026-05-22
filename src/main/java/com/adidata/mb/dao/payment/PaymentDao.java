package com.adidata.mb.dao.payment;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.adidata.mb.dao.ExecutionDao;
import com.adidata.mb.entities.MbMultiSofEscrowPayment;
import com.adidata.mb.entities.MbPayment;

public interface PaymentDao extends ExecutionDao {
	
	public Integer insertPayment (MbPayment payment);
	
	public Integer updatePayment(MbPayment payment);
	
	public Integer updateReprintKey(MbPayment payment);
	
	public String getBillData(@Param("refNo") String refNo);
	
	public List<MbPayment> getAccNo(@Param("payeeCode") String payeeCode, @Param("userId") String userId);
	
	public Integer updatePaymentTsamsat(MbPayment payment);
	
	public Integer dropTsamsat(MbPayment payment);
	
	public Integer insertTask (MbPayment payment);
	
	public MbPayment getTask (@Param("taskId") Long taskId);
	
	public String getSumAmountTodayPayment(@Param("userId") String userId);

	public String getMultisofSumAmountTodayPayment(@Param("userId") String userId);
	
	public String getSuccessTransaction(@Param("refNo") String refNo);
	
	public BigDecimal getTotalAmount(@Param("refNo") String refNo); 
	
	public MbPayment getInquiryPayment(@Param("refNo") String refNo, @Param("userId") String userId);
	
	public Integer updateCashBackPayment(@Param("refNo") String refNo, @Param("userId") String userId, @Param("cashback") BigDecimal cashback);
	
	public MbPayment getPayment(@Param("refNo") String refNo, @Param("userId") String userId); 
	
	public MbPayment getTsamsatPayment(@Param("customerNo") String customerNo, @Param("userId") String userId, @Param("payeeCode") String payeeCode); 
	
	public MbPayment getUpdateAroPayment(@Param("refNo") String refNo, @Param("userId")  String userId); 
	
	public MbPayment getPembatalanPayment(@Param("refNo") String refNo, @Param("userId") String userId);  
	
	public MbPayment getPaymentRePrint( @Param("ntb") String ntb,  @Param("userId") String userId, @Param("customerNo") String customerNo ); 
	
	public Integer updateMetadata(MbPayment mbPayment);
	
	public Integer insertPaymentTemp (MbPayment payment);
	
	public MbPayment getInquiryPaymentTemp(@Param("refNo")  String refNo, @Param("userId")  String userId);
	
	public Long getSuccessCount(@Param("userId") String userId, @Param("payeeCode") String payeeCode);
	
	public Long getMultisofSuccessCount(@Param("userId") String userId, @Param("payeeCode") String payeeCode);
	
	public Integer updateTaskMetadata(MbPayment payment);

	public Integer updateMultisofTaskMetadata(MbMultiSofEscrowPayment payment);

	public Map<String, Object> getSelectAggregatedPaymentToday(String userId, String payeeCode);
	
	/**
	 * From Batch service
	 * @param payment
	 * @return
	 */
	public Integer updateTaskPaymentAmount(MbPayment payment);
}
