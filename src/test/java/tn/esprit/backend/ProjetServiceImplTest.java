package tn.esprit.backend.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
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
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    private Projet creerProjet(Long id, String sujet) {
        Projet p = new Projet();
        p.setId(id);
        p.setSujet(sujet);
        return p;
    }

    @Test
    void addProjet_enregistreEtRetourneProjet() {
        Projet p = creerProjet(1L, "DevOps");
        when(projetRepository.save(p)).thenReturn(p);

        Projet resultat = projetService.addProjet(p);

        assertSame(p, resultat);
        verify(projetRepository).save(p);
    }

    @Test
    void updateProjet_enregistreEtRetourneProjet() {
        Projet p = creerProjet(1L, "DevOps v2");
        when(projetRepository.save(p)).thenReturn(p);

        Projet resultat = projetService.updateProjet(p);

        assertEquals("DevOps v2", resultat.getSujet());
        verify(projetRepository).save(p);
    }

    @Test
    void deleteProjet_appelleDeleteById() {
        projetService.deleteProjet(3L);

        verify(projetRepository).deleteById(3L);
    }

    @Test
    void getProjetById_retourneProjetTrouve() {
        Projet p = creerProjet(1L, "DevOps");
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));

        assertEquals("DevOps", projetService.getProjetById(1L).getSujet());
    }

    @Test
    void getProjetById_retourneNullSiInexistant() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_retourneTousLesProjets() {
        List<Projet> liste = Arrays.asList(creerProjet(1L, "A"), creerProjet(2L, "B"), creerProjet(3L, "C"));
        when(projetRepository.findAll()).thenReturn(liste);

        assertEquals(3, projetService.getAllProjets().size());
        verify(projetRepository).findAll();
    }
}
