package com.railway.rail_connect.validation;

import com.railway.rail_connect.domain.stationRequest;
import org.springframework.stereotype.Component;

@Component
public class stationValidator {
    public void validate(stationRequest request) {

        if(request == null) {
            throw new IllegalArgumentException("Station request cannot be null");
        }
        if(request.getStationName() == null || request.getStationName().isEmpty()) {
            throw new IllegalArgumentException("Station name cannot be null or empty");
        }
        if(request.getStationCode() == null || request.getStationCode().isEmpty()) {
            throw new IllegalArgumentException("Station code cannot be null or empty");
        }

        if(request.getCity() == null || request.getCity().isEmpty()) {
            throw new IllegalArgumentException("City cannot be null or empty");
        }
        if(request.getState() == null || request.getState().isEmpty()) {
            throw new IllegalArgumentException("State cannot be null or empty");
        }
        if(request.getZone() == null || request.getZone().isEmpty()) {
            throw new IllegalArgumentException("Zone cannot be null or empty");
        }
        if(!request.isActive()) {
            throw new IllegalArgumentException("Station must be active");
        }
    }
}
