package com.hrd.hw3springbasicrestapi02.model.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendeeRequest {

    @NotBlank(message = "Name can not be blank !")
    @Schema(example = "Kimi")
    private String attendeeName;

    @NotBlank(message = "Email can not be blank !")
    @Email(message = "Invalid email !")
    @Schema(example = "kimi123@gmail.com")
    private String email;
}
