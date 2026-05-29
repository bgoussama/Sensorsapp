package com.example.sensors.utils;

import android.hardware.Sensor;
import android.os.Build;

public class SensorFormatter {

    public static String formatSensorInfo(Sensor sensor) {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(sensor.getName()).append("\n");
        sb.append("Vendor: ").append(sensor.getVendor()).append("\n");
        sb.append("Version: ").append(sensor.getVersion()).append("\n");
        sb.append("Type: ").append(sensor.getType()).append("\n");
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT_WATCH) {
            sb.append("String Type: ").append(sensor.getStringType()).append("\n");
        }
        
        sb.append("Resolution: ").append(sensor.getResolution()).append("\n");
        sb.append("Power: ").append(sensor.getPower()).append(" mA\n");
        sb.append("Maximum Range: ").append(sensor.getMaximumRange()).append("\n");
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.GINGERBREAD) {
            sb.append("Min Delay: ").append(sensor.getMinDelay()).append(" us\n");
        }
        
        return sb.toString();
    }
}
