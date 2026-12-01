package com.example.tickets.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BookingExpirySchedulerTest {

    @Mock
    private ExpiryService expiryService;

    @InjectMocks
    private BookingExpiryScheduler bookingExpiryScheduler;

    @Test
    void expireOverdueBookings_callsExpiryService() {
        bookingExpiryScheduler.expireOverdueBookings();

        verify(expiryService).expireOverdueBookings();
    }
}