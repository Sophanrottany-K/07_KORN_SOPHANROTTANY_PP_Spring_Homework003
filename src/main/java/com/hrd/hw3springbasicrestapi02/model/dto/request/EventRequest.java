package com.hrd.hw3springbasicrestapi02.model.dto.request;


import com.hrd.hw3springbasicrestapi02.model.Attendee;
import com.hrd.hw3springbasicrestapi02.model.Venue;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Locale;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {

    @NotBlank(message = "Name can not be blank !")
    @Schema(example = "HRD Party")
    private String eventName;

    @Future(message = "Event date can not be before current date")
    @Schema(example = "2026-03-20" )
    private LocalDate eventDate;

    @NotNull(message = "Venue id can not be Null")
    @Schema(example = "123212311")
    private Integer venueId;

    @NotEmpty(message = "Attendee Id can not be Empty")
    @Schema(example = "[1073741824]")
    private List<Integer> attendeeIds;
}
