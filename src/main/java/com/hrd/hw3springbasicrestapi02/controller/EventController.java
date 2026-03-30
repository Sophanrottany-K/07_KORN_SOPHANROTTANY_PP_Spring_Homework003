package com.hrd.hw3springbasicrestapi02.controller;

import com.hrd.hw3springbasicrestapi02.model.Event;
import com.hrd.hw3springbasicrestapi02.model.dto.request.EventRequest;
import com.hrd.hw3springbasicrestapi02.model.dto.response.ApiRespnse;
import com.hrd.hw3springbasicrestapi02.service.EventService;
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
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Validated
public class EventController {
    private final EventService eventService;

    @GetMapping
    public ApiRespnse<List<Event>> getAllEvents( @RequestParam(defaultValue = "1") @Positive(message = "Page must greater than 0") Integer page,@RequestParam(defaultValue = "10") @Positive(message = "Size must greater than 0") Integer size){
        ApiRespnse response = ApiRespnse.builder()
                .sucess(true)
                .status(200)
                .message("Retrieved Events successfully")
                .timeStamp(Instant.now())
                .payload(eventService.getAllEvents(page, size))
                .build();
        return response;
    }

    @PostMapping
    public ResponseEntity<ApiRespnse<Event>> createEvent(@Valid @RequestBody EventRequest eventRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiRespnse.<Event>builder()
                        .sucess(true)
                        .status(201)
                        .message("Event created successfully!")
                        .timeStamp(Instant.now())
                        .payload(eventService.createEvent(eventRequest))
                        .build()
        );
    }

    @PutMapping("{eventId}")
    public ResponseEntity<ApiRespnse<Event>> updateEventById(@PathVariable @Positive(message = "Event id must greater than 0") Integer eventId, @RequestBody EventRequest eventRequest){

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiRespnse.<Event>builder()
                        .sucess(true)
                        .status(200)
                        .message("Event updated successfully!")
                        .timeStamp(Instant.now())
                        .payload(eventService.updateEventById(eventId, eventRequest))
                        .build()
        );
    }

    @GetMapping("{eventId}")
    public ResponseEntity<ApiRespnse<Event>> getEventById(@PathVariable @Positive(message = "Event id must greater than 0") Integer eventId){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiRespnse.<Event>builder()
                        .sucess(true)
                        .status(200)
                        .message("Retrieved event with id " + eventId + " successfully")
                        .timeStamp(Instant.now())
                        .payload(eventService.getEventById(eventId))
                        .build()
        );
    }

    @DeleteMapping("{eventId}")
    public ResponseEntity<ApiRespnse<Void>> deleteEventById(@PathVariable @Positive(message = "Event id must greater than 0") Integer eventId){
        eventService.deleteEventById(eventId);

        return ResponseEntity.status(HttpStatus.OK).body(
                ApiRespnse.<Void>builder()
                        .sucess(true)
                        .status(200)
                        .message("Deleted event with id " + eventId + " successfully")
                        .timeStamp(Instant.now())
                        .payload(null)
                        .build()
        );
    }


}
