package com.railway.rail_connect.controller;

import com.railway.rail_connect.domain.stationInformation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rail-connect/irctc")
public interface stationService {

    @GetMapping("/stations")
    List<stationInformation> findallStations();

    @GetMapping("/stations/{stationCode}")
    List<stationInformation> findStationByCode(@PathVariable("stationCode") String stationCode);
}
