package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService service;

    @InjectMocks
    private ProjetController controller;

    private ProjetDTO dto() {
        return new ProjetDTO(1L, "DevOps");
    }

    @Test
    void addConvertsDtoAndReturnsResult() {
        when(service.addProjet(any(Projet.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(1L, controller.addProjet(dto()).getId());
    }

    @Test
    void updateConvertsDtoAndReturnsResult() {
        when(service.updateProjet(any(Projet.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(1L, controller.updateProjet(dto()).getId());
    }

    @Test
    void deleteCallsService() {
        controller.deleteProjet(1L);

        verify(service).deleteProjet(1L);
    }

    @Test
    void getByIdReturnsResult() {
        Projet projet = new Projet();
        when(service.getProjetById(1L)).thenReturn(projet);

        assertSame(projet, controller.getProjetById(1L));
    }

    @Test
    void getAllReturnsList() {
        when(service.getAllProjets()).thenReturn(List.of(new Projet()));

        assertEquals(1, controller.getAllProjets().size());
    }
}
