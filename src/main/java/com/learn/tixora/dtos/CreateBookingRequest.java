package com.learn.tixora.dtos;

import java.util.List;

import lombok.Data;

@Data
public class CreateBookingRequest {

    private Integer showId;
    private Integer userId;
    private List<Integer> seatIds;
    private Integer totalAmount;

}