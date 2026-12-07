package com.heytap.sports.service;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.util.ArraySet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.base.base.BaseService;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.xim;
import com.oplus.wearable.linkservice.sdk.Node;

/* loaded from: classes7.dex */
public class BgConnect extends BaseService {
    public static final ServiceConnection i = new a();
    public static int j = 0;
    public static Notification k = null;
    public static up4.b l = new b();

    public class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public class b implements up4.b {
        @Override // com.oplus.aiunit.vision.up4.b
        public void J(@NonNull Node node, @NonNull mvc mvcVar) {
            if (mvcVar == mvc.e.e) {
                BgConnect.c(jf8.a(), BgConnect.j, BgConnect.k);
            } else if (mvcVar == mvc.j.e && lo4.managerApi.getBoundDeviceInfos().isEmpty()) {
                BgConnect.d(jf8.a());
            }
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
            arraySet.add(mvc.e.e);
            arraySet.add(mvc.j.e);
        }
    }

    public static void b() {
        lo4.devicePrimary.nodeApi.b(l);
    }

    public static void c(Context context, int i2, Notification notification) {
        f2b.o("BgConnect", "startBgConnectService start");
        try {
            if (notification == null) {
                return;
            }
            try {
            } catch (Exception e) {
                f2b.g("BgConnect", "startBgConnectService error " + e.getMessage());
            }
            if (lo4.managerApi.getBoundDeviceInfos().isEmpty()) {
                f2b.o("BgConnect", "startBgConnectService device empty");
                j = i2;
                k = notification;
                return;
            }
            if (xim.K() || c0f.h(context)) {
                f2b.o("BgConnect", "startBgConnectService: filter");
            } else {
                Intent intent = new Intent();
                intent.setClass(context, BgConnect.class);
                intent.putExtra("notificationId", i2);
                intent.putExtra("notification", notification);
                try {
                    context.bindService(intent, i, 1);
                } catch (Exception e2) {
                    f2b.g("BgConnect", "startBgConnectService: error " + e2);
                }
                f2b.o("BgConnect", "startBgConnectService: ");
            }
        } finally {
            f2b.g("BgConnect", "startBgConnectService finally ");
        }
    }

    public static void d(Context context) {
        j = 0;
        k = null;
        if (lo4.managerApi.getBoundDeviceInfos().isEmpty() || c0f.h(context)) {
            return;
        }
        new Intent().setClass(context, BgConnect.class);
        try {
            context.unbindService(i);
        } catch (Exception e) {
            f2b.v("BgConnect", "stopBgConnectService: error " + e);
        }
        f2b.o("BgConnect", "stopBgConnectService: ");
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        Notification notification = (Notification) intent.getParcelableExtra("notification");
        int intExtra = intent.getIntExtra("notificationId", 0);
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(intExtra, notification, 16);
        } else {
            startForeground(intExtra, notification);
        }
        return new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f2b.c("BgConnect", "onCreate:");
        b();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        stopForeground(true);
        return super.onUnbind(intent);
    }
}
