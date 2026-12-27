package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl service;

    @Test
    void addSavesAndReturns() {
        Projet item = new Projet();
        when(projetRepository.save(item)).thenReturn(item);

        assertSame(item, service.addProjet(item));
    }

    @Test
    void updateSavesAndReturns() {
        Projet item = new Projet();
        when(projetRepository.save(item)).thenReturn(item);

        assertSame(item, service.updateProjet(item));
    }

    @Test
    void deleteCallsRepository() {
        service.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getByIdReturnsItemWhenFound() {
        Projet item = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(item));

        assertSame(item, service.getProjetById(1L));
    }

    @Test
    void getByIdReturnsNullWhenMissing() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getProjetById(99L));
    }

    @Test
    void getAllReturnsList() {
        when(projetRepository.findAll()).thenReturn(List.of(new Projet()));

        assertEquals(1, service.getAllProjets().size());
    }
}
