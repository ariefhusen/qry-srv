package com.adidata.mb.entities;

import java.math.BigDecimal;
import java.util.Date;

public class MbMultiSofEscrowTransaction extends MbTask {
	private static final long serialVersionUID = -730725703292957861L;
	private String refNo;
	private String fromAccountNo;
	private String toAccountNo;
	private String toNameOwner;
	private String toCurrencyCode;
	private BigDecimal amount;
	private String description;
	private Date dateTransfer;
	private Byte statusConfirm;
	private String responseCode;
	// maybe needed
	private String retrievalRefNo;
	private String toEmail;
	 
	 
	public String getToEmail() {
		return toEmail;
	}
	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}
	public String getRetrievalRefNo() {
		return retrievalRefNo;
	}
	public void setRetrievalRefNo(String retrievalRefNo) {
		this.retrievalRefNo = retrievalRefNo;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public String getFromAccountNo() {
		return fromAccountNo;
	}
	public void setFromAccountNo(String fromAccountNo) {
		this.fromAccountNo = fromAccountNo;
	}
	public String getToAccountNo() {
		return toAccountNo;
	}
	public void setToAccountNo(String toAccountNo) {
		this.toAccountNo = toAccountNo;
	}
	public String getToNameOwner() {
		return toNameOwner;
	}
	public void setToNameOwner(String toNameOwner) {
		this.toNameOwner = toNameOwner;
	}
	public String getToCurrencyCode() {
		return toCurrencyCode;
	}
	public void setToCurrencyCode(String toCurrencyCode) {
		this.toCurrencyCode = toCurrencyCode;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Date getDateTransfer() {
		return dateTransfer;
	}
	public void setDateTransfer(Date dateTransfer) {
		this.dateTransfer = dateTransfer;
	}
	public Byte getStatusConfirm() {
		return statusConfirm;
	}
	public void setStatusConfirm(Byte statusConfirm) {
		this.statusConfirm = statusConfirm;
	}
	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
}
