package com.braggairy5555.dao;

import java.util.List;

import com.braggairy5555.dao.GenericDAO;
import com.braggairy5555.domain.Photo;





public interface PhotoDAO extends GenericDAO<Photo, Integer> {
  
	List<Photo> findAll();
	






}


