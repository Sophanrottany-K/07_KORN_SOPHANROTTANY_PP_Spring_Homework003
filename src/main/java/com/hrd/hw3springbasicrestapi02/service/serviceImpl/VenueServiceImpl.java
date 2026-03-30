package com.hrd.hw3springbasicrestapi02.service.serviceImpl;

import com.hrd.hw3springbasicrestapi02.exception.DumplicatedResourceException;
import com.hrd.hw3springbasicrestapi02.exception.NotFoundExceptionHandler;
import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.request.VenueRequest;
import com.hrd.hw3springbasicrestapi02.repository.VenueRepository;
import com.hrd.hw3springbasicrestapi02.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {
    private final VenueRepository venueRepository;
    @Override
    public List<Venue> getAllIVenues(Integer page, Integer size) {
        return venueRepository.findAllVenues(page, size);
    }

    @Override
    public Venue createVenue(VenueRequest venueRequest) {
        Venue venue = venueRepository.findVenueByName(venueRequest.getVenueName());
        if(venue != null){
            throw new DumplicatedResourceException("Venue name already exists");
        }
        return venueRepository.saveVenue(venueRequest);
    }

    @Override
    public Venue getVenueById(Integer venueId) {
        Venue venue = venueRepository.findVenueById(venueId);
        if(venue == null){
            throw new NotFoundExceptionHandler("venue with id "+venueId +" is not found");
        }
        return venueRepository.findVenueById(venueId);
    }

    @Override
    public boolean deleteVenueById(Integer venueId) {
        Venue venue = venueRepository.findVenueById(venueId);
        if(venue == null){
            throw new NotFoundExceptionHandler("venue with id "+venueId +" is not found");
        }

        int rowEffect = venueRepository.deleteVenueById(venueId);
        if(rowEffect > 0){
            return true;
        }
        return false;
    }

    @Override
    public Venue updateVenueById(Integer venueId, VenueRequest venueRequest) {

        Venue venue = venueRepository.findVenueById(venueId);
        if (venue != null) {
            Venue existingVenue = venueRepository.findVenueByName(venueRequest.getVenueName());

            if (existingVenue != null && !existingVenue.getVenueId().equals(venueId)) {
                throw new DumplicatedResourceException(
                        "Venue with name " + venueRequest.getVenueName() + " already exists"
                );
            }
            return venueRepository.updateVenueById(venueId, venueRequest);
        }

        throw new NotFoundExceptionHandler("Venue with id " + venueId + " is not found");
    }
}
