package com.adidata.mb.dao.transfer;

import com.adidata.mb.dao.ExecutionDao;
import com.adidata.mb.entities.MbTransferWithinBank;

public interface TransferWithinBankDao extends ExecutionDao {
	
	public void insertTransfer(MbTransferWithinBank transferWithinBank);
	
	public Integer updateTransfer(MbTransferWithinBank transferWithinBank);
	
	public MbTransferWithinBank getInquiryTransfer(String userId, String refNo);
	
	public Integer insertTask(MbTransferWithinBank transferWithinBank);
	
	public MbTransferWithinBank getTask(long taskId);
	
	public String getSumAmountTodayTransfer(String userId);
	
	public String getSuccessTransaction(String refNo); 
	
	//Added by Ibnu on 20191104
	public Integer insertTransferTemp(MbTransferWithinBank transferWithinBank);
	public MbTransferWithinBank getInquiryTransferTemp(String userId, String refNo);
}
