package com.hrd.hw3springbasicrestapi02.repository;

import com.hrd.hw3springbasicrestapi02.model.Event;
import com.hrd.hw3springbasicrestapi02.model.dto.request.EventRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EventRepository {


    @Results(id ="eventMapper", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venue", column = "venue_id",
                one = @One(select ="com.hrd.hw3springbasicrestapi02.repository.VenueRepository.findVenueById" )
            ),
            @Result(property = "attendees",column = "event_id",
                many = @Many(select = "com.hrd.hw3springbasicrestapi02.repository.EventAttendeeRepository.findAllAttendeesByEventId")
            )

    })
    @Select("""
        INSERT INTO events(event_name, event_date, venue_id) 
        VALUES (#{req.eventName},#{req.eventDate}, #{req.venueId})
        RETURNING *;
    """)
    Event saveEvent( @Param("req") EventRequest eventRequest);

    @ResultMap("eventMapper")
    @Select("""
        SELECT * FROM events
        WHERE event_id = #{eventId};
    """)
    Event findEventById(Integer eventId);


    @ResultMap("eventMapper")
    @Select("""
        SELECT * FROM events
        WHERE event_name = #{eventName};
    """)
    Event findEventByName(String eventName);

    @ResultMap("eventMapper")
    @Select("""
        SELECT * FROM events
        LIMIT #{size}
        OFFSET (#{page}-1) * #{size}
    """)
    List<Event> findAllEvent(Integer page, Integer size);


    @Result(property = "eventId", column = "event_id")
    @Result(property = "eventName", column = "event_name")
    @Result(property = "eventDate", column = "event_date")
    @Result(property = "venue", column = "venue_id",
            one = @One(select ="com.hrd.hw3springbasicrestapi02.repository.VenueRepository.findVenueById" )
    )
    @Result(property = "attendeeIds",column = "event_id",
            many = @Many(select = "com.hrd.hw3springbasicrestapi02.repository.EventAttendeeRepository.findAllAttendeesByEventId")
    )
    @Select("""
        UPDATE events
        SET event_name= #{req.eventName},
            event_date = #{req.eventDate},
            venue_id= #{req.venueId}
        WHERE event_id= #{eventId}
        RETURNING *;
    """)
    Event updateEventById(Integer eventId, @Param("req")EventRequest eventRequest);



    @Result(property = "eventId", column = "event_id")
    @Delete("""
        DELETE FROM events
        WHERE event_id = #{eventId};
    """)
    int deleteEventById(Integer eventId);
}
