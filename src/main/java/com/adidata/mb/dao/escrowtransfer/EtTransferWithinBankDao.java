package com.adidata.mb.dao.escrowtransfer;

import com.adidata.mb.entities.MbTransferWithinBank;

public interface EtTransferWithinBankDao {
	void insertTransfer(MbTransferWithinBank transferWithinBank);
	//Added by Ibnu on 20191104
	void insertTransferTemp(MbTransferWithinBank transferWithinBank);

	public void updateTransfer(MbTransferWithinBank transferWithinBank);
	public MbTransferWithinBank getInquiryTransfer(String userId, String refNo);

}
