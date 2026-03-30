package com.hrd.hw3springbasicrestapi02.service;

import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.request.VenueRequest;
import com.hrd.hw3springbasicrestapi02.model.dto.response.ApiRespnse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface VenueService {
    List<Venue> getAllIVenues(Integer page, Integer size);

    Venue createVenue(VenueRequest venueRequest);

    Venue getVenueById(Integer venueId);

    boolean deleteVenueById(Integer venueId);

    Venue updateVenueById(Integer venueId, VenueRequest venueRequest);
}
