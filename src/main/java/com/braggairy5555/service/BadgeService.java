package com.braggairy5555.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy5555.domain.Badge;
import com.braggairy5555.dto.BadgeDTO;
import com.braggairy5555.dto.BadgeSearchDTO;
import com.braggairy5555.dto.BadgePageDTO;
import com.braggairy5555.dto.BadgeConvertCriteriaDTO;
import com.braggairy5555.service.GenericService;
import com.braggairy5555.dto.common.RequestDTO;
import com.braggairy5555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BadgeService extends GenericService<Badge, Integer> {

	List<Badge> findAll();

	ResultDTO addBadge(BadgeDTO badgeDTO, RequestDTO requestDTO);

	ResultDTO updateBadge(BadgeDTO badgeDTO, RequestDTO requestDTO);

    Page<Badge> getAllBadges(Pageable pageable);

    Page<Badge> getAllBadges(Specification<Badge> spec, Pageable pageable);

	ResponseEntity<BadgePageDTO> getBadges(BadgeSearchDTO badgeSearchDTO);
	
	List<BadgeDTO> convertBadgesToBadgeDTOs(List<Badge> badges, BadgeConvertCriteriaDTO convertCriteria);

	BadgeDTO getBadgeDTOById(Integer badgeId);







}





