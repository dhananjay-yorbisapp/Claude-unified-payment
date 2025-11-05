package com.yorbisapp.repository.PaymentGateway;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.PaymentGateway.ApiOperation;


@Repository
public interface ApiOperationRepository extends JpaRepository<ApiOperation, Long> {
    Optional<ApiOperation> findByOperationCode(String operationCode);

    List<ApiOperation> findByOperationCategory(ApiOperation.OperationCategory category);

    List<ApiOperation> findByIsActiveTrue();
}
