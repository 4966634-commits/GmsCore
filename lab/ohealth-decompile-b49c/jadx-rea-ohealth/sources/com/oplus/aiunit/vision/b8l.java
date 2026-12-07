package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.SystemClock;
import androidx.media3.common.C;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes7.dex */
public class b8l implements SensorEventListener {
    public int a;
    public int b;
    public String c;
    public boolean d;
    public boolean e;
    public Context g;
    public ngd h;
    public boolean i;
    public boolean f = true;
    public BroadcastReceiver j = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.TIME_SET".equals(intent.getAction()) || "android.intent.action.TIME_TICK".equals(intent.getAction()) || "SPORT_STEP_DATA_DETAILS_REFRESH".equals(intent.getAction())) {
                b8l.this.e();
            }
        }
    }

    public class b implements SensorEventListener {
        public final /* synthetic */ SensorManager a;

        public b(SensorManager sensorManager) {
            this.a = sensorManager;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 19) {
                b8l.this.l(sensorEvent);
                this.a.unregisterListener(this);
            }
        }
    }

    public b8l(Context context, ngd ngdVar, boolean z) {
        this.a = 0;
        this.b = 0;
        this.d = true;
        this.e = false;
        this.i = false;
        this.g = context;
        this.i = z;
        this.h = ngdVar;
        this.b = (int) pve.b(context);
        this.d = pve.a(this.g);
        this.c = pve.h(this.g);
        this.a = (int) pve.g(this.g);
        this.e = pve.f(this.g);
        f2b.g("StepCounter", "mShutdown : " + this.e);
        if (this.i || k()) {
            this.e = true;
            pve.m(this.g, true);
            f2b.g("StepCounter", "StepCounter : mShutdown = true");
        }
        e();
        h();
    }

    public void b() {
        SensorManager sensorManager = (SensorManager) this.g.getSystemService("sensor");
        Sensor defaultSensor = sensorManager.getDefaultSensor(19);
        if (defaultSensor == null) {
            return;
        }
        f2b.o("StepCounter", "activateSensor");
        f2b.c("StepCounter", "activateSensor registerSucc = " + sensorManager.registerListener(new b(sensorManager), defaultSensor, 0));
    }

    public final void c(int i, long j) {
        int i2 = i - this.a;
        f2b.o("StepCounter", "calStepCount | counterStep=" + i + " sensorTimeStamp=" + j + " step=" + i2 + " sCurrStep=" + this.b);
        if (i2 < this.b) {
            return;
        }
        this.b = i2;
        if (i2 < 0) {
            f2b.g("StepCounter", "calStepCount() < 0");
            d(i);
        }
        pve.j(this.g, this.b);
        pve.k(this.g, SystemClock.elapsedRealtime());
        pve.l(this.g, i);
        f2b.c("StepCounter", "counterStep : " + i + " --- sOffsetStep : " + this.a + " --- sCurrStep : " + this.b);
        n(j);
    }

    public final void d(int i) {
        f2b.c("StepCounter", "enter cleanStep");
        this.b = 0;
        this.a = i;
        pve.n(this.g, i);
        this.d = false;
        pve.i(this.g, false);
        f2b.g("StepCounter", "mCleanStep : 清除步数，步数归零");
    }

    public synchronized void e() {
        try {
            if (!g().equals(this.c)) {
                f2b.c("StepCounter", "dateChangeCleanStep is enter");
                this.d = true;
                pve.i(this.g, true);
                String strG = g();
                this.c = strG;
                pve.o(this.g, strG);
                this.e = false;
                pve.m(this.g, false);
                this.i = false;
                this.b = 0;
                pve.j(this.g, 0);
                ngd ngdVar = this.h;
                if (ngdVar != null) {
                    ngdVar.b();
                }
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public int f() {
        int iB = (int) pve.b(this.g);
        this.b = iB;
        return iB;
    }

    public final String g() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
    }

    public final void h() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("SPORT_STEP_DATA_DETAILS_REFRESH");
        orf.a(this.g, this.j, intentFilter, 2);
    }

    public final void i(int i) {
        int iB = i - ((int) pve.b(this.g));
        this.a = iB;
        pve.n(this.g, iB);
        this.e = false;
        pve.m(this.g, false);
    }

    public final boolean j(int i) {
        if (this.f) {
            if (i < pve.d(this.g)) {
                f2b.g("StepCounter", "shutdownByCounterStep: counterStep < LastSensorStep");
                return true;
            }
            this.f = false;
        }
        return false;
    }

    public final boolean k() {
        if (pve.c(this.g) <= SystemClock.elapsedRealtime()) {
            return false;
        }
        f2b.g("StepCounter", "shutdownBySystemRunningTime : ElapsedRealtime > elapsedRealtime");
        return true;
    }

    public final void l(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 19) {
            int i = (int) sensorEvent.values[0];
            f2b.c("StepCounter", "传感器： " + i + "; timestamp: " + sensorEvent.timestamp);
            if (this.d) {
                d(i);
                return;
            }
            if (this.e || j(i)) {
                f2b.g("StepCounter", "onSensorChanged shutdown");
                i(i);
            }
            c(i, sensorEvent.timestamp / C.NANOS_PER_SECOND);
        }
    }

    public void m() {
        this.g.unregisterReceiver(this.j);
    }

    public final void n(long j) {
        e();
        ngd ngdVar = this.h;
        if (ngdVar != null) {
            ngdVar.a(this.b, j);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        l(sensorEvent);
    }
}
