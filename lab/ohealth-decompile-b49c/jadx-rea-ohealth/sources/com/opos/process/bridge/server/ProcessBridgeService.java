package com.opos.process.bridge.server;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.oplus.aiunit.vision.jze;
import com.oplus.aiunit.vision.kze;
import com.oplus.aiunit.vision.r2i;
import com.oplus.aiunit.vision.s2i;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class ProcessBridgeService extends Service {
    public IBinder a(Intent intent) {
        HashMap map = new HashMap();
        String stringExtra = intent.getStringExtra("callingPackage");
        ProcessBridgeLog.d("ProcessBridgeService", "callingPackage:" + stringExtra);
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        s2i s2iVarA = new s2i.a().c(getApplicationContext()).b(stringExtra).d(intent.getExtras()).e(map).a();
        Iterator<r2i> it = jze.a().b().iterator();
        if (!it.hasNext()) {
            ProcessBridgeLog.d("ProcessBridgeService", "return ProcessBridgeBinder");
            return new ProcessBridgeBinder(getApplicationContext(), map);
        }
        r2i next = it.next();
        next.a(s2iVarA);
        ProcessBridgeLog.d("ProcessBridgeService", "PreLinkServerInterceptor: " + next.getClass().getName() + ", result:" + ((Object) null));
        throw null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ProcessBridgeLog.d("ProcessBridgeService", "onBind");
        return a(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        kze.b().a(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        kze.b().c(this);
    }
}
