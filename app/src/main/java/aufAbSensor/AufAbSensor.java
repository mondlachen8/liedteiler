package aufAbSensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

import androidx.annotation.NonNull;

/**
 * Schnittstelle (erbt von {@link SensorEventListener})<br>
 * dient zum Pruefen auf Auf-Ab-Bewegungen
 */
public interface AufAbSensor extends SensorEventListener {

}
