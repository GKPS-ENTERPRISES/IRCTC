package com.railway.rail_connect.dao;

import com.railway.rail_connect.Persistence.StationsPO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StationDAO extends JpaRepository<StationsPO, Long> {

    List<StationsPO> findAll();


}
