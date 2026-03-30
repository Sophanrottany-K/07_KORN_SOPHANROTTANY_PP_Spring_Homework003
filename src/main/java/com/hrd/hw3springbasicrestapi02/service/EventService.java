package com.hrd.hw3springbasicrestapi02.service;

import com.hrd.hw3springbasicrestapi02.model.Event;
import com.hrd.hw3springbasicrestapi02.model.dto.request.EventRequest;

import java.util.List;

public interface EventService {

    Event createEvent(EventRequest eventRequest);

    List<Event> getAllEvents(Integer page, Integer size);

    Event getEventById(Integer eventId);

    Event updateEventById(Integer eventId, EventRequest eventRequest);

    boolean deleteEventById(Integer eventId);
}
