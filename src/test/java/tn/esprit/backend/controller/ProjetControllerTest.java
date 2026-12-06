package tn.esprit.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService projetService;

    @InjectMocks
    ProjetController projetController;

    private Projet creerProjet(Long id, String sujet) {
        Projet p = new Projet();
        p.setId(id);
        p.setSujet(sujet);
        return p;
    }

    @Test
    void addProjet_delegueAuService() {
        Projet p = creerProjet(1L, "DevOps");
        when(projetService.addProjet(p)).thenReturn(p);

        assertSame(p, projetController.addProjet(p));
        verify(projetService).addProjet(p);
    }

    @Test
    void updateProjet_delegueAuService() {
        Projet p = creerProjet(1L, "DevOps v2");
        when(projetService.updateProjet(p)).thenReturn(p);

        assertEquals("DevOps v2", projetController.updateProjet(p).getSujet());
        verify(projetService).updateProjet(p);
    }

    @Test
    void deleteProjet_delegueAuService() {
        projetController.deleteProjet(2L);

        verify(projetService).deleteProjet(2L);
    }

    @Test
    void getProjetById_delegueAuService() {
        Projet p = creerProjet(1L, "DevOps");
        when(projetService.getProjetById(1L)).thenReturn(p);

        assertSame(p, projetController.getProjetById(1L));
    }

    @Test
    void getAllProjets_delegueAuService() {
        List<Projet> liste = Arrays.asList(creerProjet(1L, "A"), creerProjet(2L, "B"));
        when(projetService.getAllProjets()).thenReturn(liste);

        assertEquals(2, projetController.getAllProjets().size());
    }
}
