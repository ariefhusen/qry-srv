package com.adidata.mb.entities;

public class MbEsamsatPaymentCode {
	private String id;
	private String userId;
	private String inquiryId;
	private String noRangka;
	private String noKtp;
	private String namaWp;
	private String phoneWp;
	private String emailWp;
	private String tglCetakKodeBayar;
	private String kodeBayar;
	private String noPolisi;
	private String jumlahBayar;
	private String expiresAt;
	private String status;
	private String statusReason;
	private String createdAt;
	private String updatedAt;
	private String cancelledAt;
	private String paidAt;
	private String idempotencyKey;
	private String paymentRef;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getInquiryId() {
		return inquiryId;
	}

	public void setInquiryId(String inquiryId) {
		this.inquiryId = inquiryId;
	}

	public String getNoRangka() {
		return noRangka;
	}

	public void setNoRangka(String noRangka) {
		this.noRangka = noRangka;
	}

	public String getNoKtp() {
		return noKtp;
	}

	public void setNoKtp(String noKtp) {
		this.noKtp = noKtp;
	}

	public String getNamaWp() {
		return namaWp;
	}

	public void setNamaWp(String namaWp) {
		this.namaWp = namaWp;
	}

	public String getPhoneWp() {
		return phoneWp;
	}

	public void setPhoneWp(String phoneWp) {
		this.phoneWp = phoneWp;
	}

	public String getEmailWp() {
		return emailWp;
	}

	public void setEmailWp(String emailWp) {
		this.emailWp = emailWp;
	}

	public String getTglCetakKodeBayar() {
		return tglCetakKodeBayar;
	}

	public void setTglCetakKodeBayar(String tglCetakKodeBayar) {
		this.tglCetakKodeBayar = tglCetakKodeBayar;
	}

	public String getKodeBayar() {
		return kodeBayar;
	}

	public void setKodeBayar(String kodeBayar) {
		this.kodeBayar = kodeBayar;
	}

	public String getNoPolisi() {
		return noPolisi;
	}

	public void setNoPolisi(String noPolisi) {
		this.noPolisi = noPolisi;
	}

	public String getJumlahBayar() {
		return jumlahBayar;
	}

	public void setJumlahBayar(String jumlahBayar) {
		this.jumlahBayar = jumlahBayar;
	}

	public String getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(String expiresAt) {
		this.expiresAt = expiresAt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatusReason() {
		return statusReason;
	}

	public void setStatusReason(String statusReason) {
		this.statusReason = statusReason;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(String updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getCancelledAt() {
		return cancelledAt;
	}

	public void setCancelledAt(String cancelledAt) {
		this.cancelledAt = cancelledAt;
	}

	public String getPaidAt() {
		return paidAt;
	}

	public void setPaidAt(String paidAt) {
		this.paidAt = paidAt;
	}

	public String getIdempotencyKey() {
		return idempotencyKey;
	}

	public void setIdempotencyKey(String idempotencyKey) {
		this.idempotencyKey = idempotencyKey;
	}

	public String getPaymentRef() {
		return paymentRef;
	}

	public void setPaymentRef(String paymentRef) {
		this.paymentRef = paymentRef;
	}

	@Override
	public String toString() {
		return "MbEsamsatPaymentCode [id=" + id + ", userId=" + userId + ", inquiryId=" + inquiryId + ", noRangka="
				+ noRangka + ", noKtp=" + noKtp + ", namaWp=" + namaWp + ", phoneWp=" + phoneWp + ", emailWp="
				+ emailWp + ", tglCetakKodeBayar=" + tglCetakKodeBayar + ", kodeBayar=" + kodeBayar + ", noPolisi="
				+ noPolisi + ", jumlahBayar=" + jumlahBayar + ", expiresAt=" + expiresAt + ", status=" + status
				+ ", statusReason=" + statusReason + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt
				+ ", cancelledAt=" + cancelledAt + ", paidAt=" + paidAt + ", idempotencyKey=" + idempotencyKey
				+ ", paymentRef=" + paymentRef + "]";
	}
}
