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
import com.example.sensors.views.LineChartView;

public class SensorGraphFragment extends Fragment implements SensorEventListener {

    public enum Mode { FIRST_VALUE, MAGNITUDE }

    private static final String ARG_SENSOR_TYPE = "sensor_type";
    private static final String ARG_TITLE = "title";
    private static final String ARG_MODE = "mode";

    private int sensorType;
    private String title;
    private Mode mode;

    private SensorManager sensorManager;
    private Sensor sensor;
    private TextView titleView, nameView, valueView, errorView;
    private LineChartView chartView;

    public static SensorGraphFragment newInstance(int sensorType, String title, Mode mode) {
        SensorGraphFragment fragment = new SensorGraphFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_SENSOR_TYPE, sensorType);
        args.putString(ARG_TITLE, title);
        args.putSerializable(ARG_MODE, mode);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            sensorType = getArguments().getInt(ARG_SENSOR_TYPE);
            title = getArguments().getString(ARG_TITLE);
            mode = (Mode) getArguments().getSerializable(ARG_MODE);
        }
        sensorManager = (SensorManager) requireActivity().getSystemService(Context.SENSOR_SERVICE);
        sensor = sensorManager.getDefaultSensor(sensorType);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sensor_graph, container, false);
        titleView = view.findViewById(R.id.sensor_title);
        nameView = view.findViewById(R.id.sensor_name);
        valueView = view.findViewById(R.id.current_value);
        chartView = view.findViewById(R.id.line_chart);
        errorView = view.findViewById(R.id.sensor_not_found);

        titleView.setText(title);
        if (sensor != null) {
            nameView.setText(sensor.getName());
        } else {
            errorView.setVisibility(View.VISIBLE);
            chartView.setVisibility(View.GONE);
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
        float val = 0;
        if (mode == Mode.FIRST_VALUE) {
            val = event.values[0];
        } else if (mode == Mode.MAGNITUDE) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];
            val = (float) Math.sqrt(x * x + y * y + z * z);
        }
        valueView.setText(String.format("%.2f", val));
        chartView.addValue(val);
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}
}
