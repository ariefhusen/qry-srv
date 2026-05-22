package com.adidata.mb.dao.purchase;

import java.math.BigDecimal;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.adidata.mb.dao.ExecutionDao;
import com.adidata.mb.entities.MbPurchase;
import com.adidata.mb.entities.PayeeProduct;

public interface PurchaseDao extends ExecutionDao{
	
	public Integer insertPurchase(MbPurchase purchase);  
	
	public Integer updatePurchase(MbPurchase purchase);  
	
	public Integer updateCashBackPurchase(String refNo, String userId, BigDecimal cashback);
	
	public String selectPurchaseData(String refNo);

	public String getSumAmountTodayPurchasePulsa(String userId, String purchasePulsaType); 
	
	public String getSumAmountTodayPurchaseExcludePulsa(String userId, String purchasePulsaType);
	
	public String getSuccessTransaction(String refNo);  
	public String getSuccessTransactionMultiSof(String refNo); 
	
	
	public MbPurchase  getPurchase(String refNo, String userId);  
	public MbPurchase getPurchaseTemp(String refNo, String userId); 
	
	public BigDecimal getTotalAmount(String refNo); 
	
	public Integer deletePayeeProduct(@Param("payeeCode")String payeeCOde);
	public Integer insertPayeeProduct(PayeeProduct payeeProduct);
	
	public Integer insertTask(MbPurchase purchase); 
	
	public MbPurchase getTask(long taskId); 
	
	public Integer insertPurchaseTemp (MbPurchase purchase); 
	
	public MbPurchase getInquiryPurchaseTemp(String refNo, String userId); 

	public Integer updateMetadata(MbPurchase mp); 

	public Long getSuccessCount(String userId, String payeeCode); 

	public String getSumAmountTodayPurchase(String userId); 
	
	public Integer updateTransactionStatus(MbPurchase purchase); 
	
	public MbPurchase getPurchaseByTransactionId(@Param("transactionId")String transactionId);  
	
	public Integer updateCheckStatus(MbPurchase purchase);
	
	public Map<String, Object> getSelectAggregatedPurchaseToday(String userId,String payeeCode);  
	public String getCheckSuccessTransactionByRefNo(String userId,String refNo); 
	
	/*
	 * From Batch Service (START)
	 */
	public Integer updateTaskPaymentAmount(MbPurchase payment);
	/*
	 * From Batch Service (END)
	 */
}
