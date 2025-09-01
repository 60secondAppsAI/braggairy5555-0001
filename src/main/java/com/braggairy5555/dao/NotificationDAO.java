package com.braggairy5555.dao;

import java.util.List;

import com.braggairy5555.dao.GenericDAO;
import com.braggairy5555.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


