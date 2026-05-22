package com.adidata.mb.entities;

public class MbUeTransferToBank extends MbTransfer {
	private static final long serialVersionUID = 2867117380686507203L;
	private MbTransferWithinBank transferWithinBank;
	private Bank toBank;
	// -> for digicash (see mas adi mulya)
	private String retrievalRefNo;
	private String bankRefNo;
	//-> for digicash (see mas adi mulya)
	private String reqMetadata;
	private String auth;
	// -> Addition for Digicash
	// -> phase: SMB-ECS Integration
	// -> added by Patrick
	private String ueRequestId;
	private String ueJournalId;
	private String transactionCodeId;
	private String ueMiddjournalId;
	private String ecsDescription;
	private String description;
	private String toEmail;
	
	//2025.05.07 - add required payloads to ecs inquiry
	private String ecsBillerName;
	private String ecsBillerNumber;
	
	public MbUeTransferToBank() {
		super();
	}
	public MbUeTransferToBank(MbTransfer mtb) {
		super();
		setAccount(mtb.getAccount());
		setAmount(mtb.getAmount());
		setToCurrency(mtb.getToCurrency());
	}
	public Bank getToBank() {
		return toBank;
	}
	public void setToBank(Bank toBank) {
		this.toBank = toBank;
	}
	public MbTransferWithinBank getTransferWithinBank() {
		return transferWithinBank;
	}
	public void setTransferWithinBank(MbTransferWithinBank transferWithinBank) {
		this.transferWithinBank = transferWithinBank;
	}
	public String getReqMetadata() {
		return reqMetadata;
	}
	public void setReqMetadata(String reqMetadata) {
		this.reqMetadata = reqMetadata;
	}
	public String getAuth() {
		return auth;
	}
	public void setAuth(String auth) {
		this.auth = auth;
	}
	public String getRetrievalRefNo() {
		return retrievalRefNo;
	}
	public void setRetrievalRefNo(String retrievalRefNo) {
		this.retrievalRefNo = retrievalRefNo;
	}
	public String getUeRequestId() {
		return ueRequestId;
	}
	public void setUeRequestId(String ueRequestId) {
		this.ueRequestId = ueRequestId;
	}
	public String getUeJournalId() {
		return ueJournalId;
	}
	public void setUeJournalId(String ueJournalId) {
		this.ueJournalId = ueJournalId;
	}
	public String getTransactionCodeId() {
		return transactionCodeId;
	}
	public void setTransactionCodeId(String transactionCodeId) {
		this.transactionCodeId = transactionCodeId;
	}
	public String getUeMiddjournalId() {
		return ueMiddjournalId;
	}
	public void setUeMiddjournalId(String ueMiddjournalId) {
		this.ueMiddjournalId = ueMiddjournalId;
	}
	
	
	public String getEcsDescription() {
		return ecsDescription;
	}
	public void setEcsDescription(String ecsDescription) {
		this.ecsDescription = ecsDescription;
	}

	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getBankRefNo() {
		return bankRefNo;
	}
	public void setBankRefNo(String bankRefNo) {
		this.bankRefNo = bankRefNo;
	}
	public String getToEmail() {
		return toEmail;
	}
	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}

	public String getEcsBillerName() {
		return ecsBillerName;
	}
	public void setEcsBillerName(String ecsBillerName) {
		this.ecsBillerName = ecsBillerName;
	}
	public String getEcsBillerNumber() {
		return ecsBillerNumber;
	}
	public void setEcsBillerNumber(String ecsBillerNumber) {
		this.ecsBillerNumber = ecsBillerNumber;
	}
	@Override
	public String toString() {
		return "MbUeTransferToBank [transferWithinBank=" + transferWithinBank + ", toBank=" + toBank + ", description="
				+ description + ", reqMetadata=" + reqMetadata + ", auth=" + auth + ", ueRequestId=" + ueRequestId
				+ ", ueJournalId=" + ueJournalId + ", transactionCodeId=" + transactionCodeId + ", ueMiddjournalId="
				+ ueMiddjournalId + ", ecsDescription=" + ecsDescription + ", super="+super.toString()+"]";
	}
}
