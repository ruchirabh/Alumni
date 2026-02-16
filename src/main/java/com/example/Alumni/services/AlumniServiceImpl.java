package com.example.Alumni.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Alumni.Repository.AlumniRepository;
import com.example.Alumni.client.PhantomBusterClient;
import com.example.Alumni.dto.AlumniRequestDTO;
import com.example.Alumni.dto.AlumniResponseDTO;
import com.example.Alumni.entity.Alumni;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlumniServiceImpl implements AlumniService {

    private final PhantomBusterClient phantomBusterClient;
    private final AlumniRepository alumniRepository;

    @Override
    public List<AlumniResponseDTO> searchAndSaveAlumni(AlumniRequestDTO request) {

        List<AlumniResponseDTO> alumniList =
                phantomBusterClient.searchAlumni(request);

        List<Alumni> entities = alumniList.stream()
                .map(dto -> Alumni.builder()
                        .name(dto.getName())
                        .currentRole(dto.getCurrentRole())
                        .university(dto.getUniversity())
                        .location(dto.getLocation())
                        .linkedinHeadline(dto.getLinkedinHeadline())
                        .passoutYear(dto.getPassoutYear())
                        .build())
                .toList();

        alumniRepository.saveAll(entities);

        return alumniList;
    }

    @Override
    public List<AlumniResponseDTO> getAllAlumni() {

        return alumniRepository.findAll()
                .stream()
                .map(alumni -> AlumniResponseDTO.builder()
                        .name(alumni.getName())
                        .currentRole(alumni.getCurrentRole())
                        .university(alumni.getUniversity())
                        .location(alumni.getLocation())
                        .linkedinHeadline(alumni.getLinkedinHeadline())
                        .passoutYear(alumni.getPassoutYear())
                        .build())
                .toList();
    }
}
