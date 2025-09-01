package com.braggairy5555.dao;

import java.util.List;

import com.braggairy5555.dao.GenericDAO;
import com.braggairy5555.domain.Badge;





public interface BadgeDAO extends GenericDAO<Badge, Integer> {
  
	List<Badge> findAll();
	






}


