package seg2505.lab10.util;

/**
 * Petite classe « métier » sans dépendance Android : elle peut donc être testée
 * par des tests unitaires locaux (JVM), exécutés à chaque push par le pipeline CircleCI.
 */
public final class ValidateurEtudiant {

    private ValidateurEtudiant() { }

    /** Un numéro d'étudiant uOttawa est composé de 7 à 9 chiffres. */
    public static boolean numeroValide(String numero) {
        return numero != null && numero.matches("\\d{7,9}");
    }

    /** Une adresse uOttawa se termine par @uottawa.ca (casse ignorée). */
    public static boolean courrielUOttawa(String courriel) {
        if (courriel == null) return false;
        String c = courriel.trim().toLowerCase();
        int at = c.indexOf('@');
        return at > 0 && at == c.lastIndexOf('@') && c.endsWith("@uottawa.ca");
    }

    /** Construit le nom d'organisation CircleCI suggéré par l'énoncé (diapo 24). */
    public static String nomOrganisation(String numero) {
        if (!numeroValide(numero)) {
            throw new IllegalArgumentException("Numéro d'étudiant invalide : " + numero);
        }
        return "uOttawa-2026-SEG2505-" + numero;
    }
}
