package com.oplus.aiunit.vision;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* loaded from: classes7.dex */
public class hz implements SensorEventListener {
    public SensorManager a;
    public Sensor b;
    public a c;

    public interface a {
        void a(double d);
    }

    public hz() {
        SensorManager sensorManager = (SensorManager) jf8.a().getSystemService("sensor");
        this.a = sensorManager;
        this.b = sensorManager.getDefaultSensor(6);
    }

    public boolean a() {
        return false;
    }

    public void b() {
        this.c = null;
        this.a.unregisterListener(this, this.b);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (this.c == null) {
            return;
        }
        f2b.c("onAltitudeChanged", "pressure:" + sensorEvent.values[0]);
        this.c.a((1.0d - Math.pow(((double) sensorEvent.values[0]) / 1013.25d, 1.9029495718363463E-4d)) * 4.433E7d);
    }

    public void registerListener(a aVar) {
        this.c = aVar;
        this.a.registerListener(this, this.b, 3);
    }
}
