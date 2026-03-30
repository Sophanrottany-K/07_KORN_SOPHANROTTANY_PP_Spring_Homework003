package com.hrd.hw3springbasicrestapi02.controller;


import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.request.VenueRequest;
import com.hrd.hw3springbasicrestapi02.model.dto.response.ApiRespnse;
import com.hrd.hw3springbasicrestapi02.service.VenueService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
@Validated
public class VenueController {
    private final VenueService venueService;

    @GetMapping
    public ApiRespnse<List<Venue>> getAllVenues( @RequestParam(defaultValue = "1") @Positive(message = "page must greater than 0") Integer page,@RequestParam(defaultValue = "10") @Positive(message = "Size must be greater than 0") Integer size){
        ApiRespnse response = ApiRespnse.builder()
                .sucess(true)
                .status(200)
                .message("Retrieved venues successfully")
                .timeStamp(Instant.now())
                .payload(venueService.getAllIVenues(page,size))
                .build();
        return response;
    };

    @PostMapping
    public ResponseEntity<ApiRespnse<Venue>> createVenue(@Valid @RequestBody VenueRequest venueRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiRespnse.<Venue>builder()
                        .sucess(true)
                        .status(201)
                        .message("Venue create Suceesfully !")
                        .timeStamp(Instant.now())
                        .payload(venueService.createVenue(venueRequest))
                        .build()
        );
    }

    @PutMapping("{venueId}")
    public ResponseEntity<ApiRespnse<Venue>> updateVenueById(@PathVariable @Positive(message = "Venue id must greater than 0") Integer venueId,@Valid @RequestBody VenueRequest venueRequest){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiRespnse.<Venue>builder()
                        .sucess(true)
                        .status(200)
                        .message("Venue Update Suceesfully !")
                        .timeStamp(Instant.now())
                        .payload(venueService.updateVenueById(venueId,venueRequest))
                        .build()
        );
    }

    @GetMapping("{venueId}")
    public ResponseEntity<ApiRespnse<Venue>> getVenueById(@PathVariable @Positive(message = "Venue Id must greatr than 0") Integer venueId){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiRespnse.<Venue>builder()
                        .sucess(true)
                        .status(200)
                        .message("Retrieved venue with id "+venueId+" successfully")
                        .timeStamp(Instant.now())
                        .payload(venueService.getVenueById(venueId))
                        .build()
        );
    }

    @DeleteMapping("{venueId}")
    public ResponseEntity<ApiRespnse<Void>> deleteVenueById(@PathVariable @Positive(message = "Venue id must greater than 0") Integer venueId){
            venueService.deleteVenueById(venueId);
            return ResponseEntity.status(HttpStatus.OK).body(
                    ApiRespnse.<Void>builder()
                            .sucess(true)
                            .status(200)
                            .message("Deleted venue with id "+venueId+" successfully")
                            .timeStamp(Instant.now())
                            .payload(null)
                            .build()
            );



    }




}
