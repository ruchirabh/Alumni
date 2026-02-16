package com.example.Alumni.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Alumni.dto.AlumniRequestDTO;
import com.example.Alumni.dto.AlumniResponseDTO;
import com.example.Alumni.dto.ApiResponse;
import com.example.Alumni.services.AlumniService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/alumni")
@RequiredArgsConstructor
public class AlumniController {

    private final AlumniService alumniService;

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<List<AlumniResponseDTO>>> searchAlumni(
            @Valid @RequestBody AlumniRequestDTO request) {

        List<AlumniResponseDTO> result =
                alumniService.searchAndSaveAlumni(request);

        return ResponseEntity.ok(
                new ApiResponse<>("success", result)
        );
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<AlumniResponseDTO>>> getAll() {

        return ResponseEntity.ok(
                new ApiResponse<>("success", alumniService.getAllAlumni())
        );
    }
}
	