package com.project.service;

import java.time.LocalDate;
import java.util.List;

import com.project.dto.CertificationRequestDto;
import com.project.dto.CertificationResponseDto;

public interface CertificationService {

	    CertificationResponseDto addCertification(CertificationRequestDto dto);

	    List<CertificationResponseDto> getByUser(Long userId);

	    CertificationResponseDto updateCertification(Long id, CertificationRequestDto dto);

	    void deleteCertification(Long id);

	    CertificationResponseDto renewCertification(Long id, LocalDate newExpiry);
	}

