package com.adidata.mb.entities;

public interface IfTransfer {

	void setAccount(MbAccountInformation account);
	MbAccountInformation getAccount();
	
	void setToAccountNo(String toAccountNo);
	String getToAccountNo();

}