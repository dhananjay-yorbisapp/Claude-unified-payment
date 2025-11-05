package com.yorbisapp.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreationResponse {
    
    private String userGuid;
    private String companyGuid;
    private String qrCode;

}
