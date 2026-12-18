package com.terryhycheng.hotel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Booking {
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private BigDecimal paymentAmount;
    private Guest guest;
    private PaymentStatus paymentStatus;
    private Room room;

    public boolean isActive() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public int calculateDuration() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public void checkOut(LocalDateTime time, BigDecimal nightlyPrice) {
    }
}
