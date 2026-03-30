package com.hrd.hw3springbasicrestapi02.controller;


import com.hrd.hw3springbasicrestapi02.model.Attendee;
import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.request.AttendeeRequest;
import com.hrd.hw3springbasicrestapi02.model.dto.request.VenueRequest;
import com.hrd.hw3springbasicrestapi02.model.dto.response.ApiRespnse;
import com.hrd.hw3springbasicrestapi02.service.AttendeeService;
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
@RequestMapping("/api/v1/attendees")
@RequiredArgsConstructor
@Validated
public class AttendeeController {

    private final AttendeeService attendeeService;

    @GetMapping
    public ApiRespnse<List<Attendee>> getAllAttendees(@RequestParam(defaultValue = "1") @Positive(message = "page must greater than 0") Integer page, @RequestParam(defaultValue = "10") @Positive(message = "page must greater than 0") Integer size){
        ApiRespnse response = ApiRespnse.builder()
                .sucess(true)
                .status(200)
                .message("Retrieved Attendees successfully")
                .timeStamp(Instant.now())
                .payload(attendeeService.getAllAttendees(page,size))
                .build();
        return response;
    };

    @PostMapping
    public ResponseEntity<ApiRespnse<Attendee>> createAttendee(@Valid @RequestBody AttendeeRequest attendeeRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiRespnse.<Attendee>builder()
                        .sucess(true)
                        .status(201)
                        .message("Attendee create Suceesfully !")
                        .timeStamp(Instant.now())
                        .payload(attendeeService.createAttendee(attendeeRequest))
                        .build()
        );
    }

    @PutMapping("{attendeeId}")
    public ResponseEntity<ApiRespnse<Attendee>> updateAttendeeById( @PathVariable @Positive(message = "Attendee id must greater than 0") Integer attendeeId, @Valid @RequestBody AttendeeRequest attendeeRequest){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiRespnse.<Attendee>builder()
                        .sucess(true)
                        .status(200)
                        .message("Venue Update Suceesfully !")
                        .timeStamp(Instant.now())
                        .payload(attendeeService.updateAttendeeById(attendeeId,attendeeRequest))
                        .build()
        );
    }

    @GetMapping("{attendeeId}")
    public ResponseEntity<ApiRespnse<Attendee>> getAttendeeById(@PathVariable @Positive(message = "Attendee id must greater than 0") Integer attendeeId){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiRespnse.<Attendee>builder()
                        .sucess(true)
                        .status(200)
                        .message("Retrieved venue with id "+attendeeId+" successfully")
                        .timeStamp(Instant.now())
                        .payload(attendeeService.getAttendeeById(attendeeId))
                        .build()
        );
    }

    @DeleteMapping("{attendeeId}")
    public ResponseEntity<ApiRespnse<Void>> deleteAttendeeById(@PathVariable @Positive(message = "Attendee id must greater than 0") Integer attendeeId){
        attendeeService.deleteAttendeeById(attendeeId);
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiRespnse.<Void>builder()
                        .sucess(true)
                        .status(200)
                        .message("Deleted Attendee with id "+attendeeId+" successfully")
                        .timeStamp(Instant.now())
                        .payload(null)
                        .build()
        );



    }
}
