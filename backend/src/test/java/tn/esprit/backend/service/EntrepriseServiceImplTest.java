package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl service;

    private Entreprise sample() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Esprit");
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntrepriseSavesAndReturnsIt() {
        Entreprise e = sample();
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(e);

        Entreprise result = service.addEntreprise(e);

        assertEquals("Esprit", result.getNom());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void updateEntrepriseSavesAndReturnsIt() {
        Entreprise e = sample();
        e.setAdresse("Ariana");
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(e);

        Entreprise result = service.updateEntreprise(e);

        assertEquals("Ariana", result.getAdresse());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void deleteEntrepriseCallsRepository() {
        service.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseByIdReturnsEntrepriseWhenFound() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(sample()));

        Entreprise result = service.getEntrepriseById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void getEntrepriseByIdReturnsNullWhenMissing() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprisesReturnsList() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(sample()));

        List<Entreprise> result = service.getAllEntreprises();

        assertEquals(1, result.size());
    }
}
