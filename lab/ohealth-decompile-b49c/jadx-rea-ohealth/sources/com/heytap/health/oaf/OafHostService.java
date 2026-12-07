package com.heytap.health.oaf;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.heytap.health.base.base.BaseService;
import com.oplus.aiunit.vision.l07;
import com.oplus.aiunit.vision.r6p;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes10.dex */
public class OafHostService extends BaseService {
    public static void b(Context context) {
        Intent intent = new Intent(context, (Class<?>) OafHostService.class);
        intent.setPackage(context.getPackageName());
        try {
            context.startService(intent);
        } catch (Exception e) {
            r6p.k("OafHostService", "init: with exception " + e);
        }
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        OafHost.k(this).i(printWriter, strArr);
        l07.a.b(printWriter, strArr);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return OafHost.k(this).l();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        r6p.d("OafHostService", "onCreate: ");
        OafHost.k(this).q();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        r6p.d("OafHostService", "onDestroy: ");
    }

    @Override // com.heytap.health.base.base.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }
}
