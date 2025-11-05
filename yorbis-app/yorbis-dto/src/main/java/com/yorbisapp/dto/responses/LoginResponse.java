package com.yorbisapp.dto.responses;


import lombok.*;
import java.util.Map;

import com.yorbisapp.entity.CoreEntities.UserCompanyMapping;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    private String userGuid;
    private String companyGuid;
    private String firstName;
    private String lastName;
    private String email;
    private String userType;
    private String qrCode; // optional base64 image data when MFA QR created
    private boolean mfaToken; // optional MFA token if MFA is enabled
    private UserCompanyMapping corporateStatus;
}

