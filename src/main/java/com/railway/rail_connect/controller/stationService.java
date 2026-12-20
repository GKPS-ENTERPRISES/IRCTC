package com.railway.rail_connect.controller;

import com.railway.rail_connect.domain.stationInformation;
import com.railway.rail_connect.domain.stationRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@RestController
@RequestMapping("/rail-connect/irctc")
public interface stationService {

    @GetMapping("/stations")
    List<stationInformation> findallStations();

    @PostMapping("/stations")
    @ResponseStatus(HttpStatus.CREATED)
    stationInformation addStation(@RequestBody stationRequest request);
}
