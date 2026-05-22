package com.adidata.mb.entities;

import java.math.BigDecimal;
import java.util.Date;

import com.adidata.mb.entities.MbAccountInformation;
import com.adidata.mb.entities.MbTransaction;
import com.adidata.mb.entities.Payee;
import com.adidata.mb.entities.PayeeProduct;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MbPurchase extends MbTransaction {
	
	private static final long serialVersionUID = 2609863324417255857L;
	private Payee payee;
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
	private String pinPassword;
	private String kodeVoucher;
	private String persyaratan;
	private String penukaran;
	private boolean saveToPurchaseList;
	private String alias;
	private String metadata;
	private String description;
	private String billData;
	private String billNo;
	private String serial;
	private BigDecimal cashback;

	private String productName;
	private String productDetail;
	private String expired;
	private String custId;
	private BigDecimal sofAmount;
	private String expiryTime;
	
	
	private String jmlKwh;
	private String referenceNumber;
	private Double materai;
	private String daya;
	private String currency;
	private Double totalAmount;
	private String tokenCode;
	private Double ppj;
	private Double ppn;
	private Double angsuran;
	private String info;

	// maybe needed
	private String toEmail;
	private String accessToken;
	// multi sof
	private MbAccountInformation toAccount;
	
	//Tiket Kereta
    private String stasiunAsalName;
    private String stasiunAsalCode;
    private String stasiunTujuanName;
    private String stasiunTujuanCode;
    private Integer jumlahTiket;
	private String[] qrString;
	private String[] qrExpireTime;
	
	private Integer countCkStatus;
	private String  refNoCkStatus;
	private String  responseCodeCkStatus;
	private String  metadataCkStatus;
	
	private String  lang;
	
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getProductDetail() {
		return productDetail;
	}
	public void setProductDetail(String productDetail) {
		this.productDetail = productDetail;
	}
	public String getExpired() {
		return expired;
	}
	public void setExpired(String expired) {
		this.expired = expired;
	}
	public String getCustId() {
		return custId;
	}
	public void setCustId(String custId) {
		this.custId = custId;
	}
	public String getBillNo() {
		return billNo;
	}
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	public String getSerial() {
		return serial;
	}
	public void setSerial(String serial) {
		this.serial = serial;
	}
	public String getBillData() {
		return billData;
	}
	public void setBillData(String billData) {
		this.billData = billData;
	}
	public String getKodeVoucher() {
		return kodeVoucher;
	}
	public void setKodeVoucher(String kodeVoucher) {
		this.kodeVoucher = kodeVoucher;
	}
	public String getPersyaratan() {
		return persyaratan;
	}
	public void setPersyaratan(String persyaratan) {
		this.persyaratan = persyaratan;
	}
	public String getPenukaran() {
		return penukaran;
	}
	public void setPenukaran(String penukaran) {
		this.penukaran = penukaran;
	}
	public MbAccountInformation getToAccount() {
		return toAccount;
	}
	public void setToAccount(MbAccountInformation toAccount) {
		this.toAccount = toAccount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Payee getPayee() {
		return payee;
	}
	
	public String getAccessToken() {
		return accessToken;
	}
	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}
	public String getToEmail() {
		return toEmail;
	}
	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}
	public String getRetrievalRefNo() {
		return retrievalRefNo;
	}
	public void setRetrievalRefNo(String retrievalRefNo) {
		this.retrievalRefNo = retrievalRefNo;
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
	public String getCustomerNo() {
		return customerNo;
	}
	public void setCustomerNo(String customerNo) {
		this.customerNo = customerNo;
	}
	public String getCustomerName()
	{
		return customerName;
	}
	public void setCustomerName( String customerName )
	{
		this.customerName = customerName;
	}
	public BigDecimal getNominal() {
		return nominal;
	}
	public void setNominal(BigDecimal nominal) {
		this.nominal = nominal;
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
	public BigDecimal getKwh() {
		return kwh;
	}
	public void setKwh(BigDecimal kwh) {
		this.kwh = kwh;
	}
	public String getSerialNo() {
		return serialNo;
	}
	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getMetadata() {
		return metadata;
	}
	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}
	public String getPinPassword() {
		return pinPassword;
	}
	public void setPinPassword(String pinPassword) {
		this.pinPassword = pinPassword;
	}
	public BigDecimal getCashback() {
		return cashback;
	}
	public void setCashback(BigDecimal cashback) {
		this.cashback = cashback;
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
	public BigDecimal getSofAmount() {
		return sofAmount;
	}
	public void setSofAmount(BigDecimal sofAmount) {
		this.sofAmount = sofAmount;
	}
	public String getJmlKwh() {
		return jmlKwh;
	}
	public void setJmlKwh(String jmlKwh) {
		this.jmlKwh = jmlKwh;
	}
	public String getReferenceNumber() {
		return referenceNumber;
	}
	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}
	public Double getMaterai() {
		return materai;
	}
	public void setMaterai(Double materai) {
		this.materai = materai;
	}
	public String getDaya() {
		return daya;
	}
	public void setDaya(String daya) {
		this.daya = daya;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getTokenCode() {
		return tokenCode;
	}
	public void setTokenCode(String tokenCode) {
		this.tokenCode = tokenCode;
	}
	public Double getPpj() {
		return ppj;
	}
	public void setPpj(Double ppj) {
		this.ppj = ppj;
	}
	public Double getPpn() {
		return ppn;
	}
	public void setPpn(Double ppn) {
		this.ppn = ppn;
	}
	public Double getAngsuran() {
		return angsuran;
	}
	public void setAngsuran(Double angsuran) {
		this.angsuran = angsuran;
	}
	public String getInfo() {
		return info;
	}
	public void setInfo(String info) {
		this.info = info;
	}
	
	public Integer getCountCkStatus() {
		return countCkStatus;
	}
	public void setCountCkStatus(Integer countCkStatus) {
		this.countCkStatus = countCkStatus;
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
	public String getLang() {
		return lang;
	}
	public void setLang(String lang) {
		this.lang = lang;
	}
	public String getExpiryTime() {
		return expiryTime;
	}
	public void setExpiryTime(String expiryTime) {
		this.expiryTime = expiryTime;
	}

}
