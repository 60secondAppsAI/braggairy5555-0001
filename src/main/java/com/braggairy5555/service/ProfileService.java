package com.braggairy5555.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy5555.domain.Profile;
import com.braggairy5555.dto.ProfileDTO;
import com.braggairy5555.dto.ProfileSearchDTO;
import com.braggairy5555.dto.ProfilePageDTO;
import com.braggairy5555.dto.ProfileConvertCriteriaDTO;
import com.braggairy5555.service.GenericService;
import com.braggairy5555.dto.common.RequestDTO;
import com.braggairy5555.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ProfileService extends GenericService<Profile, Integer> {

	List<Profile> findAll();

	ResultDTO addProfile(ProfileDTO profileDTO, RequestDTO requestDTO);

	ResultDTO updateProfile(ProfileDTO profileDTO, RequestDTO requestDTO);

    Page<Profile> getAllProfiles(Pageable pageable);

    Page<Profile> getAllProfiles(Specification<Profile> spec, Pageable pageable);

	ResponseEntity<ProfilePageDTO> getProfiles(ProfileSearchDTO profileSearchDTO);
	
	List<ProfileDTO> convertProfilesToProfileDTOs(List<Profile> profiles, ProfileConvertCriteriaDTO convertCriteria);

	ProfileDTO getProfileDTOById(Integer profileId);







}





