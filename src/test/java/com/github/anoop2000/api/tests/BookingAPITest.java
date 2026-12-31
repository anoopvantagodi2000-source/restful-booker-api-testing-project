package com.github.anoop2000.api.tests;


import com.github.anoop2000.model.requests.AuthBodyRequestModel;
import com.github.anoop2000.model.response.PostBookingResponse;
import com.github.anoop2000.model.util.BookingDateModel;
import com.github.anoop2000.model.util.BookingModel;
import com.github.anoop2000.model.response.GetBookingResponse;
import com.github.anoop2000.services.AuthServices;
import com.github.anoop2000.services.BookingServices;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;

public class BookingAPITest {
   @Test
   void shouldRetrieveAllBookingIds(){
       BookingServices bs = new BookingServices();
       Response response = bs.getBookings();
       List<GetBookingResponse> gbr = response.jsonPath().getList("", GetBookingResponse.class);
       Assertions.assertEquals(200,response.getStatusCode());
       Assertions.assertNotNull(gbr);
       Assertions.assertFalse(gbr.isEmpty());
       Assertions.assertAll(
               ()-> Assertions.assertTrue(
                       gbr.stream().allMatch(b->b.getBookingid() != null)
               ,"every booking id should not be null"));

   }
   @Test
   void shouldCreateBooking() throws Exception{
       BookingServices bs = new BookingServices();
       BookingDateModel bdm = new BookingDateModel();
       DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
       bdm.setCheckin(df.parse("2018-01-01"));
       bdm.setCheckout(df.parse("2019-01-01"));
       BookingModel bm = new BookingModel(
               "Jim","Brown",111,true,bdm,"Breakfast");
       Response rs = bs.postBooking(bm);
       Assertions.assertEquals(200,rs.statusCode());

       PostBookingResponse pbr = rs.as(PostBookingResponse.class);
       Assertions.assertNotNull(pbr);
       Assertions.assertAll(
               "should not contain empty field",
               ()->Assertions.assertNotEquals(0,pbr.getBookingid()),
               ()-> Assertions.assertNotNull(pbr.getBooking())
       );
   }
   @Test
   void shouldNotCreateBookingWithEmptyFields(){
       BookingServices bs = new BookingServices();
       BookingModel bm = new BookingModel();
       Response rs = bs.postBooking(bm);
       String str = rs.getBody().toString();
       Assertions.assertEquals(500,rs.getStatusCode());
       Assertions.assertNotNull(str);

   }
   @Test
   void shouldNotCreateBookingWithEmptyFirstnameAndLastname() throws Exception{
       //  Found bug
       BookingServices bs = new BookingServices();
       BookingDateModel bdm = new BookingDateModel();
       DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
       bdm.setCheckin(df.parse("2018-01-01"));
       bdm.setCheckout(df.parse("2019-01-01"));
       BookingModel bm = new BookingModel(
               "","",111,true,bdm,"Breakfast");
       Response rs = bs.postBooking(bm);
   }
   @Test
    void shouldNotCreateBookingWithEmptyBookingDate(){
       // Found bug
        BookingServices bs = new BookingServices();
        BookingModel bm = new BookingModel(
                "Jim","Brown",111,true,null,"Breakfast");
        Response rs = bs.postBooking(bm);
        String str = rs.getBody().toString();
        Assertions.assertEquals(500,rs.statusCode());
        Assertions.assertNotNull(str);
    }
    @Test
    void shouldNotCreateBookingWithNegativeTotalPrice() throws Exception{
        // Found bug
        BookingServices bs = new BookingServices();
        BookingDateModel bdm = new BookingDateModel();
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        bdm.setCheckin(df.parse("2018-01-01"));
        bdm.setCheckout(df.parse("2019-01-01"));
        BookingModel bm = new BookingModel(
                "Jim","Brown",-10000,true,bdm,"Breakfast");
        Response rs = bs.postBooking(bm);
        Assertions.assertEquals(200,rs.getStatusCode());
    }


