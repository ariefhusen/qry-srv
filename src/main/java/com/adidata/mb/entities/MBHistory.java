package com.adidata.mb.entities;

import java.math.BigDecimal;
import java.util.Date;

import org.joda.time.DateTime;

import com.adidata.mb.entities.EntityObject;

public class MBHistory extends EntityObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8298028269173413178L;

	private Long historyId;
	private String userId;
	private String transactionType;
	private String refNo;
	private Date transactionDate;
	private BigDecimal amount;
	private String jsonData;
	
	private String hpNo;
	private String titleEn;
	private String titleIn;
	private String messageEn;
	private String messageIn;
	private Date created;
	private String keyword;
	private String parent;

	
	
	public String getHpNo() {
		return hpNo;
	}

	public void setHpNo(String hpNo) {
		this.hpNo = hpNo;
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

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	public Long getHistoryId() {
		return historyId;
	}

	public void setHistoryId(Long historyId) {
		this.historyId = historyId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public Date getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getJsonData() {
		return jsonData;
	}

	public void setJsonData(String jsonData) {
		this.jsonData = jsonData;
	}

	public String getParent() {
		return parent;
	}

	public void setParent(String parent) {
		this.parent = parent;
	}

	@Override
	public String toString() {
		return "MBHistory [historyId=" + historyId + ", userId=" + userId + ", transactionType=" + transactionType
				+ ", refNo=" + refNo + ", transactionDate=" + transactionDate + ", amount=" + amount + ", jsonData="
				+ jsonData + ", parent=" + parent + "]";
	}

}
