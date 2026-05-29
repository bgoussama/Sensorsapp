package com.example.sensors.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

public class LineChartView extends View {
    private final List<Float> values = new ArrayList<>();
    private final int MAX_POINTS = 80;
    private final Paint linePaint = new Paint();
    private final Paint axisPaint = new Paint();
    private final Paint textPaint = new Paint();
    private final Path path = new Path();

    public LineChartView(Context context, AttributeSet attrs) {
        super(context, attrs);
        linePaint.setColor(Color.BLUE);
        linePaint.setStrokeWidth(5f);
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setAntiAlias(true);

        axisPaint.setColor(Color.BLACK);
        axisPaint.setStrokeWidth(3f);

        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(30f);
    }

    public void addValue(float value) {
        values.add(value);
        if (values.size() > MAX_POINTS) {
            values.remove(0);
        }
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (values.isEmpty()) return;

        float width = getWidth();
        float height = getHeight();
        float padding = 50f;

        // Draw axes
        canvas.drawLine(padding, padding, padding, height - padding, axisPaint);
        canvas.drawLine(padding, height - padding, width - padding, height - padding, axisPaint);

        float min = values.get(0);
        float max = values.get(0);
        for (float v : values) {
            if (v < min) min = v;
            if (v > max) max = v;
        }

        // Add some margin to min/max for better visualization
        float range = Math.max(max - min, 1.0f);
        float dataHeight = height - 2 * padding;
        float dataWidth = width - 2 * padding;

        path.reset();
        for (int i = 0; i < values.size(); i++) {
            float x = padding + (i * dataWidth / (MAX_POINTS - 1));
            float y = (height - padding) - ((values.get(i) - min) / range * dataHeight);
            if (i == 0) {
                path.moveTo(x, y);
            } else {
                path.lineTo(x, y);
            }
        }
        canvas.drawPath(path, linePaint);

        canvas.drawText(String.format("%.2f", max), padding + 5, padding + 30, textPaint);
        canvas.drawText(String.format("%.2f", min), padding + 5, height - padding - 5, textPaint);
    }
}
