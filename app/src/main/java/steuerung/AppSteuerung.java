package steuerung;

import android.hardware.SensorManager;

import com.example.liedteiler_mit_gui.StartFragment;

import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Schnittstelle, die zur Steurung der Liedteiler-App <br>
 * und zur Kommunikation zwischen ihren Komponenten dient
 */
public interface AppSteuerung {

    /**
     * fuehrt die initiale(n) Aufgabe(n) der Steuerungskomponente aus<br>
     * (erstellt einen {@link aufAbSensor.AufAbSensor})
     */
    public void run();

    /**
     * meldet den AufAbSensor ab
     */
    public void unregisterAufAbSensor();

    /**
     * veranlasst das Speichern des Lieblingssongs<br>
     * durch den Speicher in der angegebenen Datei
     * @param titel Titel des Lieblingssongs
     * @param kuenstler Kuenstler des Lieblingssongs
     * @param dateiPfad Pfad zur Speicher-Datei
     * @return true, wenn Speichern erfolgreich, sonst false
     */
    public abstract boolean speichernVeranlassen(String titel, String kuenstler, String dateiPfad);

    /**
     * gibt den Lieblingssong in der Form
     * Titel von Kuenstler <br>
     * zurueck
     * @return Lieblingssong
     */
    public abstract String getLieblingssong();

    /**
     * liest einen String aus der angegebenen Datei ein
     * @param dateiPfad Pfad zur Speicher-Datei
     * @return den Inhalt der Datei
     * @throws IOException falls Einlesen nicht erfolgreich
     * @throws FileNotFoundException falls Datei nicht gefunden
     */
    public String lieblingssongLaden(String dateiPfad)throws IOException, FileNotFoundException;

    /**
     * veranlasst die Reaktion
     * der View auf eine Bewegung, <br>
     * die als Tanz interpretiert wird
     */
    public abstract void reaktionAufTanzinitiieren();
}
