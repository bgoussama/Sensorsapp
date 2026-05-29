package com.example.sensors.fragments;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.sensors.R;

public class StepCounterFragment extends Fragment implements SensorEventListener {

    private static final int REQUEST_ACTIVITY_RECOGNITION = 100;

    private SensorManager sensorManager;
    private Sensor stepCounterSensor;

    private TextView totalStepsView;
    private TextView sessionStepsView;
    private TextView errorView;

    private float initialSteps = -1;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);

        if (sensorManager != null) {
            stepCounterSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);
        }
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_step_counter, container, false);

        totalStepsView = view.findViewById(R.id.steps_total);
        sessionStepsView = view.findViewById(R.id.steps_session);
        errorView = view.findViewById(R.id.sensor_not_found);

        if (stepCounterSensor == null) {
            errorView.setVisibility(View.VISIBLE);
            errorView.setText("Compteur de pas non disponible sur cet appareil");
            totalStepsView.setText("0");
            sessionStepsView.setText("0");
        } else {
            errorView.setVisibility(View.GONE);
            checkPermission();
        }

        return view;
    }

    private void checkPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            if (ContextCompat.checkSelfPermission(
                    requireContext(),
                    Manifest.permission.ACTIVITY_RECOGNITION
            ) != PackageManager.PERMISSION_GRANTED) {

                requestPermissions(
                        new String[]{Manifest.permission.ACTIVITY_RECOGNITION},
                        REQUEST_ACTIVITY_RECOGNITION
                );
            }
        }
    }

    private boolean hasActivityRecognitionPermission() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            return true;
        }

        return ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACTIVITY_RECOGNITION
        ) == PackageManager.PERMISSION_GRANTED;
    }

    @Override
    public void onResume() {
        super.onResume();

        if (sensorManager != null && stepCounterSensor != null && hasActivityRecognitionPermission()) {
            sensorManager.registerListener(
                    this,
                    stepCounterSensor,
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
        if (event == null || event.values.length == 0) {
            return;
        }

        float totalSteps = event.values[0];

        if (initialSteps == -1) {
            initialSteps = totalSteps;
        }

        float sessionSteps = totalSteps - initialSteps;

        totalStepsView.setText(String.valueOf((int) totalSteps));
        sessionStepsView.setText(String.valueOf((int) sessionSteps));
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Pas nécessaire pour ce lab.
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_ACTIVITY_RECOGNITION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                errorView.setVisibility(View.GONE);

                if (sensorManager != null && stepCounterSensor != null) {
                    sensorManager.registerListener(
                            this,
                            stepCounterSensor,
                            SensorManager.SENSOR_DELAY_UI
                    );
                }
            } else {
                errorView.setVisibility(View.VISIBLE);
                errorView.setText("Permission ACTIVITY_RECOGNITION refusée");
            }
        }
    }
}