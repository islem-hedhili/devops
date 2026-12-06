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
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService projetDetailleService;

    @InjectMocks
    ProjetDetailleController projetDetailleController;

    private ProjetDetaille creerDetail(Long id, String description) {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(id);
        d.setDescription(description);
        return d;
    }

    @Test
    void addProjetDetaille_delegueAuService() {
        ProjetDetaille d = creerDetail(1L, "API REST");
        when(projetDetailleService.addProjetDetaille(d)).thenReturn(d);

        assertSame(d, projetDetailleController.addProjetDetaille(d));
        verify(projetDetailleService).addProjetDetaille(d);
    }

    @Test
    void updateProjetDetaille_delegueAuService() {
        ProjetDetaille d = creerDetail(1L, "API REST v2");
        when(projetDetailleService.updateProjetDetaille(d)).thenReturn(d);

        assertEquals("API REST v2", projetDetailleController.updateProjetDetaille(d).getDescription());
        verify(projetDetailleService).updateProjetDetaille(d);
    }

    @Test
    void deleteProjetDetaille_delegueAuService() {
        projetDetailleController.deleteProjetDetaille(8L);

        verify(projetDetailleService).deleteProjetDetaille(8L);
    }

    @Test
    void getProjetDetailleById_delegueAuService() {
        ProjetDetaille d = creerDetail(1L, "API REST");
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(d);

        assertSame(d, projetDetailleController.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles_delegueAuService() {
        List<ProjetDetaille> liste = Arrays.asList(creerDetail(1L, "A"), creerDetail(2L, "B"));
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(liste);

        assertEquals(2, projetDetailleController.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet_delegueAuService() {
        List<ProjetDetaille> liste = Arrays.asList(creerDetail(1L, "A"));
        when(projetDetailleService.getProjetDetaillesByProjet(5L)).thenReturn(liste);

        assertEquals(1, projetDetailleController.getProjetDetaillesByProjet(5L).size());
        verify(projetDetailleService).getProjetDetaillesByProjet(5L);
    }

    @Test
    void assignProjetDetailleToProjet_delegueAuService() {
        ProjetDetaille d = creerDetail(1L, "API REST");
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 5L)).thenReturn(d);

        assertSame(d, projetDetailleController.assignProjetDetailleToProjet(1L, 5L));
        verify(projetDetailleService).assignProjetDetailleToProjet(1L, 5L);
    }
}
