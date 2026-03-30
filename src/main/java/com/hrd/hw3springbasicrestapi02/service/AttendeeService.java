package com.hrd.hw3springbasicrestapi02.service;


import com.hrd.hw3springbasicrestapi02.model.Attendee;
import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.request.AttendeeRequest;
import com.hrd.hw3springbasicrestapi02.model.dto.request.VenueRequest;

import java.util.List;

public interface AttendeeService {
    List<Attendee> getAllAttendees(Integer page, Integer size);

    Attendee createAttendee(AttendeeRequest attendeeRequest);

    Attendee getAttendeeById(Integer attendeeId);

    boolean deleteAttendeeById(Integer attendeeId);

    Attendee updateAttendeeById(Integer attendeeId, AttendeeRequest attendeeRequest);
}
