package com.adidata.mb.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class MbLRTStation {
    private String stationName;
    
    @JsonIgnore
    private String stationAddress;
    private String stationCode;
    
    @JsonIgnore
    private MbKAIRegion region;
    
    @JsonIgnore
    private int status;

    /**
     * @return the stationName
     */
    public String getStationName() {
        return stationName;
    }

    /**
     * @param stationName the stationName to set
     */
    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    /**
     * @return the stationAddress
     */
    public String getStationAddress() {
        return stationAddress;
    }

    /**
     * @param stationAddress the stationAddress to set
     */
    public void setStationAddress(String stationAddress) {
        this.stationAddress = stationAddress;
    }

    /**
     * @return the stationCode
     */
    public String getStationCode() {
        return stationCode;
    }

    /**
     * @param stationCode the stationCode to set
     */
    public void setStationCode(String stationCode) {
        this.stationCode = stationCode;
    }

    /**
     * @return the region
     */
    public MbKAIRegion getRegion() {
        return region;
    }

    /**
     * @param region the region to set
     */
    public void setRegion(MbKAIRegion region) {
        this.region = region;
    }

    /**
     * @return the status
     */
    public int getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(int status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MbLRTStation [stationName=" + stationName + ", stationAddress=" + stationAddress + ", stationCode="
                + stationCode + ", region=" + region + ", status=" + status + "]";
    }

}
