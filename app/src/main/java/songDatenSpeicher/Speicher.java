package songDatenSpeicher;

import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Schnittstelle, die Methoden zum Speichern
 * eines Songs bereitstellt
 */
public interface Speicher {
    /**
     * ist fuer das Speichern des Lieblingssongs zustaendig
     * @param titel Titel des Lieblingssongs
     * @param kuenstler Kuenstler des Lieblingssongs
     * @param dateiPfad
     * @return true, wenn Speichern erfolgreich, sonst false
     */
    public boolean songDatenSpeichern(String titel, String kuenstler, String dateiPfad);

    /**
     * liest einen String aus der angegebenen Datei ein
     * @param dateiPfad
     * @return den Inhalt der Datei
     * @throws IOException falls Einlesen nicht erfolgreich
     * @throws FileNotFoundException falls Datei nicht gefunden
     */
    public String lieblingssongLaden(String dateiPfad)throws IOException, FileNotFoundException;

    /**
     * gibt den Lieblingssong in der Form:<br>
     * Titel von Kuenstler <br>zurueck
     * @return Lieblingssong
     */
    public String getLieblingssong();
}
