package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Equipe;

public record EquipeDTO(Long id, String nom, String specialite, EntrepriseDTO entreprise) {
    public Equipe toEntity() {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom(nom);
        e.setSpecialite(specialite);
        if (entreprise != null) {
            e.setEntreprise(entreprise.toEntity());
        }
        return e;
    }
}
