package com.adidata.mb.entities;

import java.util.List;

public class MbMultiSofTransaction extends MbTransfer {

	private static final long serialVersionUID = -4747882655089324717L;

	private String refNo;
	private String refRefNo;
	private String refTransactionType;
	private List<MbTransfer> transferList; 
	
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public String getRefRefNo() {
		return refRefNo;
	}
	public void setRefRefNo(String refRefNo) {
		this.refRefNo = refRefNo;
	}
	public String getRefTransactionType() {
		return refTransactionType;
	}
	public void setRefTransactionType(String refTaskType) {
		this.refTransactionType = refTaskType;
	}
	public List<MbTransfer> getTransferList() {
		return transferList;
	}
	public void setTransferList(List<MbTransfer> transferList) {
		this.transferList = transferList;
	}
}
