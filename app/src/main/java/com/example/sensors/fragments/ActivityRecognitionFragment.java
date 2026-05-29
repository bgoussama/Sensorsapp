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

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.sensors.R;

import java.util.Locale;

public class ActivityRecognitionFragment extends Fragment implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor accelerometer;

    private TextView xView;
    private TextView yView;
    private TextView zView;
    private TextView magnitudeView;
    private TextView activityView;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);

        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        }
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_activity_recognition, container, false);

        xView = view.findViewById(R.id.axis_x);
        yView = view.findViewById(R.id.axis_y);
        zView = view.findViewById(R.id.axis_z);
        magnitudeView = view.findViewById(R.id.magnitude);
        activityView = view.findViewById(R.id.activity_detected);

        if (accelerometer == null) {
            xView.setText("X : indisponible");
            yView.setText("Y : indisponible");
            zView.setText("Z : indisponible");
            magnitudeView.setText("Magnitude : indisponible");
            activityView.setText("Accéléromètre non disponible sur cet appareil");
        } else {
            activityView.setText("En attente des données...");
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

        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];

        float magnitude = (float) Math.sqrt((x * x) + (y * y) + (z * z));

        xView.setText(String.format(Locale.getDefault(), "X : %.2f", x));
        yView.setText(String.format(Locale.getDefault(), "Y : %.2f", y));
        zView.setText(String.format(Locale.getDefault(), "Z : %.2f", z));
        magnitudeView.setText(String.format(Locale.getDefault(), "Magnitude : %.2f", magnitude));

        String activity;

        if (magnitude > 15.0f) {
            activity = "Mouvement brusque";
        } else if (magnitude > 11.0f || magnitude < 8.5f) {
            activity = "Marche probable";
        } else if (Math.abs(magnitude - 9.81f) < 0.5f) {
            activity = "Téléphone stable";
        } else {
            activity = "Activité inconnue";
        }

        activityView.setText(activity);
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Pas nécessaire pour ce lab.
    }
}