package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService service;

    @InjectMocks
    private ProjetDetailleController controller;

    private ProjetDetailleDTO dto() {
        return new ProjetDetailleDTO(1L, "Desc", "Java", 100.0, LocalDate.of(2026, 1, 1));
    }

    @Test
    void addConvertsDtoAndReturnsResult() {
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(1L, controller.addProjetDetaille(dto()).getId());
    }

    @Test
    void updateConvertsDtoAndReturnsResult() {
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(1L, controller.updateProjetDetaille(dto()).getId());
    }

    @Test
    void deleteCallsService() {
        controller.deleteProjetDetaille(1L);

        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getByIdReturnsResult() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(service.getProjetDetailleById(1L)).thenReturn(projetDetaille);

        assertSame(projetDetaille, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAllReturnsList() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, controller.getAllProjetsDetailles().size());
    }

    @Test
    void getByProjetReturnsList() {
        when(service.getProjetDetaillesByProjet(7L)).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, controller.getProjetDetaillesByProjet(7L).size());
    }

    @Test
    void assignToProjetReturnsResult() {
        ProjetDetaille detail = new ProjetDetaille();
        when(service.assignProjetDetailleToProjet(1L, 7L)).thenReturn(detail);

        assertSame(detail, controller.assignProjetDetailleToProjet(1L, 7L));
    }
}
