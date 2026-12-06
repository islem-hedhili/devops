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
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService equipeService;

    @InjectMocks
    EquipeController equipeController;

    private Equipe creerEquipe(Long id, String nom) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom(nom);
        return e;
    }

    @Test
    void addEquipe_delegueAuService() {
        Equipe e = creerEquipe(1L, "Alpha");
        when(equipeService.addEquipe(e)).thenReturn(e);

        assertSame(e, equipeController.addEquipe(e));
        verify(equipeService).addEquipe(e);
    }

    @Test
    void updateEquipe_delegueAuService() {
        Equipe e = creerEquipe(1L, "Alpha 2");
        when(equipeService.updateEquipe(e)).thenReturn(e);

        assertEquals("Alpha 2", equipeController.updateEquipe(e).getNom());
        verify(equipeService).updateEquipe(e);
    }

    @Test
    void deleteEquipe_delegueAuService() {
        equipeController.deleteEquipe(4L);

        verify(equipeService).deleteEquipe(4L);
    }

    @Test
    void getEquipeById_delegueAuService() {
        Equipe e = creerEquipe(1L, "Alpha");
        when(equipeService.getEquipeById(1L)).thenReturn(e);

        assertSame(e, equipeController.getEquipeById(1L));
    }

    @Test
    void getAllEquipes_delegueAuService() {
        List<Equipe> liste = Arrays.asList(creerEquipe(1L, "A"), creerEquipe(2L, "B"));
        when(equipeService.getAllEquipes()).thenReturn(liste);

        assertEquals(2, equipeController.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_delegueAuService() {
        List<Equipe> liste = Arrays.asList(creerEquipe(1L, "A"));
        when(equipeService.getEquipesByEntreprise(10L)).thenReturn(liste);

        assertEquals(1, equipeController.getEquipesByEntreprise(10L).size());
        verify(equipeService).getEquipesByEntreprise(10L);
    }

    @Test
    void assignEquipeToEntreprise_delegueAuService() {
        Equipe e = creerEquipe(1L, "Alpha");
        when(equipeService.assignEquipeToEntreprise(1L, 10L)).thenReturn(e);

        assertSame(e, equipeController.assignEquipeToEntreprise(1L, 10L));
        verify(equipeService).assignEquipeToEntreprise(1L, 10L);
    }

    @Test
    void assignEquipeToProjet_delegueAuService() {
        Equipe e = creerEquipe(1L, "Alpha");
        when(equipeService.assignEquipeToProjet(1L, 7L)).thenReturn(e);

        assertSame(e, equipeController.assignEquipeToProjet(1L, 7L));
        verify(equipeService).assignEquipeToProjet(1L, 7L);
    }
}
