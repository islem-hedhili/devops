package tn.esprit.backend.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    private ProjetDetaille creerDetail(Long id, String description) {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(id);
        d.setDescription(description);
        d.setTechnologie("Spring Boot");
        d.setCoutProvisoire(1500.0);
        d.setDateDebut(LocalDate.of(2026, 12, 1));
        return d;
    }

    @Test
    void addProjetDetaille_enregistreEtRetourneLeDetail() {
        ProjetDetaille d = creerDetail(1L, "API REST");
        when(projetDetailleRepository.save(d)).thenReturn(d);

        ProjetDetaille resultat = projetDetailleService.addProjetDetaille(d);

        assertSame(d, resultat);
        verify(projetDetailleRepository).save(d);
    }

    @Test
    void updateProjetDetaille_enregistreEtRetourneLeDetail() {
        ProjetDetaille d = creerDetail(1L, "API REST v2");
        when(projetDetailleRepository.save(d)).thenReturn(d);

        assertEquals("API REST v2", projetDetailleService.updateProjetDetaille(d).getDescription());
        verify(projetDetailleRepository).save(d);
    }

    @Test
    void deleteProjetDetaille_appelleDeleteById() {
        projetDetailleService.deleteProjetDetaille(8L);

        verify(projetDetailleRepository).deleteById(8L);
    }

    @Test
    void getProjetDetailleById_retourneLeDetailTrouve() {
        ProjetDetaille d = creerDetail(1L, "API REST");
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));

        ProjetDetaille resultat = projetDetailleService.getProjetDetailleById(1L);

        assertEquals("Spring Boot", resultat.getTechnologie());
        assertEquals(1500.0, resultat.getCoutProvisoire());
    }

    @Test
    void getProjetDetailleById_retourneNullSiInexistant() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles_retourneTousLesDetails() {
        List<ProjetDetaille> liste = Arrays.asList(creerDetail(1L, "A"), creerDetail(2L, "B"));
        when(projetDetailleRepository.findAll()).thenReturn(liste);

        assertEquals(2, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet_retourneLesDetailsDuProjet() {
        List<ProjetDetaille> liste = Arrays.asList(creerDetail(1L, "A"));
        when(projetDetailleRepository.findByProjetId(5L)).thenReturn(liste);

        List<ProjetDetaille> resultat = projetDetailleService.getProjetDetaillesByProjet(5L);

        assertEquals(1, resultat.size());
        verify(projetDetailleRepository).findByProjetId(5L);
    }

    @Test
    void assignProjetDetailleToProjet_associeLeProjetEtEnregistre() {
        ProjetDetaille d = creerDetail(1L, "API REST");
        Projet projet = new Projet();
        projet.setId(5L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(d)).thenReturn(d);

        ProjetDetaille resultat = projetDetailleService.assignProjetDetailleToProjet(1L, 5L);

        assertSame(projet, resultat.getProjet());
        verify(projetDetailleRepository).save(d);
    }

    @Test
    void assignProjetDetailleToProjet_lanceNullPointerSiDetailInexistant() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());
        when(projetRepository.findById(5L)).thenReturn(Optional.of(new Projet()));

        assertThrows(NullPointerException.class, () -> projetDetailleService.assignProjetDetailleToProjet(99L, 5L));
        verify(projetDetailleRepository, never()).save(any(ProjetDetaille.class));
    }
}
