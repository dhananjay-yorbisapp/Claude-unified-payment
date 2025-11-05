package com.yorbisapp.dto.responses;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ParkingStationResponse {
    private String parkingGuid;
    private String customerName;
    private Long customerId;
    private String companyName;
    private Long companyId;
    private String submissionStatus;
    private LocalDateTime submittedAt;
    
}
