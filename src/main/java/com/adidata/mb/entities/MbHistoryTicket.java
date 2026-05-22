package com.adidata.mb.entities;

import java.util.Date;

public class MbHistoryTicket extends EntityObject{
	
	private Long historyId;
	private String hpNo;
	private String refNo;
	private String transactionType;
	private String titleEn;
	private String titleIn;
	private String messageEn;
	private String messageIn;
	private Date created;
	private String parent;
	private String keyword;
	
	public Long getHistoryId() {
		return historyId;
	}
	public void setHistoryId(Long historyId) {
		this.historyId = historyId;
	}
	public String getHpNo() {
		return hpNo;
	}
	public void setHpNo(String hpNo) {
		this.hpNo = hpNo;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public String getTransactionType() {
		return transactionType;
	}
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	public String getMessageEn() {
		return messageEn;
	}
	public void setMessageEn(String messageEn) {
		this.messageEn = messageEn;
	}
	public String getMessageIn() {
		return messageIn;
	}
	public void setMessageIn(String messageIn) {
		this.messageIn = messageIn;
	}
	public Date getCreated() {
		return created;
	}
	public void setCreated(Date created) {
		this.created = created;
	}
	public String getTitleEn() {
		return titleEn;
	}
	public void setTitleEn(String titleEn) {
		this.titleEn = titleEn;
	}
	public String getTitleIn() {
		return titleIn;
	}
	public void setTitleIn(String titleIn) {
		this.titleIn = titleIn;
	}
	public String getParent() {
		return parent;
	}
	public void setParent(String parent) {
		this.parent = parent;
	}
	public String getKeyword() {
		return keyword;
	}
	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}
	
	
}
