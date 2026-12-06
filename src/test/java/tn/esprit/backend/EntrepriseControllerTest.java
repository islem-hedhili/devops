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
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService entrepriseService;

    @InjectMocks
    EntrepriseController entrepriseController;

    private Entreprise creerEntreprise(Long id, String nom) {
        Entreprise e = new Entreprise();
        e.setId(id);
        e.setNom(nom);
        return e;
    }

    @Test
    void addEntreprise_delegueAuService() {
        Entreprise e = creerEntreprise(1L, "Esprit");
        when(entrepriseService.addEntreprise(e)).thenReturn(e);

        assertSame(e, entrepriseController.addEntreprise(e));
        verify(entrepriseService).addEntreprise(e);
    }

    @Test
    void updateEntreprise_delegueAuService() {
        Entreprise e = creerEntreprise(1L, "Esprit 2");
        when(entrepriseService.updateEntreprise(e)).thenReturn(e);

        assertEquals("Esprit 2", entrepriseController.updateEntreprise(e).getNom());
        verify(entrepriseService).updateEntreprise(e);
    }

    @Test
    void deleteEntreprise_delegueAuService() {
        entrepriseController.deleteEntreprise(3L);

        verify(entrepriseService).deleteEntreprise(3L);
    }

    @Test
    void getEntrepriseById_delegueAuService() {
        Entreprise e = creerEntreprise(1L, "Esprit");
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(e);

        assertSame(e, entrepriseController.getEntrepriseById(1L));
    }

    @Test
    void getAllEntreprises_delegueAuService() {
        List<Entreprise> liste = Arrays.asList(creerEntreprise(1L, "A"), creerEntreprise(2L, "B"));
        when(entrepriseService.getAllEntreprises()).thenReturn(liste);

        assertEquals(2, entrepriseController.getAllEntreprises().size());
    }
}
