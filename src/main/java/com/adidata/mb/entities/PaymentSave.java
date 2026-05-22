package com.adidata.mb.entities;

import java.util.Date;

public class PaymentSave extends EntityObject {

	private static final long serialVersionUID = 5613866166002186068L;

	private MbUserInformation user;
	private Payee payee;
	private String custNo;
	private String areaCode;
	private String custName;
	private String alias;
	private Date dateLastModified;
	
	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public String getAreaCode()
	{
		return areaCode;
	}

	public void setAreaCode( String areaCode )
	{
		this.areaCode = areaCode;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getCustName() {
		return custName;
	}

	public void setPayee(Payee payee) {
		this.payee = payee;
	}

	public Payee getPayee() {
		return payee;
	}

	public MbUserInformation getUser() {
		return user;
	}

	public void setUser(MbUserInformation user) {
		this.user = user;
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
}