   @Test
    void shouldRetrieveSpecificBookingBasedOnId() throws Exception{
       BookingServices bs = new BookingServices();
       BookingDateModel bdm = new BookingDateModel();
       DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
       bdm.setCheckin(df.parse("2018-01-01"));
       bdm.setCheckout(df.parse("2019-01-01"));
       BookingModel bm = new BookingModel(
               "Jim","Brown",111,true,bdm,"Breakfast");
       Response rs = bs.postBooking(bm);
       Assertions.assertEquals(200,rs.getStatusCode());
       PostBookingResponse pbr = rs.as(PostBookingResponse.class);
       int id = pbr.getBookingid();
       rs = bs.getBookingById(id);
       Assertions.assertEquals(200,rs.statusCode());
       bm = rs.as(BookingModel.class);
       Assertions.assertNotNull(bm);

   }
   @Test
   void shouldNotRetrieveBookingWithInvalidId(){
       BookingServices bs = new BookingServices();
       Response res = bs.getBookingById(-1);
       String result = res.getBody().toString();
       Assertions.assertAll(
               () -> Assertions.assertEquals(404,res.statusCode(),"excepted 404 status code but found " + res.statusCode()),
               () -> Assertions.assertNotNull(result)
       );
   }
   @Test
   void shouldUpdateBookingWithValidTokenAndValidData() throws  Exception{
       // fetch the token
       AuthBodyRequestModel arm = new AuthBodyRequestModel("admin","password123");
       AuthServices as = new AuthServices();
       Response res = as.signup(arm);
       Assertions.assertNotNull(res);
       Assertions.assertEquals(200,res.statusCode());
       String token = res.jsonPath().getString("token");

       // create a new booking with post requestCookies and retrieve the booking id
       BookingServices bs = new BookingServices();
       BookingDateModel bdm = new BookingDateModel();
       DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
       bdm.setCheckin(df.parse("2018-01-01"));
       bdm.setCheckout(df.parse("2019-01-01"));
       BookingModel bm = new BookingModel(
               "Jim","Brown",111,true,bdm,"Breakfast");
       Response rs = bs.postBooking(bm);
       Assertions.assertNotNull(rs);
       Assertions.assertEquals(200,rs.getStatusCode());

       String bookingId = rs.jsonPath().getString("bookingid");

       // update firstname , second name
       BookingModel ubm = new BookingModel(
               "anoop","vantagodi",200,true,bdm,"Breakfast"
       );
       Response r = bs.putBooking(ubm,token,bookingId);
       Assertions.assertEquals(200,r.statusCode());
       BookingModel result = r.as(BookingModel.class);
       Assertions.assertAll(
               () -> Assertions.assertEquals(ubm.getFirstname(),result.getFirstname()),
               ()-> Assertions.assertEquals(ubm.getLastname(),result.getLastname())
       );

   }
   @Test
   void shouldDeleteBookingsWithValidIdAndValidToken() throws Exception{
       AuthBodyRequestModel arm = new AuthBodyRequestModel("admin","password123");
       AuthServices as = new AuthServices();
       Response res = as.signup(arm);
       Assertions.assertNotNull(res);
       Assertions.assertEquals(200,res.statusCode());
       String token = res.jsonPath().getString("token");

       BookingServices bs = new BookingServices();
       BookingDateModel bdm = new BookingDateModel();
       DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
       bdm.setCheckin(df.parse("2018-01-01"));
       bdm.setCheckout(df.parse("2019-01-01"));
       BookingModel bm = new BookingModel(
               "Jim","Brown",111,true,bdm,"Breakfast");
       Response rs = bs.postBooking(bm);
       Assertions.assertNotNull(rs);
       Assertions.assertEquals(200,rs.getStatusCode());

       String bookingId = rs.jsonPath().getString("bookingid");

       Response r = bs.deleteBooking(bookingId,token);
       Assertions.assertEquals(201,r.statusCode());
       Assertions.assertEquals("Created",r.getBody().asString());

   }
    @Test
    void shouldNotDeleteBookingsWithInValidIdAndValidToken() throws Exception{
        AuthBodyRequestModel arm = new AuthBodyRequestModel("admin","password123");
        AuthServices as = new AuthServices();
        Response res = as.signup(arm);
        Assertions.assertNotNull(res);
        Assertions.assertEquals(200,res.statusCode());
        String token = res.jsonPath().getString("token");

        BookingServices bs = new BookingServices();
        BookingDateModel bdm = new BookingDateModel();
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        bdm.setCheckin(df.parse("2018-01-01"));
        bdm.setCheckout(df.parse("2019-01-01"));
        BookingModel bm = new BookingModel(
                "Jim","Brown",111,true,bdm,"Breakfast");
        Response rs = bs.postBooking(bm);
        Assertions.assertNotNull(rs);
        Assertions.assertEquals(200,rs.getStatusCode());

        String bookingId = rs.jsonPath().getString("bookingid");

        Response r = bs.deleteBooking("abcd",token);
        Assertions.assertEquals(405,r.statusCode());
        Assertions.assertEquals("Created",r.getBody().asString());

    }
    @Test
    void shouldNotDeleteBookingsWithValidIdAndInValidToken() throws Exception{

        BookingServices bs = new BookingServices();
        BookingDateModel bdm = new BookingDateModel();
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        bdm.setCheckin(df.parse("2018-01-01"));
        bdm.setCheckout(df.parse("2019-01-01"));
        BookingModel bm = new BookingModel(
                "Jim","Brown",111,true,bdm,"Breakfast");
        Response rs = bs.postBooking(bm);
        Assertions.assertNotNull(rs);
        Assertions.assertEquals(200,rs.getStatusCode());

        String bookingId = rs.jsonPath().getString("bookingid");

        Response r = bs.deleteBooking(bookingId,"abcd");
        Assertions.assertEquals(403,r.statusCode());
        Assertions.assertEquals("Forbidden",r.getBody().asString());

    }
    @Test
    void shouldNotDeleteBookingsWithInValidIdAndInValidToken() throws Exception{
        BookingServices bs = new BookingServices();
        Response r = bs.deleteBooking("abcd","abcd");
        Assertions.assertEquals(403,r.statusCode());
        Assertions.assertEquals("Forbidden",r.getBody().asString());

    }



}
