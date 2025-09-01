package com.braggairy5555.dao;

import java.util.List;

import com.braggairy5555.dao.GenericDAO;
import com.braggairy5555.domain.Cancellation;





public interface CancellationDAO extends GenericDAO<Cancellation, Integer> {
  
	List<Cancellation> findAll();
	






}


