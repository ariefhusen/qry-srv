package com.adidata.mb.dao.purchase;

import com.adidata.mb.entities.MbPurchase;
import com.adidata.mb.entities.MbPurchaseCancellation;

public interface PurchaseCancellationDao {
    public Integer insertTransaction(MbPurchase purch);
    public Integer insertTransactionEscrow(MbPurchase purch);
    public Integer updateTransaction(MbPurchase purch);
    public Integer updateTransactionEscrow(MbPurchase purch);
    public MbPurchaseCancellation getEscrowTransaction(String refNo, String userId);
    public MbPurchaseCancellation getTransaction(String refNo, String userId);
    public MbPurchaseCancellation getEscrowTransactionByRefRefNo(String refRefNo, String userId);
    public MbPurchaseCancellation getTransactionByRefRefNo(String refRefNo, String userId);
    public int countEscrowTransactionByRefRefNo(String refRefNo, String userId);
    public int countTransactionByRefRefNo(String refRefNo, String userId);
}
