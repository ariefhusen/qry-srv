package com.adidata.mb.entities;

import java.math.BigDecimal;
import java.util.Date;

public class MbMultiSofEscrowPurchase  extends MbPurchase {
	private static final long serialVersionUID = -730725703292957861L;
	private String refNo;
	private String fromAccountNo;
	private String toAccountNo;
	private String toNameOwner;
	private String toCurrencyCode;
	private BigDecimal amount;
	private String description;
	private Date dateTransfer;
	private byte statusConfirm;
	private String responseCode;
	private Long toBankId;
	private String referenceNo;
	private BigDecimal adminFee;
	
	private Payee payee;
	private MbAccountInformation account;
	private PayeeProduct payeeProduct;
	private String customerNo;
	private String customerName;
	private BigDecimal nominal;
	private String serialNo;
	private String tarifDaya;
	private BigDecimal totalPayment;
	private String noMeter;
	private BigDecimal kwh;
	private String token;
	private String transactionId;
	private String billRefNo;
	private int purchaseType;
	private Date datePurchase;
	private String retrievalRefNo;
	private boolean saveToPurchaseList;
	private String alias;
	private String metadata;
	private String accessToken;

	//Tiket Kereta
    private String stasiunAsalName;
    private String stasiunAsalCode;
    private String stasiunTujuanName;
    private String stasiunTujuanCode;
    private Integer jumlahTiket;
	private String expired;
	private String[] qrString;
	private String[] qrExpireTime;
	
	private Integer countCkStatus;
	private String  refNoCkStatus;
	private String  responseCodeCkStatus;
	private String  metadataCkStatus;
	private String  lang;
	
	public String getAccessToken() {
		return accessToken;
	}
	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}
	public String getRetrievalRefNo() {
		return retrievalRefNo;
	}
	public void setRetrievalRefNo(String retrievalRefNo) {
		this.retrievalRefNo = retrievalRefNo;
	}
	public MbAccountInformation getAccount() {
		return account;
	}
	public void setAccount(MbAccountInformation account) {
		this.account = account;
	}
	public Payee getPayee() {
		return payee;
	}
	public void setPayee(Payee payee) {
		this.payee = payee;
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
	public BigDecimal getTotalPayment() {
		return totalPayment;
	}
	public void setTotalPayment(BigDecimal totalPayment) {
		this.totalPayment = totalPayment;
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
	public int getPurchaseType() {
		return purchaseType;
	}
	public void setPurchaseType(int purchaseType) {
		this.purchaseType = purchaseType;
	}
	public Date getDatePurchase() {
		return datePurchase;
	}
	public void setDatePurchase(Date datePurchase) {
		this.datePurchase = datePurchase;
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
	public String getToCurrencyCode() {
		return toCurrencyCode;
	}
	public void setToCurrencyCode(String toCurrencyCode) {
		this.toCurrencyCode = toCurrencyCode;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Date getDateTransfer() {
		return dateTransfer;
	}
	public void setDateTransfer(Date dateTransfer) {
		this.dateTransfer = dateTransfer;
	}
	public byte getStatusConfirm() {
		return statusConfirm;
	}
	public void setStatusConfirm(byte statusConfirm) {
		this.statusConfirm = statusConfirm;
	}
	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	public Long getToBankId() {
		return toBankId;
	}
	public void setToBankId(Long toBankId) {
		this.toBankId = toBankId;
	}
	public String getReferenceNo() {
		return referenceNo;
	}
	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}
	public BigDecimal getAdminFee() {
		return adminFee;
	}
	public void setAdminFee(BigDecimal adminFee) {
		this.adminFee = adminFee;
	}
	
	public String getStasiunAsalName() {
		return stasiunAsalName;
	}
	public void setStasiunAsalName(String stasiunAsalName) {
		this.stasiunAsalName = stasiunAsalName;
	}
	public String getStasiunAsalCode() {
		return stasiunAsalCode;
	}
	public void setStasiunAsalCode(String stasiunAsalCode) {
		this.stasiunAsalCode = stasiunAsalCode;
	}
	public String getStasiunTujuanName() {
		return stasiunTujuanName;
	}
	public void setStasiunTujuanName(String stasiunTujuanName) {
		this.stasiunTujuanName = stasiunTujuanName;
	}
	public String getStasiunTujuanCode() {
		return stasiunTujuanCode;
	}
	public void setStasiunTujuanCode(String stasiunTujuanCode) {
		this.stasiunTujuanCode = stasiunTujuanCode;
	}
	public Integer getJumlahTiket() {
		return jumlahTiket;
	}
	public void setJumlahTiket(Integer jumlahTiket) {
		this.jumlahTiket = jumlahTiket;
	}
	public String getExpired() {
		return expired;
	}
	public void setExpired(String expired) {
		this.expired = expired;
	}
	public String[] getQrString() {
		return qrString;
	}
	public void setQrString(String[] qrString) {
		this.qrString = qrString;
	}
	public String[] getQrExpireTime() {
		return qrExpireTime;
	}
	public void setQrExpireTime(String[] qrExpireTime) {
		this.qrExpireTime = qrExpireTime;
	}
	
	public String getRefNoCkStatus() {
		return refNoCkStatus;
	}
	public void setRefNoCkStatus(String refNoCkStatus) {
		this.refNoCkStatus = refNoCkStatus;
	}
	public String getResponseCodeCkStatus() {
		return responseCodeCkStatus;
	}
	public void setResponseCodeCkStatus(String responseCodeCkStatus) {
		this.responseCodeCkStatus = responseCodeCkStatus;
	}
	public String getMetadataCkStatus() {
		return metadataCkStatus;
	}
	public void setMetadataCkStatus(String metadataCkStatus) {
		this.metadataCkStatus = metadataCkStatus;
	}
	public Integer getCountCkStatus() {
		return countCkStatus;
	}
	public void setCountCkStatus(Integer countCkStatus) {
		this.countCkStatus = countCkStatus;
	}
	public String getLang() {
		return lang;
	}
	public void setLang(String lang) {
		this.lang = lang;
	}
}
	
	