package com.adidata.mb.dao.esamsat;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.adidata.mb.entities.MbEsamsatInquiry;

public interface EsamsatInquiryDao {
	Integer insertInquiry(MbEsamsatInquiry inquiry);

	Integer updateInquiry(MbEsamsatInquiry inquiry);

	MbEsamsatInquiry getInquiryById(@Param("id") String id);

	MbEsamsatInquiry getInquiryByIdAndUserId(@Param("id") String id, @Param("userId") String userId);

	List<MbEsamsatInquiry> getInquiryByUserId(@Param("userId") String userId);
}
