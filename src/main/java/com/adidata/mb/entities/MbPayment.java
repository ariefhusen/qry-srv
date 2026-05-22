package com.adidata.mb.entities;

import java.math.BigDecimal;
import java.util.Date;

public class MbPayment extends MbTransaction {

	private static final long serialVersionUID = 2663496330905912123L;

	private MbUserInformation user; // user_id
	private Payee payee; // payee_code and payee_product_code
	private PayeeProduct payeeProduct;
	private String customerNo;
	private String customerName;
	private BigDecimal billAmount;
	private BigDecimal totalPayment;
	private String meterStandCubication;
	private String billPeriod;
	private String transactionId;
	private String billRefNo;
	private String areaCode;
	private int paymentType;
	private Date datePayment;
	private String metadata;
	private String tahunPajak;
	private String alamat;
	private String kecamatan;
	private BigDecimal denda;
	private String RetrievalRefNo;
	private String description;

	private BigDecimal maxPayment;
	private boolean saveToPaymentList;
	private String alias;

	private String idPengesahan;
	private String nopol;
	private String namaPemilik;

	private String nik;
	private String milikKe;
	private String milikTahun;
	private String merk;
	private String model;
	private String tbpkpLama;
	private String tbpkpBaru;
	
	private String tahun;
	private String npop;
	private String nop;

	private String jumlahBulan;
	
	// telkomsel
	private String kodeProduk;
	private String jumlahTagihan;

	// multi sof
	private MbAccountInformation toAccount;

	// dplk
	private String identityType;
	private String identityNumber;

	private String ntb;
	
	private String accessToken;
	private String tarifDaya;

	//PBB Kolektif & MPN CTAS
	private String serviceCode;

	//BMS
	private String lang;

	public String getIdentityType() {
		return identityType;
	}

	public void setIdentityType(String identityType) {
		this.identityType = identityType;
	}

	public String getIdentityNumber() {
		return identityNumber;
	}

	public void setIdentityNumber(String identityNumber) {
		this.identityNumber = identityNumber;
	}

	public MbUserInformation getUser() {
		return user;
	}

	public void setUser(MbUserInformation user) {
		this.user = user;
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

	public String getMeterStandCubication() {
		return meterStandCubication;
	}

	public void setMeterStandCubication(String meterStandCubication) {
		this.meterStandCubication = meterStandCubication;
	}

	public String getBillPeriod() {
		return billPeriod;
	}

	public void setBillPeriod(String billPeriod) {
		this.billPeriod = billPeriod;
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

	public String getAreaCode() {
		return areaCode;
	}

	public void setAreaCode(String areaCode) {
		this.areaCode = areaCode;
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

	public String getMetadata() {
		return metadata;
	}

	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}

	public BigDecimal getMaxPayment() {
		return maxPayment;
	}

	public void setMaxPayment(BigDecimal maxPayment) {
		this.maxPayment = maxPayment;
	}

	public boolean isSaveToPaymentList() {
		return saveToPaymentList;
	}

	public void setSaveToPaymentList(boolean saveToPaymentList) {
		this.saveToPaymentList = saveToPaymentList;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public String getTahunPajak() {
		return tahunPajak;
	}

	public void setTahunPajak(String tahunPajak) {
		this.tahunPajak = tahunPajak;
	}

	public String getAlamat() {
		return alamat;
	}

	public void setAlamat(String alamat) {
		this.alamat = alamat;
	}

	public String getKecamatan() {
		return kecamatan;
	}

	public void setKecamatan(String kecamatan) {
		this.kecamatan = kecamatan;
	}

	public BigDecimal getDenda() {
		return denda;
	}

	public void setDenda(BigDecimal denda) {
		this.denda = denda;
	}

	public String getIdPengesahan() {
		return idPengesahan;
	}

	public void setIdPengesahan(String idPengesahan) {
		this.idPengesahan = idPengesahan;
	}

	public String getNopol() {
		return nopol;
	}

	public void setNopol(String nopol) {
		this.nopol = nopol;
	}

	public String getNamaPemilik() {
		return namaPemilik;
	}

	public void setNamaPemilik(String namaPemilik) {
		this.namaPemilik = namaPemilik;
	}

	public String getNik() {
		return nik;
	}

	public void setNik(String nik) {
		this.nik = nik;
	}

	public String getMilikKe() {
		return milikKe;
	}

	public void setMilikKe(String milikKe) {
		this.milikKe = milikKe;
	}

	public String getMilikTahun() {
		return milikTahun;
	}

	public void setMilikTahun(String milikTahun) {
		this.milikTahun = milikTahun;
	}

	public String getMerk() {
		return merk;
	}

	public void setMerk(String merk) {
		this.merk = merk;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getTbpkpLama() {
		return tbpkpLama;
	}

	public void setTbpkpLama(String tbpkpLama) {
		this.tbpkpLama = tbpkpLama;
	}

	public String getTbpkpBaru() {
		return tbpkpBaru;
	}

	public void setTbpkpBaru(String tbpkpBaru) {
		this.tbpkpBaru = tbpkpBaru;
	}

	// tsel
	public String getKodeProduk() {
		return kodeProduk;
	}

	public void setKodeProduk(String kodeProduk) {
		this.kodeProduk = kodeProduk;
	}

	public String getJumlahTagihan() {
		return jumlahTagihan;
	}

	public void setJumlahTagihan(String jumlahTagihan) {
		this.jumlahTagihan = jumlahTagihan;
	}

	public String getRetrievalRefNo() {
		return RetrievalRefNo;
	}

	public void setRetrievalRefNo(String retrievalRefNo) {
		RetrievalRefNo = retrievalRefNo;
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

	public String getNtb() {
		return ntb;
	}

	public void setNtb(String ntb) {
		this.ntb = ntb;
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
	public String getJumlahBulan() {
		return jumlahBulan;
	}
	public void setJumlahBulan(String jumlahBulan) {
		this.jumlahBulan = jumlahBulan;
	}
	public String getNop() {
		return nop;
	}

	public void setNop(String nop) {
		this.nop = nop;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public String getTarifDaya() {
		return tarifDaya;
	}

	public void setTarifDaya(String tarifDaya) {
		this.tarifDaya = tarifDaya;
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
}
