package com.railway.rail_connect.service;

import com.railway.rail_connect.Persistence.StationsPO;
import com.railway.rail_connect.controller.stationService;
import com.railway.rail_connect.dao.StationDAO;
import com.railway.rail_connect.domain.stationInformation;
import com.railway.rail_connect.transformer.stationTransformer;
import jakarta.annotation.Resource;
import jakarta.ws.rs.Path;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class stationServiceImpl implements stationService {

    @Resource
    private stationTransformer stationTransformer;

    @Resource
    private StationDAO stationDAO;


    @Override
    @Path("/stations")
    public List<stationInformation> findallStations() {

        List<StationsPO> stationsPOList = stationDAO.findAll();
        List<stationInformation> stationInformationList = stationsPOList.stream()
                .filter(StationsPO::isActive)
                .map(stationTransformer::toDomain)
                .toList();


        return stationInformationList;
    }

    @Override
    public List<stationInformation> findStationByCode(String stationCode) {
        if (stationCode == null || stationCode.isBlank()) {
            return List.of();
        }
        return stationDAO.findByStationCode(stationCode)
                .filter(StationsPO::isActive)
                .map(stationTransformer::toDomain)
                .map(List::of)
                .orElseGet(List::of);
    }
}
