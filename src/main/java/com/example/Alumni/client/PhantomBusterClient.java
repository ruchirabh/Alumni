package com.example.Alumni.client;

import org.springframework.http.MediaType;
import org.springframework.http.HttpMethod;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.example.Alumni.dto.AlumniRequestDTO;
import com.example.Alumni.dto.AlumniResponseDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<AlumniResponseDTO> searchAlumni(AlumniRequestDTO request) {
        List<AlumniResponseDTO> alumniList = new ArrayList<>();
        
        try {
            String agentId = extractAgentId(apiUrl);
            String v1Url = "https://api.phantombuster.com/api/v1/agent/" + agentId + "/output";
            
            HttpHeaders headers = new HttpHeaders();
            headers.set("X-Phantombuster-Key", apiKey);
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<String> response = restTemplate.exchange(v1Url, HttpMethod.GET, entity, String.class);
            
            JsonNode rootNode = objectMapper.readTree(response.getBody());
            
            if (rootNode.has("data") && rootNode.get("data").has("output")) {
                String output = rootNode.get("data").get("output").asText();
                String csvUrl = extractCsvUrl(output);
                
                if (csvUrl != null) {
                    ResponseEntity<String> csvResponse = restTemplate.getForEntity(csvUrl, String.class);
                    alumniList = parseCsvData(csvResponse.getBody(), request);
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error fetching alumni data: " + e.getMessage());
        }
        
        return alumniList;
    }
    
    private String extractAgentId(String url) {
        int idIndex = url.indexOf("id=");
        if (idIndex != -1) {
            return url.substring(idIndex + 3);
        }
        return "";
    }
    
    private String extractCsvUrl(String output) {
        String searchStr = "result.csv";
        int index = output.indexOf(searchStr);
        if (index != -1) {
            int start = output.lastIndexOf("https://", index);
            if (start != -1) {
                int end = output.indexOf("\\r", start);
                if (end == -1) end = output.indexOf("\n", start);
                if (end == -1) end = start + 200;
                String url = output.substring(start, Math.min(end, output.length()));
                return url.trim();
            }
        }
        return null;
    }
    
    private List<AlumniResponseDTO> parseCsvData(String csvData, AlumniRequestDTO request) {
        List<AlumniResponseDTO> list = new ArrayList<>();
        String[] lines = csvData.split("\n");
        
        if (lines.length < 2) return list;
        
        String[] headers = lines[0].split(",");
        int fullNameIndex = findHeaderIndex(headers, "fullName", "Full Name");
        int headlineIndex = findHeaderIndex(headers, "headline", "Headline");
        int locationIndex = findHeaderIndex(headers, "location", "Location");
        
        for (int i = 1; i < lines.length; i++) {
            String[] values = lines[i].split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
            
            if (values.length > Math.max(fullNameIndex, Math.max(headlineIndex, locationIndex))) {
                String fullName = cleanCsvValue(values[fullNameIndex]);
                String headline = headlineIndex >= 0 && headlineIndex < values.length ? cleanCsvValue(values[headlineIndex]) : "";
                String location = locationIndex >= 0 && locationIndex < values.length ? cleanCsvValue(values[locationIndex]) : "";
                
                if (!fullName.isEmpty()) {
                    AlumniResponseDTO alumni = AlumniResponseDTO.builder()
                        .name(fullName)
                        .currentRole(request.getDesignation())
                        .university(request.getUniversity())
                        .location(location)
                        .linkedinHeadline(headline)
                        .passoutYear(request.getPassoutYear())
                        .build();
                    list.add(alumni);
                }
            }
        }
        
        return list;
    }
    
    private int findHeaderIndex(String[] headers, String... names) {
        for (int i = 0; i < headers.length; i++) {
            String header = headers[i].trim().replaceAll("\"", "");
            for (String name : names) {
                if (header.equalsIgnoreCase(name)) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    private String cleanCsvValue(String value) {
        return value.trim().replaceAll("^\"|\"$", "");
    }
}
