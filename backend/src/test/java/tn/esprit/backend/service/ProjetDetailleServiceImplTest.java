package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.entity.Projet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl service;

    @Test
    void addSavesAndReturns() {
        ProjetDetaille item = new ProjetDetaille();
        when(projetDetailleRepository.save(item)).thenReturn(item);

        assertSame(item, service.addProjetDetaille(item));
    }

    @Test
    void updateSavesAndReturns() {
        ProjetDetaille item = new ProjetDetaille();
        when(projetDetailleRepository.save(item)).thenReturn(item);

        assertSame(item, service.updateProjetDetaille(item));
    }

    @Test
    void deleteCallsRepository() {
        service.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getByIdReturnsItemWhenFound() {
        ProjetDetaille item = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(item));

        assertSame(item, service.getProjetDetailleById(1L));
    }

    @Test
    void getByIdReturnsNullWhenMissing() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetDetailleById(99L));
    }

    @Test
    void getAllReturnsList() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, service.getAllProjetsDetailles().size());
    }

    @Test
    void getByProjetUsesRepositoryFinder() {
        when(projetDetailleRepository.findByProjetId(7L)).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, service.getProjetDetaillesByProjet(7L).size());
    }

    @Test
    void assignSetsTheProjet() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(projet, service.assignProjetDetailleToProjet(1L, 7L).getProjet());
    }

    @Test
    void assignThrowsWhenDetailMissing() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class,
                () -> service.assignProjetDetailleToProjet(1L, 7L));
    }

    @Test
    void assignThrowsWhenProjetMissing() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(new ProjetDetaille()));
        when(projetRepository.findById(7L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class,
                () -> service.assignProjetDetailleToProjet(1L, 7L));
    }
}
