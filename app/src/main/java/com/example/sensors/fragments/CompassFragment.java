package com.example.sensors.fragments;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.sensors.R;

import java.util.Locale;

public class CompassFragment extends Fragment implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor accelerometer;
    private Sensor magnetometer;

    private final float[] lastAccelerometer = new float[3];
    private final float[] lastMagnetometer = new float[3];
    private boolean lastAccelerometerSet = false;
    private boolean lastMagnetometerSet = false;

    private final float[] rotationMatrix = new float[9];
    private final float[] orientation = new float[3];

    private TextView directionView;
    private TextView azimuthView;
    private View needleView;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);

        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
            magnetometer = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);
        }
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_compass, container, false);

        directionView = view.findViewById(R.id.direction_text);
        azimuthView = view.findViewById(R.id.azimuth_text);
        needleView = view.findViewById(R.id.compass_needle);

        if (accelerometer == null || magnetometer == null) {
            directionView.setText("Boussole indisponible");
            azimuthView.setText("Capteurs manquants");

            Toast.makeText(
                    requireContext(),
                    "Accéléromètre ou magnétomètre non disponible",
                    Toast.LENGTH_LONG
            ).show();
        } else {
            directionView.setText("En attente des données...");
            azimuthView.setText("0°");
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        if (sensorManager != null && accelerometer != null) {
            sensorManager.registerListener(
                    this,
                    accelerometer,
                    SensorManager.SENSOR_DELAY_UI
            );
        }

        if (sensorManager != null && magnetometer != null) {
            sensorManager.registerListener(
                    this,
                    magnetometer,
                    SensorManager.SENSOR_DELAY_UI
            );
        }
    }

    @Override
    public void onPause() {
        super.onPause();

        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event == null || event.values.length < 3) {
            return;
        }

        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            System.arraycopy(event.values, 0, lastAccelerometer, 0, 3);
            lastAccelerometerSet = true;
        } else if (event.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            System.arraycopy(event.values, 0, lastMagnetometer, 0, 3);
            lastMagnetometerSet = true;
        }

        if (lastAccelerometerSet && lastMagnetometerSet) {
            boolean success = SensorManager.getRotationMatrix(
                    rotationMatrix,
                    null,
                    lastAccelerometer,
                    lastMagnetometer
            );

            if (!success) {
                return;
            }

            SensorManager.getOrientation(rotationMatrix, orientation);

            float azimuthInRadians = orientation[0];
            float azimuthInDegrees = (float) Math.toDegrees(azimuthInRadians);

            if (azimuthInDegrees < 0) {
                azimuthInDegrees += 360;
            }

            azimuthView.setText(
                    String.format(Locale.getDefault(), "Azimut : %.0f°", azimuthInDegrees)
            );

            directionView.setText(getDirection(azimuthInDegrees));

            if (needleView != null) {
                needleView.setRotation(-azimuthInDegrees);
            }
        }
    }

    private String getDirection(float degrees) {
        if (degrees >= 337.5f || degrees < 22.5f) {
            return "Nord";
        } else if (degrees >= 22.5f && degrees < 67.5f) {
            return "Nord-Est";
        } else if (degrees >= 67.5f && degrees < 112.5f) {
            return "Est";
        } else if (degrees >= 112.5f && degrees < 157.5f) {
            return "Sud-Est";
        } else if (degrees >= 157.5f && degrees < 202.5f) {
            return "Sud";
        } else if (degrees >= 202.5f && degrees < 247.5f) {
            return "Sud-Ouest";
        } else if (degrees >= 247.5f && degrees < 292.5f) {
            return "Ouest";
        } else if (degrees >= 292.5f && degrees < 337.5f) {
            return "Nord-Ouest";
        } else {
            return "Nord";
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Pas nécessaire pour ce lab.
    }
}