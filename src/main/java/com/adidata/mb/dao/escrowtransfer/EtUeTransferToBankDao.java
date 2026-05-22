package com.adidata.mb.dao.escrowtransfer;

import com.adidata.mb.dao.ExecutionDao;
import com.adidata.mb.entities.MbUeTransferToBank;

public interface EtUeTransferToBankDao extends ExecutionDao {
	void insertTransferUeToBank(MbUeTransferToBank transferUe);
	void insertTransferUeToBankTemp(MbUeTransferToBank transferUe);
	void updateECSDataForUETransfer(MbUeTransferToBank transferUe);
	void updateECSDataForUETransferTemp(MbUeTransferToBank transferUe);

	MbUeTransferToBank getInquiryTransferUeToBank(String userId, String refNo);
	void updateTransferUeToBank(MbUeTransferToBank transferUe);
}
