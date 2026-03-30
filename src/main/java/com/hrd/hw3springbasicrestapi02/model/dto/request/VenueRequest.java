package com.hrd.hw3springbasicrestapi02.model.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VenueRequest {

    @NotBlank(message = "Name can not be blank !")
    @Schema(example = "KSHRD")
    private String venueName;

    @NotBlank(message = "Location can not be blank !")
    @Schema(example = "Beong Kork II")
    private String location="Beong Kork II";
}
