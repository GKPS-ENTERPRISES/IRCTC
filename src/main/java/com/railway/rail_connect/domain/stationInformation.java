package com.railway.rail_connect.domain;

import java.time.LocalDate;

public class stationInformation {
    private Long id;
    private String stationName;
    private String stationCode;
    private String city;
    private String state;
    private String zone;
    private boolean is_active;
    private LocalDate createdAt;

    public stationInformation() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public stationInformation(Long id,String stationName, String stationCode, String city,
                              String state, String zone, boolean is_active, LocalDate createdAt) {
        this.id=id;
        this.stationName = stationName;
        this.stationCode = stationCode;
        this.city = city;
        this.state = state;
        this.zone = zone;
        this.is_active = is_active;
        this.createdAt = createdAt;
    }

    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }

    public String getStationCode() { return stationCode; }
    public void setStationCode(String stationCode) { this.stationCode = stationCode; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public boolean is_active() { return is_active; }
    public boolean isActive() { return is_active; }
    public void setIs_active(boolean is_active) { this.is_active = is_active; }
    public void setActive(boolean is_active) { this.is_active = is_active; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String stationName;
        private String stationCode;
        private String city;
        private String state;
        private String zone;
        private boolean is_active;
        private LocalDate createdAt;
        private Long id;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder stationName(String stationName) { this.stationName = stationName; return this; }
        public Builder stationCode(String stationCode) { this.stationCode = stationCode; return this; }
        public Builder city(String city) { this.city = city; return this; }
        public Builder state(String state) { this.state = state; return this; }
        public Builder zone(String zone) { this.zone = zone; return this; }
        public Builder is_active(boolean is_active) { this.is_active = is_active; return this; }
        public Builder active(boolean is_active) { this.is_active = is_active; return this; }
        public Builder createdAt(LocalDate createdAt) { this.createdAt = createdAt; return this; }

        public stationInformation build() {
            return new stationInformation(id, stationName, stationCode, city, state, zone, is_active, createdAt);
        }
    }

    @Override
    public String toString() {
        return "stationInformation{" +
                "stationName='" + stationName + '\'' +
                ", stationCode='" + stationCode + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", zone='" + zone + '\'' +
                ", is_active=" + is_active +
                ", createdAt=" + createdAt +
                '}';
    }
}
