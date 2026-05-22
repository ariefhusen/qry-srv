package com.adidata.mb.entities;

import java.util.Date;

import com.adidata.mb.entities.EntityObject;
import com.adidata.mb.entities.MbUserInformation;
import com.adidata.mb.entities.Payee;

public class PurchaseSave extends EntityObject {

	private static final long serialVersionUID = 2774330989288775032L;

	private MbUserInformation user;
	private Payee payee;
	private String custNo;
	private String alias;
	private Date dateLastModified;
	
	public MbUserInformation getUser() {
		return user;
	}
	public void setUser(MbUserInformation user) {
		this.user = user;
	}
	public Payee getPayee() {
		return payee;
	}
	public void setPayee(Payee payee) {
		this.payee = payee;
	}
	public String getCustNo() {
		return custNo;
	}
	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}
	public String getAlias() {
		return alias;
	}
	public void setAlias(String alias) {
		this.alias = alias;
	}
	public Date getDateLastModified() {
		return dateLastModified;
	}
	public void setDateLastModified(Date dateLastModified) {
		this.dateLastModified = dateLastModified;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
