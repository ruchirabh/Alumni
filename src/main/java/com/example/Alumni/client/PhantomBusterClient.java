package com.example.Alumni.client;

import org.springframework.http.MediaType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.Alumni.dto.AlumniRequestDTO;
import com.example.Alumni.dto.AlumniResponseDTO;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;


@Component
@RequiredArgsConstructor
public class PhantomBusterClient {

    @Value("${phantombuster.api.key}")
    private String apiKey;

    @Value("${phantombuster.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<AlumniResponseDTO> searchAlumni(AlumniRequestDTO request) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Phantombuster-Key-1", apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("university", request.getUniversity());
        body.put("designation", request.getDesignation());
        body.put("passoutYear", request.getPassoutYear());

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(apiUrl, entity, String.class);

        // TODO: Parse JSON response properly
        // For assignment, simulate response

        return List.of(
                AlumniResponseDTO.builder()
                        .name("Pujitha")
                        .currentRole("Software Engineer")
                        .university(request.getUniversity())
                        .location("Hyderabad")
                        .linkedinHeadline("Software Engineer at Cognizant")
                        .passoutYear(2024)
                        .build()
        );
    }
}
