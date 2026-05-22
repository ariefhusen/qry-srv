package com.adidata.mb.dao.transfer;

import com.adidata.mb.dao.ExecutionDao;
import com.adidata.mb.entities.MbUeTransferToBank;

public interface UeTransferToBankDao extends ExecutionDao {
	
	public void insertTransfer(MbUeTransferToBank transferUe);
	
	public void updateTransfer(MbUeTransferToBank transferUe);
	
	public MbUeTransferToBank getInquiryTransfer(String userId, String refNo);
	
	public Integer insertTask(MbUeTransferToBank transferUe);
	
	public MbUeTransferToBank getTask(long taskId);
	
	public String getSumAmountTodayTransfer(String userId);
	
	public String getSuccessTransaction(String refNo); 
	
	//Added by Ibnu on 20191104
	public void insertTransferTemp(MbUeTransferToBank transferUe);
	public MbUeTransferToBank getInquiryTransferTemp(String userId, String refNo);

	// Added by Patrick on 20230711 (July)
	public void updateECSDataForUETransfer(MbUeTransferToBank transferUe);

	public void updateECSDataForUETransferTemp(MbUeTransferToBank transferUe);

	public void updateECSDataForTask(MbUeTransferToBank transferUe);

	public Integer updateTaskTransferAmount(MbUeTransferToBank transferUe);
}
