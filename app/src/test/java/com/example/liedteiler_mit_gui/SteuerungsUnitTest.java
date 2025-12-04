package com.example.liedteiler_mit_gui;

import android.hardware.Sensor;
import android.hardware.SensorManager;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.*;

import steuerung.AppSteuerung;
import steuerung.LiedteilerSteuerung;

public class SteuerungsUnitTest {
    /**
     * Dieser Test ist ein Black-Box Test fuer den Fehlerfall,<br>
     * dass kein Dateipfad angegeben wird.<br>
     * Da auf das private speicher-Attribut des Liedteilersteuerungsobjekts nicht zugegriffen werden kann,<br>
     * kann ein weiterer Methodenaufruf nicht geprueft werden.
     */
    @Test
    public void TestSpeichernVeranlassen(){
        //Black-Box Test
        SensorManager manager=mock(SensorManager.class);
        StartFragment fragment=mock(StartFragment.class);
        AppSteuerung steuerung=new LiedteilerSteuerung(manager,fragment);
        //ohne Pfad sollte keine Datei aufrufbar sein und false zurueckgegeben werden
        boolean erfolgreich=steuerung.speichernVeranlassen("Feel Alive","Re-Style","");

        assertFalse(erfolgreich);
    }

    @Test
    public void TestGetLieblingssong(){
        SensorManager manager=mock(SensorManager.class);
        StartFragment fragment=mock(StartFragment.class);
        AppSteuerung steuerung=new LiedteilerSteuerung(manager,fragment);
        //Voreinstellung des Lieblingssongs ist Alle meine Entchen, also nicht null
        String lieblingssong=steuerung.getLieblingssong();

        assertTrue(lieblingssong!=null);
        //auch wenn der Song nicht in eine Datei geschrieben werden kann,
        //so wird er dennoch im speicher-Attribut der Steuerung gespeichert
        // und kann mit getLieblingssong() abgefragt werden
        steuerung.speichernVeranlassen("Feel Alive","Re-Style","");
        lieblingssong=steuerung.getLieblingssong();

        assertTrue(lieblingssong.equals("Feel Alive von Re-Style"));
    }

    @Test
    public void TestreaktionAufTanzinitiieren(){
        SensorManager manager=mock(SensorManager.class);
        StartFragment fragment=mock(StartFragment.class);
        AppSteuerung steuerung=new LiedteilerSteuerung(manager,fragment);
        //Erwartet wird, dass die entsprechende Methode
        //der View (des Fragments) aufgerufen wird.
        steuerung.reaktionAufTanzinitiieren();

        verify(fragment).aufTanzReagieren();
    }
}

