package com.example.tickets.booking;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record BookingRequest(@NotNull Long eventId,
                              @NotBlank @Size(min = 2, max = 100) String customerName,
                              @NotNull @Min(1) @Max(10) Integer tickets) {
}
