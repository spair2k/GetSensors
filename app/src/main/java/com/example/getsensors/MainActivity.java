package com.example.getsensors;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements SensorEventListener {
    private ListView sensorsListView;
    private SensorAdapter sensorAdapter;
    private List<SensorEntry> sensorList;
    private SensorManager sensorManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sensorsListView = findViewById(R.id.sensors_list_view);
        sensorList = new ArrayList<>();
        sensorAdapter = new SensorAdapter(this, sensorList);
        sensorsListView.setAdapter(sensorAdapter);

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        // Enumerate all sensors on the device.
        List<Sensor> deviceSensors = sensorManager.getSensorList(Sensor.TYPE_ALL);
        for (Sensor sensor : deviceSensors) {
            sensorList.add(new SensorEntry(sensor.getName(), getSensorDisplayName(sensor.getType())));
        }
        sensorAdapter.notifyDataSetChanged();
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        // Update the matching row with the latest values.
        String text = formatValues(event.values);
        String sensorName = event.sensor.getName();
        for (SensorEntry entry : sensorList) {
            if (entry.getName().equals(sensorName)) {
                entry.setValue(text);
                break;
            }
        }
        sensorAdapter.notifyDataSetChanged();
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Not used.
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Sensor> deviceSensors = sensorManager.getSensorList(Sensor.TYPE_ALL);
        for (Sensor sensor : deviceSensors) {
            sensorManager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    private String formatValues(float[] values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(String.format(java.util.Locale.US, "%.2f", values[i]));
        }
        return sb.toString();
    }

    private String getSensorDisplayName(int type) {
        switch (type) {
            case Sensor.TYPE_ACCELEROMETER: return "Accelerometer";
            case Sensor.TYPE_GYROSCOPE: return "Gyroscope";
            case Sensor.TYPE_MAGNETIC_FIELD: return "Magnetic Field";
            case Sensor.TYPE_LIGHT: return "Light";
            case Sensor.TYPE_PROXIMITY: return "Proximity";
            case Sensor.TYPE_TEMPERATURE: return "Temperature";
            case Sensor.TYPE_PRESSURE: return "Pressure";
            case Sensor.TYPE_RELATIVE_HUMIDITY: return "Humidity";
            default: return "Sensor";
        }
    }
}
