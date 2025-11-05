package com.yorbisapp.dto.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreationRequest {

     @NotNull @NotEmpty @NotBlank private String firstName;
     @NotNull @NotEmpty @NotBlank private String lastName;
     @NotNull @NotEmpty @NotBlank @Email private String email;
     @NotNull @NotEmpty @NotBlank private String password;
     @NotNull @NotEmpty @NotBlank private String phoneCode;
     @NotNull @NotEmpty @NotBlank private String phone;
    
}
