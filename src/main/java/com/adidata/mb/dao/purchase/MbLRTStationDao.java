package com.adidata.mb.dao.purchase;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

import com.adidata.mb.entities.MbKAIRegion;
import com.adidata.mb.entities.MbLRTStation;
import com.adidata.mb.entities.MbUserInformation;

public interface MbLRTStationDao {
    public Integer insertNewRegion(MbKAIRegion region);

    public Integer insertNewLRTStation(MbLRTStation station);

    public MbLRTStation getStationByStationCodeAndRegionCode(MbLRTStation station);

    public List<MbLRTStation> getStationsByRegionCode(MbKAIRegion region);

    public List<MbLRTStation> getAllActiveStations();

    public List<MbLRTStation> getAllStations();

    public int countStationByStationCodeAndRegionCode(MbLRTStation station);

    public MbKAIRegion getRegionByCode(MbKAIRegion region);

    public List<MbKAIRegion> getAllRegion();

    public int countRegionByCode(MbKAIRegion region);

    public Integer markStationInactive(MbLRTStation station);

    public Integer updateRegionData(MbKAIRegion region);

    public Integer updateLRTStationData(MbLRTStation station);

    public Integer deleteLRTStationData(MbLRTStation station);

    public MbUserInformation getRandomUser(Date startInterval, Date endInterval);
}
