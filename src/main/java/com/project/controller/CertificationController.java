package com.project.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.project.dto.CertificationRequestDto;
import com.project.dto.CertificationResponseDto;
import com.project.service.CertificationService;

@RestController
@RequestMapping("/api/certifications")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173") // 🔥 ADD THIS
public class CertificationController {

    private final CertificationService certificationService;

    @PostMapping
    public CertificationResponseDto add(@RequestBody CertificationRequestDto dto) {
        return certificationService.addCertification(dto);
    }

    @GetMapping("/user/{userId}")
    public List<CertificationResponseDto> getByUser(@PathVariable Long userId) {
        return certificationService.getByUser(userId);
    }

    @PutMapping("/{id}")
    public CertificationResponseDto update(
            @PathVariable Long id,
            @RequestBody CertificationRequestDto dto) {

        return certificationService.updateCertification(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        certificationService.deleteCertification(id);
        return "Deleted successfully";
    }

    @PutMapping("/{id}/renew")
    public CertificationResponseDto renew(
            @PathVariable Long id,
            @RequestParam String newDate) {

        return certificationService.renewCertification(id, LocalDate.parse(newDate));
    }
}