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

public class MotionSensorFragment extends Fragment implements SensorEventListener {

    private static final String ARG_SENSOR_TYPE = "sensor_type";
    private static final String ARG_TITLE = "title";

    private int sensorType;
    private String title;

    private SensorManager sensorManager;
    private Sensor sensor;
    private TextView titleView, nameView, xView, yView, zView, magnitudeView, errorView;

    public static MotionSensorFragment newInstance(int sensorType, String title) {
        MotionSensorFragment fragment = new MotionSensorFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_SENSOR_TYPE, sensorType);
        args.putString(ARG_TITLE, title);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            sensorType = getArguments().getInt(ARG_SENSOR_TYPE);
            title = getArguments().getString(ARG_TITLE);
        }
        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        sensor = sensorManager.getDefaultSensor(sensorType);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_motion_sensor, container, false);
        titleView = view.findViewById(R.id.sensor_title);
        nameView = view.findViewById(R.id.sensor_name);
        xView = view.findViewById(R.id.axis_x);
        yView = view.findViewById(R.id.axis_y);
        zView = view.findViewById(R.id.axis_z);
        magnitudeView = view.findViewById(R.id.magnitude);
        errorView = view.findViewById(R.id.sensor_not_found);

        titleView.setText(title);
        if (sensor != null) {
            nameView.setText(sensor.getName());
        } else {
            errorView.setVisibility(View.VISIBLE);
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (sensor != null) {
            sensorManager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];
        float magnitude = (float) Math.sqrt(x * x + y * y + z * z);

        xView.setText(String.format(Locale.getDefault(), "X: %.2f", x));
        yView.setText(String.format(Locale.getDefault(), "Y: %.2f", y));
        zView.setText(String.format(Locale.getDefault(), "Z: %.2f", z));
        magnitudeView.setText(String.format(Locale.getDefault(), "Magnitude: %.2f", magnitude));
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}
}
