package com.adidata.mb.dao;

import java.util.List;

import com.adidata.mb.entities.MbAccountInformation;

public interface MbAccountInformationDao {

	public Integer insertAccountInformation(MbAccountInformation accountInformation);
	
	public Integer updateAccountInformation(MbAccountInformation accountInformation);
	
	public List<MbAccountInformation> getAccountInformation(String userId);
	
	public List<MbAccountInformation> getAllAccountInformation(String userId);
	
	public int getTotalByUserIdAndAccountNo(String userId, String accountNo);
	
	public MbAccountInformation getByUserIdAndAccountNo(String userId, String accountNo);
	
	public MbAccountInformation getAccProductByUserIdAndAccNo(String userId, String accountNo);
	
	public List<MbAccountInformation> getByUserIdAndCurrencyCode(
			String userId, String currencyCode);
	
	public Integer deleteAccount(String userId, String accountNo);
	
}
