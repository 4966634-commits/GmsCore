package com.heytap.databaseengineservice;

import android.app.Service;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.oplus.aiunit.vision.wm4;

/* loaded from: classes8.dex */
public class SportHealthDataService extends Service {
    public IBinder i;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        wm4.a("SportDaemonService", "onBind");
        return this.i;
    }

    @Override // android.app.Service
    public void onCreate() {
        try {
            super.onCreate();
            this.i = new OIBinderPool();
        } catch (Exception e) {
            wm4.b("SportDaemonService", "onCreate e:" + e.getMessage());
            stopSelf();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            wm4.a("SportDaemonService", "onDestroy()...");
            super.onDestroy();
        } catch (Exception e) {
            wm4.b("SportDaemonService", "onDestroy e:" + e.getMessage());
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        try {
            wm4.a("SportDaemonService", "onStartCommand()...");
            super.onStartCommand(intent, i, i2);
            return 2;
        } catch (Exception e) {
            wm4.b("SportDaemonService", "onStartCommand e:" + e.getMessage());
            return 2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unbindService(ServiceConnection serviceConnection) {
        try {
            super.unbindService(serviceConnection);
        } catch (Exception e) {
            wm4.b("SportDaemonService", "unbindService e:" + e.getMessage());
        }
    }
}
