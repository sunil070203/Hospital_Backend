package com.hms.common.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class UserDto {
  private Long id;
  @NotBlank private String username;
  @NotBlank private String role; // PATIENT, DOCTOR, ADMIN
}
