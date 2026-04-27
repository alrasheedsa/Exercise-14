package org.example.eventsystemvalidation.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class EventModel {

    @NotNull(message = "Id cant be null")
    @Min(value = 2, message = "Id must be more than 2")
    private int id;

    @NotEmpty(message = "Description cant be empty")
    @Size(min = 15, message = "Description length must be more than 15")
    private String description;

    @NotNull(message = "Capacity cant be null")
    @Min(value = 25, message = "Capacity must be more than 25")
    private int capacity;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @FutureOrPresent(message = "Start date must be in the future or present")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @FutureOrPresent(message = "End date must be in the future or present")
    private LocalDate endDate;
}