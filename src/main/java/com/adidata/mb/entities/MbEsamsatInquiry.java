package com.adidata.mb.entities;

public class MbEsamsatInquiry {
	private String id;
	private String userId;
	private String wilayahSamsat;
	private String noPolisi;
	private String noRangka;
	private String noMesin;
	private String noKtp;
	private String milikKe;
	private String nmMerekKb;
	private String nmModelKb;
	private String warnaKb;
	private String thnBuat;
	private String tglAkhirPajak;
	private String tglAkhirStnkb;
	private String bbnPokok;
	private String bbnDenda;
	private String opsenPokok;
	private String opsenDenda;
	private String pkbPokok;
	private String pkbDenda;
	private String swdPokok;
	private String swdDenda;
	private String admStnk;
	private String admTnkb;
	private String jumlahBayar;
	private Boolean canBePaid;
	private Boolean enablePostPayment;
	private String createdAt;
	private String expiresAt;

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

	public String getWilayahSamsat() {
		return wilayahSamsat;
	}

	public void setWilayahSamsat(String wilayahSamsat) {
		this.wilayahSamsat = wilayahSamsat;
	}

	public String getNoPolisi() {
		return noPolisi;
	}

	public void setNoPolisi(String noPolisi) {
		this.noPolisi = noPolisi;
	}

	public String getNoRangka() {
		return noRangka;
	}

	public void setNoRangka(String noRangka) {
		this.noRangka = noRangka;
	}

	public String getNoMesin() {
		return noMesin;
	}

	public void setNoMesin(String noMesin) {
		this.noMesin = noMesin;
	}

	public String getNoKtp() {
		return noKtp;
	}

	public void setNoKtp(String noKtp) {
		this.noKtp = noKtp;
	}

	public String getMilikKe() {
		return milikKe;
	}

	public void setMilikKe(String milikKe) {
		this.milikKe = milikKe;
	}

	public String getNmMerekKb() {
		return nmMerekKb;
	}

	public void setNmMerekKb(String nmMerekKb) {
		this.nmMerekKb = nmMerekKb;
	}

	public String getNmModelKb() {
		return nmModelKb;
	}

	public void setNmModelKb(String nmModelKb) {
		this.nmModelKb = nmModelKb;
	}

	public String getWarnaKb() {
		return warnaKb;
	}

	public void setWarnaKb(String warnaKb) {
		this.warnaKb = warnaKb;
	}

	public String getThnBuat() {
		return thnBuat;
	}

	public void setThnBuat(String thnBuat) {
		this.thnBuat = thnBuat;
	}

	public String getTglAkhirPajak() {
		return tglAkhirPajak;
	}

	public void setTglAkhirPajak(String tglAkhirPajak) {
		this.tglAkhirPajak = tglAkhirPajak;
	}

	public String getTglAkhirStnkb() {
		return tglAkhirStnkb;
	}

	public void setTglAkhirStnkb(String tglAkhirStnkb) {
		this.tglAkhirStnkb = tglAkhirStnkb;
	}

	public String getBbnPokok() {
		return bbnPokok;
	}

	public void setBbnPokok(String bbnPokok) {
		this.bbnPokok = bbnPokok;
	}

	public String getBbnDenda() {
		return bbnDenda;
	}

	public void setBbnDenda(String bbnDenda) {
		this.bbnDenda = bbnDenda;
	}

	public String getOpsenPokok() {
		return opsenPokok;
	}

	public void setOpsenPokok(String opsenPokok) {
		this.opsenPokok = opsenPokok;
	}

	public String getOpsenDenda() {
		return opsenDenda;
	}

	public void setOpsenDenda(String opsenDenda) {
		this.opsenDenda = opsenDenda;
	}

	public String getPkbPokok() {
		return pkbPokok;
	}

	public void setPkbPokok(String pkbPokok) {
		this.pkbPokok = pkbPokok;
	}

	public String getPkbDenda() {
		return pkbDenda;
	}

	public void setPkbDenda(String pkbDenda) {
		this.pkbDenda = pkbDenda;
	}

	public String getSwdPokok() {
		return swdPokok;
	}

	public void setSwdPokok(String swdPokok) {
		this.swdPokok = swdPokok;
	}

	public String getSwdDenda() {
		return swdDenda;
	}

	public void setSwdDenda(String swdDenda) {
		this.swdDenda = swdDenda;
	}

	public String getAdmStnk() {
		return admStnk;
	}

	public void setAdmStnk(String admStnk) {
		this.admStnk = admStnk;
	}

	public String getAdmTnkb() {
		return admTnkb;
	}

	public void setAdmTnkb(String admTnkb) {
		this.admTnkb = admTnkb;
	}

	public String getJumlahBayar() {
		return jumlahBayar;
	}

	public void setJumlahBayar(String jumlahBayar) {
		this.jumlahBayar = jumlahBayar;
	}

	public Boolean getCanBePaid() {
		return canBePaid;
	}

	public void setCanBePaid(Boolean canBePaid) {
		this.canBePaid = canBePaid;
	}

	public Boolean getEnablePostPayment() {
		return enablePostPayment;
	}

	public void setEnablePostPayment(Boolean enablePostPayment) {
		this.enablePostPayment = enablePostPayment;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(String expiresAt) {
		this.expiresAt = expiresAt;
	}

	@Override
	public String toString() {
		return "MbEsamsatInquiry [id=" + id + ", userId=" + userId + ", wilayahSamsat=" + wilayahSamsat
				+ ", noPolisi=" + noPolisi + ", noRangka=" + noRangka + ", noMesin=" + noMesin + ", noKtp=" + noKtp
				+ ", milikKe=" + milikKe + ", nmMerekKb=" + nmMerekKb + ", nmModelKb=" + nmModelKb + ", warnaKb="
				+ warnaKb + ", thnBuat=" + thnBuat + ", tglAkhirPajak=" + tglAkhirPajak + ", tglAkhirStnkb="
				+ tglAkhirStnkb + ", bbnPokok=" + bbnPokok + ", bbnDenda=" + bbnDenda + ", opsenPokok="
				+ opsenPokok + ", opsenDenda=" + opsenDenda + ", pkbPokok=" + pkbPokok + ", pkbDenda=" + pkbDenda
				+ ", swdPokok=" + swdPokok + ", swdDenda=" + swdDenda + ", admStnk=" + admStnk + ", admTnkb="
				+ admTnkb + ", jumlahBayar=" + jumlahBayar + ", canBePaid=" + canBePaid + ", enablePostPayment="
				+ enablePostPayment + ", createdAt=" + createdAt + ", expiresAt=" + expiresAt + "]";
	}
}
