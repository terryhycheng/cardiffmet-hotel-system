package com.terryhycheng.hotel;

import java.util.List;

public class HotelSystem {
    private List<Booking> bookings;
    private List<Staff> staff;
    private List<RoomCategory> roomCategories;
    private List<Room> rooms;
    private Staff currentStaff;
    private ReportGenerator reportGenerator;
    private BookingRepository bookingRepository;

    public void login(String username, String password) {
    }

    public void checkIn(Guest guest, String roomNo) {
    }

    public void checkOut(String passportNo, String roomNo) {
    }

    public List<Booking> searchBookings(String keyword) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public void updateBooking(Booking booking) {
    }

    public void deleteBooking(String bookingId) {
    }

    public void addRoomCategory(RoomCategory category) {
    }

    public void updateRoomCategory(RoomCategory category) {
    }

    public void showReports() {
    }
}
