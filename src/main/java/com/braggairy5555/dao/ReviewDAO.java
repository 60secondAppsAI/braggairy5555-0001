package com.braggairy5555.dao;

import java.util.List;

import com.braggairy5555.dao.GenericDAO;
import com.braggairy5555.domain.Review;





public interface ReviewDAO extends GenericDAO<Review, Integer> {
  
	List<Review> findAll();
	






}


