package com.example.Alumni.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.anyList;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.Alumni.Repository.AlumniRepository;
import com.example.Alumni.client.PhantomBusterClient;
import com.example.Alumni.dto.AlumniRequestDTO;
import com.example.Alumni.dto.AlumniResponseDTO;
import com.example.Alumni.services.AlumniServiceImpl;

class AlumniServiceTest {

    @Mock
    private PhantomBusterClient phantomBusterClient;

    @Mock
    private AlumniRepository alumniRepository;

    @InjectMocks
    private AlumniServiceImpl alumniService;

    // Initialize mocks
    public AlumniServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSearchAndSaveAlumni() {

        // Arrange
        AlumniRequestDTO request = new AlumniRequestDTO();
        request.setUniversity("VIT-AP");
        request.setDesignation("Software Engineer");

        List<AlumniResponseDTO> mockList = List.of(
                AlumniResponseDTO.builder()
                        .name("John")
                        .build()
        );

        when(phantomBusterClient.searchAlumni(request))
                .thenReturn(mockList);

        // Act
        List<AlumniResponseDTO> result =
                alumniService.searchAndSaveAlumni(request);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());

        verify(alumniRepository).saveAll(anyList());
    }
}
