package com.hrd.hw3springbasicrestapi02.repository;

import com.hrd.hw3springbasicrestapi02.model.Attendee;
import com.hrd.hw3springbasicrestapi02.model.dto.request.AttendeeRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AttendeeRepository {

    @Results(id = "attendeeMapper", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email")
    })
    @Select("""
        SELECT * FROM attendees
        LIMIT #{size}
        OFFSET (#{page}-1) * #{size}
    """)
    List<Attendee> findAllAttendees(Integer page, Integer size);

    @ResultMap("attendeeMapper")
    @Select("""
        INSERT INTO attendees(attendee_name, email)
        VALUES (#{req.attendeeName}, #{req.email})
        RETURNING *;
    """)
    Attendee saveAttendee(@Param("req") AttendeeRequest attendeeRequest);

    @ResultMap("attendeeMapper")
    @Select("""
        SELECT * FROM attendees
        WHERE attendee_id = #{attendeeId};
    """)
    Attendee findAttendeeById(Integer attendeeId);

    @ResultMap("attendeeMapper")
    @Select("""
        SELECT * FROM attendees
        WHERE email = #{email};
    """)
    Attendee findAttendeeByEmail(String email);

    @ResultMap("attendeeMapper")
    @Delete("""
        DELETE FROM attendees
        WHERE attendee_id = #{attendeeId};
    """)
    int deleteAttendeeById(int attendeeId);

    @ResultMap("attendeeMapper")
    @Select("""
        UPDATE attendees
        SET attendee_name = #{req.attendeeName},
            email = #{req.email}
        WHERE attendee_id = #{attendeeId}
        RETURNING *;
    """)
    Attendee updateAttendeeById(Integer attendeeId, @Param("req") AttendeeRequest attendeeRequest);
}
