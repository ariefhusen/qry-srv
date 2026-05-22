package com.adidata.mb.dao.purchase;

import java.util.List;

import com.adidata.mb.entities.PurchaseSave;

public interface PurchaseSaveListDao {

	public List<PurchaseSave> getPurchaseSaveList(String userId); //

	public List<PurchaseSave> getPurchaseSaveListByType(String userId, String type); //

	public int getByUserIdAndCustNo(String userId, String custNo); //

	public Integer updatePurchaseSaveList(PurchaseSave purchaseSave); //

	public Integer editPurchaseSaveList(PurchaseSave purchaseSave); //

	public Integer insertPurchaseSaveList(PurchaseSave purchaseSave); //

	public int deletePurchaseSaveList(String userId, String custNo);

	public int deleteAllPurchaseSaveList(String userId);

}
