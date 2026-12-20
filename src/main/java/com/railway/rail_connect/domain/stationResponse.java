package com.railway.rail_connect.domain;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class stationResponse {

    private Long id;
    private String stationName;
    private String stationCode;
    private String city;
    private String state;
    private String zone;
    private boolean is_active;
    private LocalDate createdAt;
}
