package com.github.anoop2000.model.response;

import com.github.anoop2000.model.util.BookingModel;

public class PostBookingResponse {
    int bookingid;

    BookingModel booking;

    public int getBookingid() {
        return bookingid;
    }

    public void setBookingid(int bookingid) {
        this.bookingid = bookingid;
    }

    public BookingModel getBooking() {
        return booking;
    }

    public void setBooking(BookingModel booking) {
        this.booking = booking;
    }

    @Override
    public String toString() {
        return "PostBookingResponse{" +
                "id=" + bookingid +
                ", booking=" + booking +
                '}';
    }
}
