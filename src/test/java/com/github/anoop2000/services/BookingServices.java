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
    public Response putBooking(BookingModel bm, String cookies,String id){
        return putRequest(bm,endpoint+"/{id}",id,cookies);
    }
    public Response deleteBooking(String bookingId,String token){
        return deleteRequest(bookingId,token,endpoint+"/{id}");
    }
}
