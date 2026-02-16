package com.example.Alumni.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AlumniRequestDTO {

    @NotBlank
    private String university;

    @NotBlank
    private String designation;

    private Integer passoutYear;
}