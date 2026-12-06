package tn.esprit.backend.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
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

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    private Equipe creerEquipe(Long id, String nom) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom(nom);
        e.setSpecialite("Java");
        return e;
    }

    @Test
    void addEquipe_enregistreEtRetourneEquipe() {
        Equipe e = creerEquipe(1L, "Alpha");
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe resultat = equipeService.addEquipe(e);

        assertSame(e, resultat);
        verify(equipeRepository).save(e);
    }

    @Test
    void updateEquipe_enregistreEtRetourneEquipe() {
        Equipe e = creerEquipe(1L, "Alpha 2");
        when(equipeRepository.save(e)).thenReturn(e);

        assertEquals("Alpha 2", equipeService.updateEquipe(e).getNom());
        verify(equipeRepository).save(e);
    }

    @Test
    void deleteEquipe_appelleDeleteById() {
        equipeService.deleteEquipe(4L);

        verify(equipeRepository).deleteById(4L);
    }

    @Test
    void getEquipeById_retourneEquipeTrouvee() {
        Equipe e = creerEquipe(1L, "Alpha");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));

        assertEquals("Alpha", equipeService.getEquipeById(1L).getNom());
    }

    @Test
    void getEquipeById_retourneNullSiInexistante() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_retourneToutesLesEquipes() {
        List<Equipe> liste = Arrays.asList(creerEquipe(1L, "A"), creerEquipe(2L, "B"));
        when(equipeRepository.findAll()).thenReturn(liste);

        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_retourneLesEquipesDeLEntreprise() {
        List<Equipe> liste = Arrays.asList(creerEquipe(1L, "A"));
        when(equipeRepository.findByEntrepriseId(10L)).thenReturn(liste);

        List<Equipe> resultat = equipeService.getEquipesByEntreprise(10L);

        assertEquals(1, resultat.size());
        verify(equipeRepository).findByEntrepriseId(10L);
    }

    @Test
    void assignEquipeToEntreprise_associeEntrepriseEtEnregistre() {
        Equipe equipe = creerEquipe(1L, "Alpha");
        Entreprise entreprise = new Entreprise();
        entreprise.setId(10L);
        entreprise.setNom("Esprit");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(10L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.assignEquipeToEntreprise(1L, 10L);

        assertSame(entreprise, resultat.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToEntreprise_lanceNullPointerSiEquipeInexistante() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        when(entrepriseRepository.findById(10L)).thenReturn(Optional.of(new Entreprise()));

        assertThrows(NullPointerException.class, () -> equipeService.assignEquipeToEntreprise(99L, 10L));
        verify(equipeRepository, never()).save(any(Equipe.class));
    }

    @Test
    void assignEquipeToProjet_ajouteLeProjetALEquipe() {
        Equipe equipe = creerEquipe(1L, "Alpha");
        Projet projet = new Projet();
        projet.setId(7L);
        projet.setSujet("DevOps");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.assignEquipeToProjet(1L, 7L);

        assertEquals(1, resultat.getProjets().size());
        assertTrue(resultat.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_lanceNullPointerSiEquipeInexistante() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        when(projetRepository.findById(7L)).thenReturn(Optional.of(new Projet()));

        assertThrows(NullPointerException.class, () -> equipeService.assignEquipeToProjet(99L, 7L));
        verify(equipeRepository, never()).save(any(Equipe.class));
    }
}
