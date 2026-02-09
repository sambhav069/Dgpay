package com.example.Payment.repositroy;

import com.example.Payment.model.MerchantData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MechantRepository extends JpaRepository<MerchantData, Long> {

    Optional<MerchantData> findByMerchantId(String merchantId);

    Optional<MerchantData> findByMerchantIdAndActiveAndMerchantSecret(String merchantId, Boolean active, String merchantSecret );
}
