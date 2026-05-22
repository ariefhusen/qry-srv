package com.adidata.mb.dao;

import com.adidata.mb.entities.MbTransactionType;

public interface TransactionTypeDao{
    public MbTransactionType getTransactionDetailByType(String trxType);
}
