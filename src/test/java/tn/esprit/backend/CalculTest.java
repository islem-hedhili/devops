package tn.esprit.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Test minimal sans dependance au code de l'appli : garantit qu'il y a
 * au moins un test pour que JaCoCo et le stage "Tests Unitaires" produisent un resultat.
 * Remplace-le ensuite par de vrais tests de tes services (JUnit + Mockito).
 */
class CalculTest {

    @Test
    void additionSimple() {
        assertEquals(5, 2 + 3);
    }

    @Test
    @SuppressWarnings("unchecked")
    void mockitoFonctionne() {
        List<String> liste = mock(List.class);
        when(liste.size()).thenReturn(3);
        assertTrue(liste.size() == 3);
    }
}
