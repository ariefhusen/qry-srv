package com.adidata.mb.dao.esamsat;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.adidata.mb.entities.MbEsamsatPaymentCode;

public interface EsamsatPaymentCodeDao {
	Integer insertPaymentCode(MbEsamsatPaymentCode paymentCode);

	Integer updatePaymentCode(MbEsamsatPaymentCode paymentCode);

	MbEsamsatPaymentCode getPaymentCodeById(@Param("id") String id);

	MbEsamsatPaymentCode getPaymentCodeByKodeBayar(@Param("kodeBayar") String kodeBayar);

	MbEsamsatPaymentCode getPaymentCodeByInquiryId(@Param("inquiryId") String inquiryId);

	List<MbEsamsatPaymentCode> getPaymentCodesByUserId(@Param("userId") String userId);
}
