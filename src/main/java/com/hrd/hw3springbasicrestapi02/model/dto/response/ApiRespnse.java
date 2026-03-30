package com.hrd.hw3springbasicrestapi02.model.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiRespnse <T> {

    private boolean sucess;
    private String message;
    private int status;
    private Instant timeStamp;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T payload;
}
