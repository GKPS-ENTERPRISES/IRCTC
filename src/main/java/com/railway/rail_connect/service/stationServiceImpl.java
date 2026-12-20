package com.railway.rail_connect.service;

import com.railway.rail_connect.Persistence.StationsPO;
import com.railway.rail_connect.controller.stationService;
import com.railway.rail_connect.dao.StationDAO;
import com.railway.rail_connect.domain.stationInformation;
import com.railway.rail_connect.domain.stationRequest;
import com.railway.rail_connect.transformer.stationTransformer;
import com.railway.rail_connect.validation.stationValidator;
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

    @Resource
    private stationValidator stationValidator;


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
    public stationInformation addStation(stationRequest request) {
        if(request == null) {
            return null;
        }

        stationValidator.validate(request);
        StationsPO stationdetails= stationTransformer.toPO(request);
        stationDAO.save(stationdetails);
        return stationTransformer.toDomain(stationdetails);
    }
}
