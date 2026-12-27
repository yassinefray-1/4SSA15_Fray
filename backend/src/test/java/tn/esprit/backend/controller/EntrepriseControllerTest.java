package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService service;

    @InjectMocks
    private EntrepriseController controller;

    private EntrepriseDTO dto() {
        return new EntrepriseDTO(1L, "Esprit", "Tunis");
    }

    @Test
    void addConvertsDtoAndReturnsResult() {
        when(service.addEntreprise(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(1L, controller.addEntreprise(dto()).getId());
    }

    @Test
    void updateConvertsDtoAndReturnsResult() {
        when(service.updateEntreprise(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(1L, controller.updateEntreprise(dto()).getId());
    }

    @Test
    void deleteCallsService() {
        controller.deleteEntreprise(1L);

        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getByIdReturnsResult() {
        Entreprise entreprise = new Entreprise();
        when(service.getEntrepriseById(1L)).thenReturn(entreprise);

        assertSame(entreprise, controller.getEntrepriseById(1L));
    }

    @Test
    void getAllReturnsList() {
        when(service.getAllEntreprises()).thenReturn(List.of(new Entreprise()));

        assertEquals(1, controller.getAllEntreprises().size());
    }
}
