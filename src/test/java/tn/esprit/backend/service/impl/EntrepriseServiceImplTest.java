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
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    private Entreprise creerEntreprise(Long id, String nom) {
        Entreprise e = new Entreprise();
        e.setId(id);
        e.setNom(nom);
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntreprise_enregistreEtRetourneEntreprise() {
        Entreprise e = creerEntreprise(1L, "Esprit");
        when(entrepriseRepository.save(e)).thenReturn(e);

        Entreprise resultat = entrepriseService.addEntreprise(e);

        assertSame(e, resultat);
        verify(entrepriseRepository).save(e);
    }

    @Test
    void updateEntreprise_enregistreEtRetourneEntreprise() {
        Entreprise e = creerEntreprise(1L, "Esprit Modifie");
        when(entrepriseRepository.save(e)).thenReturn(e);

        Entreprise resultat = entrepriseService.updateEntreprise(e);

        assertEquals("Esprit Modifie", resultat.getNom());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void deleteEntreprise_appelleDeleteById() {
        entrepriseService.deleteEntreprise(5L);

        verify(entrepriseRepository).deleteById(5L);
    }

    @Test
    void getEntrepriseById_retourneEntrepriseTrouvee() {
        Entreprise e = creerEntreprise(1L, "Esprit");
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));

        Entreprise resultat = entrepriseService.getEntrepriseById(1L);

        assertEquals("Esprit", resultat.getNom());
    }

    @Test
    void getEntrepriseById_retourneNullSiInexistante() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_retourneToutesLesEntreprises() {
        List<Entreprise> liste = Arrays.asList(creerEntreprise(1L, "A"), creerEntreprise(2L, "B"));
        when(entrepriseRepository.findAll()).thenReturn(liste);

        List<Entreprise> resultat = entrepriseService.getAllEntreprises();

        assertEquals(2, resultat.size());
        verify(entrepriseRepository).findAll();
    }
}
