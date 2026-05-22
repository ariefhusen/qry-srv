package com.adidata.mb.entities;

import java.util.Date;

public class MbTransfer extends MbTransaction implements IfTransfer {

	private static final long serialVersionUID = 4668202228559336940L;
	private String toAccountNo;
	private String toNameOwner;
	private Currency toCurrency;
	private Date dateTransfer;

	// additional fields used on ui
	private boolean saveToTransferList;
	private String alias;
	private String transactionType;
	
	// maybe needed
	private String retrievalRefNo;
	//-> 20221201 add destination email
    private String toEmail;
	
	public MbTransfer() {
		super();
	}

	@Override
	public String getToAccountNo() {
		return toAccountNo;
	}

	@Override
	public void setToAccountNo(String toAccountNo) {
		this.toAccountNo = toAccountNo;
	}

	public String getToNameOwner() {
		return toNameOwner;
	}

	public void setToNameOwner(String toNameOwner) {
		this.toNameOwner = toNameOwner;
	}

	public Currency getToCurrency() {
		return toCurrency;
	}

	public void setToCurrency(Currency toCurrency) {
		this.toCurrency = toCurrency;
	}

	public Date getDateTransfer() {
		return dateTransfer;
	}

	public void setDateTransfer(Date dateTransfer) {
		this.dateTransfer = dateTransfer;
	}

	public boolean isSaveToTransferList() {
		return saveToTransferList;
	}

	public void setSaveToTransferList(boolean saveToTransferList) {
		this.saveToTransferList = saveToTransferList;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getRetrievalRefNo() {
		return retrievalRefNo;
	}

	public void setRetrievalRefNo(String retrievalRefNo) {
		this.retrievalRefNo = retrievalRefNo;
	}
	
	public String getToEmail() {
		return toEmail;
	}

	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}
}
