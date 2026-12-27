package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.dto.EntrepriseDTO;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService service;

    @InjectMocks
    private EquipeController controller;

    private EquipeDTO dto() {
        return new EquipeDTO(1L, "Alpha", "Backend", null);
    }

    @Test
    void addConvertsDtoAndReturnsResult() {
        when(service.addEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(1L, controller.addEquipe(dto()).getId());
    }

    @Test
    void updateConvertsDtoAndReturnsResult() {
        when(service.updateEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        assertEquals(1L, controller.updateEquipe(dto()).getId());
    }

    @Test
    void deleteCallsService() {
        controller.deleteEquipe(1L);

        verify(service).deleteEquipe(1L);
    }

    @Test
    void getByIdReturnsResult() {
        Equipe equipe = new Equipe();
        when(service.getEquipeById(1L)).thenReturn(equipe);

        assertSame(equipe, controller.getEquipeById(1L));
    }

    @Test
    void getAllReturnsList() {
        when(service.getAllEquipes()).thenReturn(List.of(new Equipe()));

        assertEquals(1, controller.getAllEquipes().size());
    }

    @Test
    void addKeepsTheEntrepriseOfTheDto() {
        when(service.addEquipe(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));
        EquipeDTO withEntreprise = new EquipeDTO(1L, "Alpha", "Backend",
                new EntrepriseDTO(5L, "Esprit", "Tunis"));

        Equipe result = controller.addEquipe(withEntreprise);

        assertEquals(5L, result.getEntreprise().getId());
    }

    @Test
    void getByEntrepriseReturnsList() {
        when(service.getEquipesByEntreprise(5L)).thenReturn(List.of(new Equipe()));

        assertEquals(1, controller.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignToEntrepriseReturnsResult() {
        Equipe equipe = new Equipe();
        when(service.assignEquipeToEntreprise(1L, 5L)).thenReturn(equipe);

        assertSame(equipe, controller.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignToProjetReturnsResult() {
        Equipe equipe = new Equipe();
        when(service.assignEquipeToProjet(1L, 7L)).thenReturn(equipe);

        assertSame(equipe, controller.assignEquipeToProjet(1L, 7L));
    }
}
