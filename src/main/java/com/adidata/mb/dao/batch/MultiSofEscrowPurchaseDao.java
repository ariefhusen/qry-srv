package com.adidata.mb.dao.batch;
import com.adidata.mb.dao.ExecutionDao;
import com.adidata.mb.entities.MbMultiSofEscrowPurchase;

public interface MultiSofEscrowPurchaseDao extends ExecutionDao  {

	public int insertPurchase(MbMultiSofEscrowPurchase payment);
	
	public int updatePurchase(MbMultiSofEscrowPurchase payment);
	
	public int insertTask(MbMultiSofEscrowPurchase payment);
	
	//Added by Ibnu on 20191104
	public int insertPurchaseTemp(MbMultiSofEscrowPurchase payment);
	
	public String getPayeeCodeByTaskId(String taskId);
	
	public int updateTaskPaymentAmount(MbMultiSofEscrowPurchase payment);
	
}
