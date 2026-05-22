package com.adidata.mb.entities;

public class MbTransferWithinBank extends MbTransfer {

	private static final long serialVersionUID = -8251470020708329152L;

	private MbAccountInformation toAccount;
	private String description;
	private Integer accMode; // 0=Own Account; 1=3rd Party Account Within Bank
	private String metadata;
	private Bank toBank;

	//-> for processing
	private String rrnUe;

	public MbTransferWithinBank() {
		super();
	}

	public MbTransferWithinBank(MbTransfer vat) {
		super();
		setAccount(vat.getAccount());
		setAmount(vat.getAmount());
		setToCurrency(vat.getToCurrency());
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

	public Integer getAccMode() {
		return accMode;
	}

	public void setAccMode(Integer accMode) {
		this.accMode = accMode;
	}

	public String getMetadata() {
		return metadata;
	}

	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}

	public Bank getToBank() {
		return toBank;
	}

	public void setToBank(Bank toBank) {
		this.toBank = toBank;
	}

	public String getRrnUe() {
		return rrnUe;
	}

	public void setRrnUe(String rrnUe) {
		this.rrnUe = rrnUe;
	}
}
