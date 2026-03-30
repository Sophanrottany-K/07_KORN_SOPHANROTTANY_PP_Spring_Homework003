package com.hrd.hw3springbasicrestapi02.repository;

import com.hrd.hw3springbasicrestapi02.model.Venue;
import com.hrd.hw3springbasicrestapi02.model.dto.request.VenueRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface VenueRepository {

    @Results(id="venueMapper", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name")
    })
    @Select("""
    SELECT * FROM venues
    LIMIT #{size}
    OFFSET (#{page}-1) * #{size}
    """)
    List<Venue> findAllVenues(Integer page, Integer size);

    @ResultMap("venueMapper")
    @Select("""
        INSERT INTO venues(venue_name, location)
        VALUES (#{req.venueName},#{req.location})
        RETURNING *;
    """)
    Venue saveVenue(@Param("req")VenueRequest venueRequest);

    @ResultMap("venueMapper")
    @Select("""
        SELECT * FROM venues
        WHERE venue_id = #{venueId};
    """)
    Venue findVenueById(Integer venueId);


    @ResultMap("venueMapper")
    @Select("""
        SELECT * FROM venues
        WHERE venue_name = #{venueName};
    """)
    Venue findVenueByName(String venueName);

    @ResultMap("venueMapper")
    @Delete("""
        DELETE FROM venues
        WHERE venue_id = #{venueId};
    """)
    int deleteVenueById(int venueId);


    @ResultMap("venueMapper")
    @Select("""
        UPDATE venues
        SET venue_name = #{req.venueName},
            location = #{req.location}
        WHERE venue_id = #{venueId}
        RETURNING *;
    """)
    Venue updateVenueById(Integer venueId, @Param("req") VenueRequest venueRequest);
}
