package org.example.ProjectTrackerSystemValidation.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProjectModel {

    @NotNull(message = "ID cant be null")
    @Min(value = 3, message = "ID must be more than 2")
    private int id;

    @NotEmpty(message = "Title cant be empty")
    @Size(min = 8, max = 20, message = "Title must be between 8 and 20 char")
    private String title;

    @NotEmpty(message = "Description cant be empty")
    @Size(min = 15, max = 100, message = "Description must be between 15 and 100 char")
    private String description;

    @NotEmpty(message = "Status cant be empty")
    @Pattern(regexp = "^(Not Started|in Progress|Completed)$", message = "Status must be 'Not Started', 'in Progress', or 'Completed' only")
    private String status;

    @NotEmpty(message = "Company Name cant be empty")
    @Size(min = 6, max = 30, message = "Company Name must be between 6 and 30 char")
    private String companyName;
}