package com.railway.rail_connect.transformer;

import com.railway.rail_connect.Persistence.StationsPO;
import com.railway.rail_connect.domain.stationInformation;
import org.springframework.stereotype.Component;

@Component
public class stationTransformer {
    public stationInformation toDomain(StationsPO request) {

        if(request == null) {
            return null;
        }


        return stationInformation.builder()
                .id(request.getId())
                .stationName(request.getStationName())
                .stationCode(request.getStationCode())
                .city(request.getCity())
                .state(request.getState())
                .zone(request.getZone())
                .is_active(request.isActive())
                .createdAt(request.getCreatedAt())
                .build();

    }


}
