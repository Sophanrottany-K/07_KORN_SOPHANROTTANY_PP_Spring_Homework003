package com.hrd.hw3springbasicrestapi02.repository;

import com.hrd.hw3springbasicrestapi02.model.Attendee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EventAttendeeRepository {



    @Result(property = "attendeeId",column = "attendee_id")
    @Result(property ="attendeeName", column = "attendee_name")
    @Select("""
        SELECT * 
        FROM attendees a
                 INNER JOIN event_attendee ea 
                 ON a.attendee_id = ea.attendee_id
        WHERE event_id = #{eventId};  
    """)
    List<Attendee> findAllAttendeesByEventId(Integer eventId);

    @Result(property = "eventId", column = "event_id")
    @Result(property = "attendeeId", column = "attendee_id")
    @Insert("""
        INSERT INTO event_attendee(event_id, attendee_id)
        VALUES (#{eventId}, #{attendeeId});
    """)
    void saveEventAttendee(Integer eventId, Integer attendeeId);


    @Result(property = "eventId", column = "event_id")
    @Result(property = "attendeeId", column = "attendee_id")
    @Update("""
        UPDATE event_attendee
        SET event_id = #{eventId},
            attendee_id = #{attendeeId};      
    """)
    void updateEventAttendee(Integer eventId, Integer attendeeId);
}
