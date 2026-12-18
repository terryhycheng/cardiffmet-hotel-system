package com.terryhycheng.hotel;

import org.junit.Test;

public class HotelSystemTest {
    @Test
    public void tc01DeniesUnauthorizedAdminAccess() {
        // TODO: Check the retry message for a wrong manager password and deny access as staff or after logout.
    }

    @Test
    public void tc02RejectsCheckInForUnknownRoom() {
        // TODO: Attempt check-in with an unknown room number and verify it is rejected.
    }

    @Test
    public void tc04FindsExistingBookingByRoomNumber() {
        // TODO: Search by a known room number and verify the returned bookings match.
    }
}
