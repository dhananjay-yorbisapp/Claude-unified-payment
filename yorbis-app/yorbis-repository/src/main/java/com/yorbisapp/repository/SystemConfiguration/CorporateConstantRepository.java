package com.yorbisapp.repository.SystemConfiguration;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yorbisapp.entity.SystemConfiguration.CorporateConstants;


@Repository
public interface CorporateConstantRepository extends JpaRepository<CorporateConstants, Long> {
    List<CorporateConstants> findByCategory(String category);

    Optional<CorporateConstants> findByCategoryAndCode(String category, String code);

    List<CorporateConstants> findByCategoryAndIsActiveTrue(String category);
}