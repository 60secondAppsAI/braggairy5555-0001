package com.braggairy5555.dao;

import java.util.List;

import com.braggairy5555.dao.GenericDAO;
import com.braggairy5555.domain.Profile;





public interface ProfileDAO extends GenericDAO<Profile, Integer> {
  
	List<Profile> findAll();
	






}


