package com.adidata.mb.entities;

import java.math.BigDecimal;
import java.util.Date;

public class MbMultiSofEscrowPayment extends MbTask {
	private static final long serialVersionUID = -730725703292957861L;
	private String refNo;
	private String fromAccountNo;
	private String toAccountNo;
	private String toNameOwner;
	private BigDecimal billAmount;
	private BigDecimal totalPayment;
	private Byte statusConfirm;
	private String responseCode;
	private BigDecimal adminFee;
	private String RetrievalRefNo;

	private Payee payee;
	private MbAccountInformation account;
	private PayeeProduct payeeProduct;
	private String customerNo;
	private String customerName;
	private BigDecimal nominal;
	private String serialNo;
	private String tarifDaya;
	private String noMeter;
	private BigDecimal kwh;
	private String token;
	private String transactionId;
	private String billRefNo;
	private int paymentType;
	private Date datePayment;

	private boolean saveToPurchaseList;
	private String alias;
	private String metadata;
	
	private String accessToken;

	/**
	 * Added by Patrick
	 * 2023/07/12
	 * For scheduled payment
	 */
	private String toCurrencyCode;
	private String description;
	private Bank toBank;
	private BigDecimal amount;
	private String referenceNo;
	private String tahun;
	private String npop;
	private String nop;
	private String jumlahBulan;
	private String ntb;
	private String serviceCode;
	private String lang;
	
	
	public String getAccessToken() {
		return accessToken;
	}
	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}
	public String getRefNo() {
		return refNo;
	}
	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}
	public String getFromAccountNo() {
		return fromAccountNo;
	}
	public void setFromAccountNo(String fromAccountNo) {
		this.fromAccountNo = fromAccountNo;
	}
	public String getToAccountNo() {
		return toAccountNo;
	}
	public void setToAccountNo(String toAccountNo) {
		this.toAccountNo = toAccountNo;
	}
	public String getToNameOwner() {
		return toNameOwner;
	}
	public void setToNameOwner(String toNameOwner) {
		this.toNameOwner = toNameOwner;
	}
	public BigDecimal getBillAmount() {
		return billAmount;
	}
	public void setBillAmount(BigDecimal billAmount) {
		this.billAmount = billAmount;
	}
	public BigDecimal getTotalPayment() {
		return totalPayment;
	}
	public void setTotalPayment(BigDecimal totalPayment) {
		this.totalPayment = totalPayment;
	}
	public Byte getStatusConfirm() {
		return statusConfirm;
	}
	public void setStatusConfirm(Byte statusConfirm) {
		this.statusConfirm = statusConfirm;
	}
	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	public BigDecimal getAdminFee() {
		return adminFee;
	}
	public void setAdminFee(BigDecimal adminFee) {
		this.adminFee = adminFee;
	}
	public String getRetrievalRefNo() {
		return RetrievalRefNo;
	}
	public void setRetrievalRefNo(String retrievalRefNo) {
		RetrievalRefNo = retrievalRefNo;
	}
	public Payee getPayee() {
		return payee;
	}
	public void setPayee(Payee payee) {
		this.payee = payee;
	}
	public MbAccountInformation getAccount() {
		return account;
	}
	public void setAccount(MbAccountInformation account) {
		this.account = account;
	}
	public PayeeProduct getPayeeProduct() {
		return payeeProduct;
	}
	public void setPayeeProduct(PayeeProduct payeeProduct) {
		this.payeeProduct = payeeProduct;
	}
	public String getCustomerNo() {
		return customerNo;
	}
	public void setCustomerNo(String customerNo) {
		this.customerNo = customerNo;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public BigDecimal getNominal() {
		return nominal;
	}
	public void setNominal(BigDecimal nominal) {
		this.nominal = nominal;
	}
	public String getSerialNo() {
		return serialNo;
	}
	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}
	public String getTarifDaya() {
		return tarifDaya;
	}
	public void setTarifDaya(String tarifDaya) {
		this.tarifDaya = tarifDaya;
	}
	public String getNoMeter() {
		return noMeter;
	}
	public void setNoMeter(String noMeter) {
		this.noMeter = noMeter;
	}
	public BigDecimal getKwh() {
		return kwh;
	}
	public void setKwh(BigDecimal kwh) {
		this.kwh = kwh;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public String getBillRefNo() {
		return billRefNo;
	}
	public void setBillRefNo(String billRefNo) {
		this.billRefNo = billRefNo;
	}
	public int getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(int paymentType) {
		this.paymentType = paymentType;
	}
	public Date getDatePayment() {
		return datePayment;
	}
	public void setDatePayment(Date datePayment) {
		this.datePayment = datePayment;
	}
	public boolean isSaveToPurchaseList() {
		return saveToPurchaseList;
	}
	public void setSaveToPurchaseList(boolean saveToPurchaseList) {
		this.saveToPurchaseList = saveToPurchaseList;
	}
	public String getAlias() {
		return alias;
	}
	public void setAlias(String alias) {
		this.alias = alias;
	}
	public String getMetadata() {
		return metadata;
	}
	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}
	public String getToCurrencyCode() {
		return toCurrencyCode;
	}
	public void setToCurrencyCode(String toCurrencyCode) {
		this.toCurrencyCode = toCurrencyCode;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Bank getToBank() {
		return toBank;
	}
	public void setToBank(Bank toBank) {
		this.toBank = toBank;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getReferenceNo() {
		return referenceNo;
	}
	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}

	public String getJumlahBulan() {
		return jumlahBulan;
	}
	public void setJumlahBulan(String jumlahBulan) {
		this.jumlahBulan = jumlahBulan;
	}
	public String getTahun() {
		return tahun;
	}
	public void setTahun(String tahun) {
		this.tahun = tahun;
	}
	public String getNpop() {
		return npop;
	}
	public void setNpop(String npop) {
		this.npop = npop;
	}
	public String getNop() {
		return nop;
	}
	public void setNop(String nop) {
		this.nop = nop;
	}
	public String getNtb() {
		return ntb;
	}
	public void setNtb(String ntb) {
		this.ntb = ntb;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public String getLang() {
		return lang;
	}
	public void setLang(String lang) {
		this.lang = lang;
	}
	@Override
	public String toString() {
		return "MbMultiSofEscrowPayment [refNo=" + refNo + ", fromAccountNo=" + fromAccountNo + ", toAccountNo="
				+ toAccountNo + ", toNameOwner=" + toNameOwner + ", billAmount=" + billAmount + ", totalPayment="
				+ totalPayment + ", statusConfirm=" + statusConfirm + ", responseCode=" + responseCode + ", adminFee="
				+ adminFee + ", RetrievalRefNo=" + RetrievalRefNo + ", payee=" + payee + ", account=" + account
				+ ", payeeProduct=" + payeeProduct + ", customerNo=" + customerNo + ", customerName=" + customerName
				+ ", nominal=" + nominal + ", serialNo=" + serialNo + ", tarifDaya=" + tarifDaya + ", noMeter="
				+ noMeter + ", kwh=" + kwh + ", token=" + token + ", transactionId=" + transactionId + ", billRefNo="
				+ billRefNo + ", paymentType=" + paymentType + ", datePayment=" + datePayment + ", saveToPurchaseList="
				+ saveToPurchaseList + ", alias=" + alias + ", metadata=" + metadata + ", accessToken=" + accessToken
				+ ", toCurrencyCode=" + toCurrencyCode + ", description=" + description + ", toBank=" + toBank
				+ ", amount=" + amount + ", referenceNo=" + referenceNo + ", tahun=" + tahun + ", npop=" + npop
				+ ", nop=" + nop + ", jumlahBulan=" + jumlahBulan + ", ntb=" + ntb + ", serviceCode=" + serviceCode
				+ ", lang=" + lang + "]";
	}
}
