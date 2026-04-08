	package com.project.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.CertificationRequestDto;
import com.project.dto.CertificationResponseDto;
import com.project.exception.ResourceNotFoundException;
import com.project.model.Certification;
import com.project.model.User;
import com.project.repo.CertificationRepository;
import com.project.repo.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
public class CertificationServiceImpl implements CertificationService {
	@Autowired
    private  CertificationRepository certificationRepository ;
	@Autowired
    private  UserRepository userRepository ;
  
    @Override
    public CertificationResponseDto addCertification(CertificationRequestDto dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Certification cert = new Certification();
        cert.setTitle(dto.getTitle());
        cert.setOrganization(dto.getOrganization());
        cert.setIssueDate(dto.getIssueDate());
        cert.setExpiryDate(dto.getExpiryDate());
        cert.setStatus(dto.getStatus());
        cert.setUser(user);

        Certification saved = certificationRepository.save(cert);

        return mapToDto(saved);
    }

    @Override
    public List<CertificationResponseDto> getByUser(Long userId) {

        return certificationRepository.findByUserId(userId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public CertificationResponseDto updateCertification(Long id, CertificationRequestDto dto) {

        Certification cert = certificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certification not found"));

        cert.setTitle(dto.getTitle());
        cert.setOrganization(dto.getOrganization());
        cert.setIssueDate(dto.getIssueDate());
        cert.setExpiryDate(dto.getExpiryDate());
        cert.setStatus(dto.getStatus());

        return mapToDto(certificationRepository.save(cert));
    }

    @Override
    public void deleteCertification(Long id) {

        if (!certificationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Certification not found");
        }

        certificationRepository.deleteById(id);
    }

    @Override
    public CertificationResponseDto renewCertification(Long id, LocalDate newExpiry) {

        Certification cert = certificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certification not found"));

        cert.setExpiryDate(newExpiry);
        cert.setStatus("ACTIVE");

        return mapToDto(certificationRepository.save(cert));
    }

    private CertificationResponseDto mapToDto(Certification cert) {

        return new CertificationResponseDto(
                cert.getId(),
                cert.getTitle(),
                cert.getOrganization(),
                cert.getIssueDate(),
                cert.getExpiryDate(),
                cert.getStatus(),
                cert.getUser().getId(),
                cert.getUser().getName()
        );
    }


}