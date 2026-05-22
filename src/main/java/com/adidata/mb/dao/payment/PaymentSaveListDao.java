package com.adidata.mb.dao.payment;

import java.util.List;

import com.adidata.mb.entities.PaymentSave;

public interface PaymentSaveListDao {

    public List<PaymentSave> getPaymentSaveList(String userId);

    public List<PaymentSave> getPaymentSaveListByType(String userId, String type);

    public Integer getByUserIdAndCustNo(String userId, String custNo);

    public Integer updatePaymentSaveList(PaymentSave paymentSave);

    public Integer editPaymentSaveList(PaymentSave paymentSave);

    public Integer insertPaymentSaveList(PaymentSave paymentSave);

    public Integer deletePaymentSaveList(String userId, String custNo);

    public Integer deleteAllPaymentSaveList(String userId);

}
