package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl service;

    private Equipe sample() {
        Equipe e = new Equipe();
        e.setId(1L);
        e.setNom("Equipe Alpha");
        e.setSpecialite("Backend");
        return e;
    }

    @Test
    void addEquipeSavesAndReturnsIt() {
        Equipe e = sample();
        when(equipeRepository.save(any(Equipe.class))).thenReturn(e);

        assertEquals("Equipe Alpha", service.addEquipe(e).getNom());
        verify(equipeRepository).save(e);
    }

    @Test
    void updateEquipeSavesAndReturnsIt() {
        Equipe e = sample();
        e.setSpecialite("DevOps");
        when(equipeRepository.save(any(Equipe.class))).thenReturn(e);

        assertEquals("DevOps", service.updateEquipe(e).getSpecialite());
    }

    @Test
    void deleteEquipeCallsRepository() {
        service.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeByIdReturnsEquipeWhenFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(sample()));

        assertEquals(1L, service.getEquipeById(1L).getId());
    }

    @Test
    void getEquipeByIdReturnsNullWhenMissing() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getEquipeById(99L));
    }

    @Test
    void getAllEquipesReturnsList() {
        when(equipeRepository.findAll()).thenReturn(List.of(sample()));

        assertEquals(1, service.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntrepriseUsesRepositoryFinder() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(sample()));

        assertEquals(1, service.getEquipesByEntreprise(5L).size());
        verify(equipeRepository).findByEntrepriseId(5L);
    }

    @Test
    void assignEquipeToEntrepriseSetsTheEntreprise() {
        Equipe equipe = sample();
        Entreprise entreprise = new Entreprise();
        entreprise.setId(5L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));

        Equipe result = service.assignEquipeToEntreprise(1L, 5L);

        assertSame(entreprise, result.getEntreprise());
    }

    @Test
    void assignEquipeToProjetAddsTheProjet() {
        Equipe equipe = sample();
        Projet projet = mock(Projet.class);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));

        Equipe result = service.assignEquipeToProjet(1L, 7L);

        assertTrue(result.getProjets().contains(projet));
    }

    @Test
    void assignEquipeToEntrepriseThrowsWhenEquipeMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> service.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignEquipeToEntrepriseThrowsWhenEntrepriseMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(sample()));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> service.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignEquipeToProjetThrowsWhenEquipeMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> service.assignEquipeToProjet(1L, 7L));
    }

    @Test
    void assignEquipeToProjetThrowsWhenProjetMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(sample()));
        when(projetRepository.findById(7L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> service.assignEquipeToProjet(1L, 7L));
    }
}
