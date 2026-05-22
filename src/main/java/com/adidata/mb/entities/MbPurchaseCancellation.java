package com.adidata.mb.entities;

import java.util.Date;

public class MbPurchaseCancellation {
    private String refNo;
    private MbUserInformation user;
    private String transactionId;
    private String refRefNo;
    private Date dateCancellation;
    private Byte statusConfirm;
    private String responseCode;
    private String metadata;

    /**
     * @return the refNo
     */
    public String getRefNo() {
        return refNo;
    }

    /**
     * @param refNo the refNo to set
     */
    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }

    /**
     * @return the user
     */
    public MbUserInformation getUser() {
        return user;
    }

    /**
     * @param user the user to set
     */
    public void setUser(MbUserInformation user) {
        this.user = user;
    }

    /**
     * @return the transactionId
     */
    public String getTransactionId() {
        return transactionId;
    }

    /**
     * @param transactionId the transactionId to set
     */
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    /**
     * @return the refRefNo
     */
    public String getRefRefNo() {
        return refRefNo;
    }

    /**
     * @param refRefNo the refRefNo to set
     */
    public void setRefRefNo(String refRefNo) {
        this.refRefNo = refRefNo;
    }

    /**
     * @return the dateCancellation
     */
    public Date getDateCancellation() {
        return dateCancellation;
    }

    /**
     * @param dateCancellation the dateCancellation to set
     */
    public void setDateCancellation(Date dateCancellation) {
        this.dateCancellation = dateCancellation;
    }

    /**
     * @return the statusConfirm
     */
    public Byte getStatusConfirm() {
        return statusConfirm;
    }

    /**
     * @param statusConfirm the statusConfirm to set
     */
    public void setStatusConfirm(Byte statusConfirm) {
        this.statusConfirm = statusConfirm;
    }

    /**
     * @return the responseCode
     */
    public String getResponseCode() {
        return responseCode;
    }

    /**
     * @param responseCode the responseCode to set
     */
    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    /**
     * @return the metadata
     */
    public String getMetadata() {
        return metadata;
    }

    /**
     * @param metadata the metadata to set
     */
    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }
}
