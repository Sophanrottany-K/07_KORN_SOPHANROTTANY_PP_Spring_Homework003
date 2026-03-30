package com.hrd.hw3springbasicrestapi02.service.serviceImpl;

import com.hrd.hw3springbasicrestapi02.exception.BadRequestException;
import com.hrd.hw3springbasicrestapi02.exception.DumplicatedResourceException;
import com.hrd.hw3springbasicrestapi02.exception.NotFoundExceptionHandler;
import com.hrd.hw3springbasicrestapi02.model.Attendee;
import com.hrd.hw3springbasicrestapi02.model.Event;
import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.request.EventRequest;
import com.hrd.hw3springbasicrestapi02.repository.AttendeeRepository;
import com.hrd.hw3springbasicrestapi02.repository.EventAttendeeRepository;
import com.hrd.hw3springbasicrestapi02.repository.EventRepository;
import com.hrd.hw3springbasicrestapi02.repository.VenueRepository;
import com.hrd.hw3springbasicrestapi02.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl  implements EventService {
    private final EventRepository eventRepository;
    private final EventAttendeeRepository eventAttendeeRepository;
    private final VenueRepository venueRepository;
    private final AttendeeRepository attendeeRepository;

    @Override
    public Event createEvent(EventRequest eventRequest) {
        
        Event validEvent = eventRepository.findEventByName(eventRequest.getEventName());
        if (validEvent != null) {
            throw new DumplicatedResourceException("Event name already exists");
        }

        Venue venue = venueRepository.findVenueById(eventRequest.getVenueId());
        if (venue == null) {
            throw new NotFoundExceptionHandler("Venue with id " + eventRequest.getVenueId() + " not found");
        }
        
        for (Integer attendeeId : eventRequest.getAttendeeIds()) {
            Attendee attendee = attendeeRepository.findAttendeeById(attendeeId);
            if (attendee == null) {
                throw new NotFoundExceptionHandler("Attendee with id " + attendeeId + " not found");
            }
        }
        
        Event event = eventRepository.saveEvent(eventRequest);

        for (Integer attendeeId : eventRequest.getAttendeeIds()) {
            eventAttendeeRepository.saveEventAttendee(event.getEventId(), attendeeId);
        }
        
        return eventRepository.findEventById(event.getEventId());
    }

    @Override
    public List<Event> getAllEvents(Integer page, Integer size) {
        return eventRepository.findAllEvent(page, size);
    }

    @Override
    public Event getEventById(Integer eventId) {
        Event event = eventRepository.findEventById(eventId);
        if(event == null){
            throw new NotFoundExceptionHandler("Event with id "+eventId+" is not found !");
        }
        return eventRepository.findEventById(eventId);
    }

    @Override
    public Event updateEventById(Integer eventId, EventRequest eventRequest) {


        Event validEvent = eventRepository.findEventByName(eventRequest.getEventName());
        if (validEvent != null) {
            throw new DumplicatedResourceException("Event name already exists");
        }

        Venue venue = venueRepository.findVenueById(eventRequest.getVenueId());
        if (venue == null) {
            throw new NotFoundExceptionHandler("Venue with id " + eventRequest.getVenueId() + " not found");
        }

        for (Integer attendeeId : eventRequest.getAttendeeIds()) {
            Attendee attendee = attendeeRepository.findAttendeeById(attendeeId);
            if (attendee == null) {
                throw new NotFoundExceptionHandler("Attendee with id " + attendeeId + " not found");
            }
        }

        Event event = eventRepository.saveEvent(eventRequest);

        for (Integer attendeeId : eventRequest.getAttendeeIds()) {
            eventAttendeeRepository.updateEventAttendee(event.getEventId(), attendeeId);
        }

        return eventRepository.findEventById(event.getEventId());
    }

    @Override
    public boolean deleteEventById(Integer eventId) {
        Event event = eventRepository.findEventById(eventId);
        if(event == null){
            throw new NotFoundExceptionHandler("venue with id "+eventId +" is not found");
        }

        int rowEffect = eventRepository.deleteEventById(eventId);
        if(rowEffect > 0){
            return true;
        }
        return false;
    }
}
