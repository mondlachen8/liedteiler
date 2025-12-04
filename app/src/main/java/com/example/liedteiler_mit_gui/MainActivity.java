package com.example.liedteiler_mit_gui;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileNotFoundException;
import java.io.IOException;

import aufAbSensor.*;
import steuerung.AppSteuerung;
import steuerung.LiedteilerSteuerung;

/**
 * Haupt-Aktivitaet; beginnt bei App-Start
 * @author Jannik Fraikin (591787)
 */
public class MainActivity extends AppCompatActivity {

    /**
     * dient zur Kommunikation zwischen den Komponenten
     */
    private AppSteuerung steuerung;
    /**
     * uebernimmt Darstellung der Startseite
     */
    private StartFragment fragment;
    //zum Erkennen von Auf-Ab-Bewegung
    private SensorManager sensorManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.fragment_container_view), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        fragment=new StartFragment();

        if (savedInstanceState == null) {
            Bundle bundle = new Bundle();
            getSupportFragmentManager().beginTransaction()
                    .setReorderingAllowed(true)
                    .add(R.id.fragment_container_view, fragment, null)
                    .commit();
        }

        sensorManager=(SensorManager) getSystemService(SENSOR_SERVICE);
        steuerung=new LiedteilerSteuerung(sensorManager,fragment);
        steuerung.run();

    }

    @Override
    public void onStop(){
        super.onStop();
        steuerung.unregisterAufAbSensor();
    }

    /**
     * reicht den Speichern-Auftrag an die Steuerung durch
     * @param titel Titel des Lieblingssongs
     * @param kuenstler Kuenstler des Lieblingssongs
     * @param dateiPfad Pfad zur Speicher-Datei
     * @return true, wenn Speichern erfolgreich, sonst false
     */
    public boolean speichern(String titel, String kuenstler,String dateiPfad){
        return steuerung.speichernVeranlassen(titel, kuenstler,dateiPfad);
    }

    /**
     * gibt den Lieblingssong in der Form
     * Titel von Kuenstler <br>
     * zurueck
     * @return Lieblingssong
     */
    public String getLieblingssong(){
        return steuerung.getLieblingssong();
    }

    /**
     * liest einen String aus der angegebenen Datei ein
     * @param dateiPfad Pfad zur Speicher-Datei
     * @return den Inhalt der Datei
     * @throws IOException falls Einlesen nicht erfolgreich
     * @throws FileNotFoundException falls Datei nicht gefunden
     */
    public String lieblingssongLaden(String dateiPfad)throws IOException, FileNotFoundException{
        return steuerung.lieblingssongLaden(dateiPfad);
    }

    /*
    <!-- res/layout/example_activity.xml -->
<androidx.fragment.app.FragmentContainerView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/fragment_container_view"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:name="com.example.liedteiler_mit_gui.StartFragment" />
     */
    /*
    <androidx.constraintlayout.widget.ConstraintLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main2"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#4CAF50"
    android:backgroundTint="#4CAF50"
    tools:context=".MainActivity">

    <TextView
        android:id="@+id/textView"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="32dp"
        android:background="#4CAF50"
        android:text="@string/willkommen"
        android:textAlignment="center"
        android:textSize="20sp"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginBottom="75dp"
        android:backgroundTint="#FF9800"
        android:text="@string/speichern"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintHorizontal_bias="0.484"
        app:layout_constraintStart_toStartOf="parent" />

    <EditText
        android:id="@+id/editTextText"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginStart="24dp"
        android:layout_marginTop="24dp"
        android:layout_marginEnd="24dp"
        android:layout_marginBottom="24dp"
        android:ems="10"
        android:inputType="text"
        android:text="@string/titel"
        android:textSize="16sp"
        app:layout_constraintBottom_toTopOf="@+id/editTextText2"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@+id/Laden" />

    <EditText
        android:id="@+id/editTextText2"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginStart="24dp"
        android:layout_marginEnd="24dp"
        android:layout_marginBottom="24dp"
        android:ems="10"
        android:inputType="text"
        android:text="@string/kuenstler"
        android:textSize="16sp"
        app:layout_constraintBottom_toTopOf="@+id/button"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent" />


    <Button
        android:id="@+id/Laden"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginStart="32dp"
        android:layout_marginTop="16dp"
        android:layout_marginEnd="32dp"
        android:backgroundTint="#3F51B5"
        android:text="@string/laden"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@+id/textView" />

    <Button
        android:id="@+id/button3"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginStart="200dp"
        android:layout_marginBottom="8dp"
        android:backgroundTint="#673AB7"
        android:text="Recherche zu Lieblingssong"
        android:textAlignment="center"
        android:textSize="8sp"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
     */
}