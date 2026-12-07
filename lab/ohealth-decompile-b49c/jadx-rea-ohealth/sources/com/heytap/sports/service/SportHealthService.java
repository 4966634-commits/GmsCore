package com.heytap.sports.service;

import android.app.Service;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.service.helper.NotificationHelper;
import com.oplus.aiunit.vision.b8l;
import com.oplus.aiunit.vision.bdl;
import com.oplus.aiunit.vision.ddl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ngd;
import com.oplus.aiunit.vision.yd5;

/* loaded from: classes7.dex */
public class SportHealthService extends Service {
    public b8l i;
    public ddl j;
    public yd5 k;
    public Binder l;
    public volatile Looper m;
    public volatile b n;
    public NotificationHelper o;
    public ngd p = new a();

    public class a implements ngd {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.ngd
        public void a(int i, long j) {
            SportHealthService.this.j.f(i, j);
        }

        @Override // com.oplus.aiunit.vision.ngd
        public void b() {
            SportHealthService.this.j.g();
        }
    }

    public final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            SportHealthService.this.j((Intent) message.obj);
            SportHealthService.this.stopSelf(message.arg1);
        }
    }

    public class c extends Binder {
        public c() {
        }

        public void a() {
            f2b.o("SportHealthService", "SportHealthBinder  addStepListener  ");
            SportHealthService.this.h(false);
        }

        public void b(Intent intent) {
            if (SportHealthService.this.n == null) {
                HandlerThread handlerThread = new HandlerThread("SportHealthService");
                handlerThread.start();
                SportHealthService.this.m = handlerThread.getLooper();
                SportHealthService sportHealthService = SportHealthService.this;
                SportHealthService sportHealthService2 = SportHealthService.this;
                sportHealthService.n = sportHealthService2.new b(sportHealthService2.m);
            }
            SportHealthService sportHealthService3 = SportHealthService.this;
            sportHealthService3.onStart(intent, sportHealthService3.n.obtainMessage().arg1);
        }
    }

    public final void h(boolean z) {
        f2b.c("SportHealthService", "addStepCounterListener");
        if (this.i != null) {
            f2b.o("SportHealthService", "已经注册TYPE_STEP_COUNTER");
            this.i.b();
            this.k.Y(this.i.f());
            return;
        }
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        if (sensorManager == null) {
            f2b.g("SportHealthService", "sensorManager is null");
            return;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(19);
        if (defaultSensor == null) {
            f2b.g("SportHealthService", "countSensor is null");
            return;
        }
        b8l b8lVar = new b8l(getApplicationContext(), this.p, z);
        this.i = b8lVar;
        boolean zRegisterListener = sensorManager.registerListener(b8lVar, defaultSensor, 0);
        f2b.o("SportHealthService", "countSensor, registerSucc = " + zRegisterListener);
        if (zRegisterListener) {
            return;
        }
        this.i = null;
    }

    public final boolean i() {
        return getPackageManager().hasSystemFeature("android.hardware.sensor.stepcounter");
    }

    public final void j(Intent intent) {
        f2b.o("SportHealthService", "onHandleIntent");
        k(intent);
    }

    public final void k(Intent intent) {
        f2b.o("SportHealthService", TtmlNode.START);
        if (intent != null) {
            boolean booleanExtra = intent.getBooleanExtra("intent_name_boot", false);
            if (i()) {
                h(booleanExtra);
            }
        } else if (i()) {
            h(false);
        }
        this.k.C(this);
        this.k.X();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        f2b.c("SportHealthService", "onBind:");
        return this.l;
    }

    @Override // android.app.Service
    public void onCreate() {
        f2b.c("SportHealthService", "onCreate:");
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread("SportHealthService");
        handlerThread.start();
        this.m = handlerThread.getLooper();
        this.n = new b(this.m);
        ddl ddlVarJ = bdl.i().j();
        this.j = ddlVarJ;
        this.k = ddlVarJ.b();
        this.l = new c();
        NotificationHelper notificationHelperJ = NotificationHelper.k().j(this);
        this.o = notificationHelperJ;
        notificationHelperJ.i();
        f2b.u("SportHealthService", "mSportsStatisticsDisposable setup");
    }

    @Override // android.app.Service
    public void onDestroy() {
        f2b.c("SportHealthService", "onDestroy:");
        b8l b8lVar = this.i;
        if (b8lVar != null) {
            b8lVar.m();
            SensorManager sensorManager = (SensorManager) getSystemService("sensor");
            if (sensorManager == null) {
                return;
            } else {
                sensorManager.unregisterListener(this.i);
            }
        }
        this.k.I();
        this.m.quit();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        f2b.o("SportHealthService", "onStart ");
        Message messageObtainMessage = this.n.obtainMessage();
        messageObtainMessage.arg1 = i;
        messageObtainMessage.obj = intent;
        this.n.sendMessage(messageObtainMessage);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        f2b.c("SportHealthService", "onStartCommand:");
        onStart(intent, i2);
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        f2b.c("SportHealthService", "onUnbind:");
        return super.onUnbind(intent);
    }
}
