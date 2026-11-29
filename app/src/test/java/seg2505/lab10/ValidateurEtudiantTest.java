package seg2505.lab10;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import seg2505.lab10.util.ValidateurEtudiant;

/**
 * Tests unitaires locaux (JVM). Ils sont exécutés par la commande
 * « ./gradlew testDebugUnitTest », lancée par le pipeline CircleCI à chaque push.
 */
public class ValidateurEtudiantTest {

    @Test
    public void numeroDeSeptANeufChiffresEstValide() {
        assertTrue(ValidateurEtudiant.numeroValide("3000001"));
        assertTrue(ValidateurEtudiant.numeroValide("300000123"));
    }

    @Test
    public void numeroAvecLettresOuTropCourtEstInvalide() {
        assertFalse(ValidateurEtudiant.numeroValide("30A0001"));
        assertFalse(ValidateurEtudiant.numeroValide("123"));
        assertFalse(ValidateurEtudiant.numeroValide(""));
        assertFalse(ValidateurEtudiant.numeroValide(null));
    }

    @Test
    public void courrielUOttawaEstAccepte() {
        assertTrue(ValidateurEtudiant.courrielUOttawa("etudiant@uottawa.ca"));
        assertTrue(ValidateurEtudiant.courrielUOttawa("  Etudiant@UOttawa.ca "));
    }

    @Test
    public void autreCourrielEstRefuse() {
        assertFalse(ValidateurEtudiant.courrielUOttawa("etudiant@gmail.com"));
        assertFalse(ValidateurEtudiant.courrielUOttawa("@uottawa.ca"));
        assertFalse(ValidateurEtudiant.courrielUOttawa("a@b@uottawa.ca"));
        assertFalse(ValidateurEtudiant.courrielUOttawa(null));
    }

    @Test
    public void nomOrganisationSuitLeModeleDeLEnonce() {
        assertEquals("uOttawa-2026-SEG2505-3000001",
                ValidateurEtudiant.nomOrganisation("3000001"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void nomOrganisationRefuseUnNumeroInvalide() {
        ValidateurEtudiant.nomOrganisation("abc");
    }
}
