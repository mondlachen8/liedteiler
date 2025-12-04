package aufAbSensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.liedteiler_mit_gui.MainActivity;
import com.example.liedteiler_mit_gui.StartFragment;

import steuerung.AppSteuerung;

/**
 * dient zum Erkennen, wenn das Geraet geschuettelt wird
 */
public class AufAbSensorenPruefer implements AufAbSensor {

    private StartFragment startFragment;
    private SensorManager sensorManager;
    private Sensor sensor;
    private AppSteuerung steuerung;

    /**
     * erzeugt einen neuen AufAbSensorenPruefer
     *
     * @throws IllegalArgumentException falls mainActivity null
     */
    public AufAbSensorenPruefer(StartFragment fragment, SensorManager manager, AppSteuerung steuerung)throws IllegalArgumentException{
        if(fragment==null){
            throw new IllegalArgumentException("null-Fragment nicht akzeptiert");
        }
        if(manager==null){
            throw new IllegalArgumentException("null-SensorManager nicht akzeptiert");
        }
        startFragment=fragment;
        sensorManager=manager;
        sensor=sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        sensorManager.registerListener(this,sensor,SensorManager.SENSOR_DELAY_NORMAL);
        this.steuerung=steuerung;
    }

    @Override
    public void onSensorChanged(@NonNull SensorEvent sensorEvent) {
        float[] values= sensorEvent.values;
        float x=values[0];
        float y=values[1];
        float z=values[2];

        //Quelle: https://youtu.be/U3XJC7P8K1A?feature=shared
        float EG= SensorManager.GRAVITY_EARTH;
        float beschleunigung=(x*x+y*y+z*z)/(EG*EG);

        if(sensorEvent.sensor.getType()==Sensor.TYPE_ACCELEROMETER){
            if (beschleunigung>=2) {
                //startFragment.aufTanzReagieren();
                steuerung.reaktionAufTanzinitiieren();
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int i) {

    }
}
