package com.example.Alumni.services;

import java.util.List;

import com.example.Alumni.dto.AlumniRequestDTO;
import com.example.Alumni.dto.AlumniResponseDTO;

public interface AlumniService {

    List<AlumniResponseDTO> searchAndSaveAlumni(AlumniRequestDTO request);

    List<AlumniResponseDTO> getAllAlumni();
}
