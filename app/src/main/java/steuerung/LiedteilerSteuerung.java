package steuerung;

import android.hardware.SensorManager;

import androidx.fragment.app.Fragment;

import com.example.liedteiler_mit_gui.StartFragment;

import java.io.FileNotFoundException;
import java.io.IOException;

import aufAbSensor.AufAbSensor;
import aufAbSensor.AufAbSensorenPruefer;
import songDatenSpeicher.*;

/**
 * steuert Ablaeufe der Liedteiler-App
 * @author Jannik Fraikin (591787)
 */
public class LiedteilerSteuerung implements AppSteuerung{
    private AufAbSensor aufAbSensorenPruefer;
    private SensorManager sensorManager;
    private StartFragment fragment;
    private Speicher speicher;

    /**
     * erstellt eine Instanz der Liedteiler-Steuerung
     * @param manager der SensorManager, weiterzugeben an den {@link AufAbSensor}
     * @param startFragment View des MVC
     */
    public LiedteilerSteuerung(SensorManager manager, StartFragment startFragment){
        sensorManager=manager;
        fragment=startFragment;
        speicher=new SongDatenSpeicher();
    }

    /**
     * fuehrt die initiale(n) Aufgabe(n) der Steuerungskomponente aus
     */
    public void run(){
        aufAbSensorenPruefer=new AufAbSensorenPruefer(fragment,sensorManager,this);
    }

    /**
     * meldet den AufAbSensor ab
     */
    public void unregisterAufAbSensor(){
        sensorManager.unregisterListener(aufAbSensorenPruefer);
    }

    /**
     * veranlasst das Speichern des Lieblingssongs<br>
     * durch den {@link Speicher} in der angegebenen Datei
     * @param titel Titel des Lieblingssongs
     * @param kuenstler Kuenstler des Lieblingssongs
     * @param dateiPfad Pfad zur Speicher-Datei
     * @return true, wenn Speichern erfolgreich, sonst false
     */
    @Override
    public boolean speichernVeranlassen(String titel, String kuenstler, String dateiPfad){
        return speicher.songDatenSpeichern(titel,kuenstler,dateiPfad);
    }

    /**
     * gibt den Lieblingssong in der Form
     * Titel von Kuenstler <br>
     * zurueck
     * @return Lieblingssong
     */
    public String getLieblingssong(){
        return speicher.getLieblingssong();
    }

    /**
     * liest einen String aus der angegebenen Datei ein
     * @param dateiPfad Pfad zur Speicher-Datei
     * @return den Inhalt der Datei
     * @throws IOException falls Einlesen nicht erfolgreich
     * @throws FileNotFoundException falls Datei nicht gefunden
     */
    public String lieblingssongLaden(String dateiPfad)throws IOException, FileNotFoundException{
        return speicher.lieblingssongLaden(dateiPfad);
    }

    /**
     * veranlasst die Reaktion
     * der View auf eine Bewegung, <br>
     * die als Tanz interpretiert wird
     */
    public void reaktionAufTanzinitiieren(){
        fragment.aufTanzReagieren();
    }
}
