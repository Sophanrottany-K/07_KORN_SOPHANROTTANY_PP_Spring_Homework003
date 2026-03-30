package com.hrd.hw3springbasicrestapi02.service.serviceImpl;

import com.hrd.hw3springbasicrestapi02.exception.DumplicatedResourceException;
import com.hrd.hw3springbasicrestapi02.exception.NotFoundExceptionHandler;
import com.hrd.hw3springbasicrestapi02.model.Attendee;
import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.request.AttendeeRequest;
import com.hrd.hw3springbasicrestapi02.model.dto.request.VenueRequest;
import com.hrd.hw3springbasicrestapi02.repository.AttendeeRepository;
import com.hrd.hw3springbasicrestapi02.repository.VenueRepository;
import com.hrd.hw3springbasicrestapi02.service.AttendeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {

    private final AttendeeRepository attendeeRepository;

    @Override
    public List<Attendee> getAllAttendees(Integer page, Integer size) {
        return attendeeRepository.findAllAttendees(page, size);
    }



    @Override
    public Attendee createAttendee(AttendeeRequest attendeeRequest) {
        
        Attendee validAttendee = attendeeRepository.findAttendeeByEmail(attendeeRequest.getEmail());
        if (validAttendee != null) {
            throw new DumplicatedResourceException("Attendee email already exists");
        }

        return attendeeRepository.saveAttendee(attendeeRequest);
    }

    @Override
    public Attendee getAttendeeById(Integer attendeeId) {
        Attendee attendee = attendeeRepository.findAttendeeById(attendeeId);
        if (attendee == null) {
            throw new NotFoundExceptionHandler("Attendee with id " + attendeeId + " is not found");
        }
        return attendee;
    }

    @Override
    public boolean deleteAttendeeById(Integer attendeeId) {
        Attendee attendee = attendeeRepository.findAttendeeById(attendeeId);
        if (attendee == null) {
            throw new NotFoundExceptionHandler("Attendee with id " + attendeeId + " is not found");
        }

        int rowEffect = attendeeRepository.deleteAttendeeById(attendeeId);
        return rowEffect > 0;
    }

    @Override
    public Attendee updateAttendeeById(Integer attendeeId, AttendeeRequest attendeeRequest) {

        Attendee attendee = attendeeRepository.findAttendeeById(attendeeId);
        if (attendee == null) {
            throw new NotFoundExceptionHandler("Attendee with id " + attendeeId + " is not found");
        }


        Attendee validAttendee = attendeeRepository.findAttendeeByEmail(attendeeRequest.getEmail());
        if (validAttendee != null && !validAttendee.getAttendeeId().equals(attendeeId)) {
            throw new DumplicatedResourceException(
                    "Attendee with email " + attendeeRequest.getEmail() + " already exists"
            );
        }

        return attendeeRepository.updateAttendeeById(attendeeId, attendeeRequest);
    }
}
