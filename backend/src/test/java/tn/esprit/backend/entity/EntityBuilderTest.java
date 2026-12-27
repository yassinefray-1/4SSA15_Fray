package tn.esprit.backend.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EntityBuilderTest {

    @Test
    void entrepriseBuilderKeepsEmptyListByDefault() {
        Entreprise e = Entreprise.builder().nom("Esprit").adresse("Tunis").build();

        assertNotNull(e.getEquipes());
        assertTrue(e.getEquipes().isEmpty());
    }

    @Test
    void equipeBuilderKeepsEmptyListByDefault() {
        Equipe e = Equipe.builder().nom("Alpha").specialite("Backend").build();

        assertNotNull(e.getProjets());
        assertTrue(e.getProjets().isEmpty());
    }

    @Test
    void projetBuilderKeepsEmptyListsByDefault() {
        Projet p = Projet.builder().sujet("DevOps").build();

        assertNotNull(p.getEquipes());
        assertTrue(p.getEquipes().isEmpty());
        assertNotNull(p.getProjetsDetailles());
        assertTrue(p.getProjetsDetailles().isEmpty());
    }
}
