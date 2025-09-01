package com.braggairy5555.dao;

import java.util.List;

import com.braggairy5555.dao.GenericDAO;
import com.braggairy5555.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


