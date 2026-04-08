package com.project.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.model.Certification;

public interface CertificationRepository 
       extends JpaRepository<Certification, Long> {

	List<Certification> findByUserId(Long userId);
}