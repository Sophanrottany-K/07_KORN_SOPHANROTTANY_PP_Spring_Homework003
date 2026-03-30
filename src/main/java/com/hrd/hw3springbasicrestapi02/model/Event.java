package com.hrd.hw3springbasicrestapi02.model;


import jakarta.validation.constraints.Future;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Event {
    private Integer eventId;
    private String eventName;

    private LocalDate eventDate;
    private Venue venue;
    private List<Attendee> attendees;
}
