package com.yorbisapp.repository.PaymentGateway;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.PaymentGateway.ApiOperation;
import com.yorbisapp.entity.PaymentGateway.FieldMapping;
import com.yorbisapp.entity.PaymentGateway.PaymentProvider;


@Repository
public interface FieldMappingRepository extends JpaRepository<FieldMapping, Long> {
    List<FieldMapping> findByProviderAndOperation(PaymentProvider provider, ApiOperation operation);

    List<FieldMapping> findByProviderAndOperationAndMappingDirection(
            PaymentProvider provider, ApiOperation operation, FieldMapping.MappingDirection direction);

    @Query("SELECT fm FROM FieldMapping fm WHERE fm.provider.providerCode = :providerCode AND fm.operation.operationCode = :operationCode")
    List<FieldMapping> findMappingsByProviderAndOperationCode(
            @Param("providerCode") String providerCode, @Param("operationCode") String operationCode);
}
