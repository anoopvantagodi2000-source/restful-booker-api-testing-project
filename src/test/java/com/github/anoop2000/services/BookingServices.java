package com.github.anoop2000.services;

import com.github.anoop2000.model.util.BookingModel;
import io.restassured.response.Response;

public class BookingServices extends BaseService {
    private static final String endpoint = "/booking";

    public Response getBookings(){
        return getRequest(endpoint);
    }
    public Response getBookingById(int id){
        return getRequest(endpoint+"/{id}",id);
    }
    public Response postBooking(BookingModel bm){
        return postRequest(bm,endpoint);
    }
}
