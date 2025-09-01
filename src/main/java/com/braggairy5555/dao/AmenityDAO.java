package com.braggairy5555.dao;

import java.util.List;

import com.braggairy5555.dao.GenericDAO;
import com.braggairy5555.domain.Amenity;





public interface AmenityDAO extends GenericDAO<Amenity, Integer> {
  
	List<Amenity> findAll();
	






}


