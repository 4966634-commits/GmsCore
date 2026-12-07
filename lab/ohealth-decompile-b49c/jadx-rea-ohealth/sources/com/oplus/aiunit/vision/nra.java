package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.oplus.aiunit.vision.zea;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Response;

/* loaded from: classes7.dex */
public class nra implements zea {
    @Override // com.oplus.aiunit.vision.zea
    public void a(zea.a aVar) {
        String componentName = aVar.request().getComponentName();
        if (c(componentName)) {
            aVar.a();
            return;
        }
        Call$Callback call$CallbackCallback = aVar.callback();
        ApplicationInfo applicationInfoA = new nh0().a(componentName);
        if (applicationInfoA == null) {
            s2b.c("Epona->LaunchComponentInterceptor", "find component:%s failed", componentName);
            call$CallbackCallback.onReceive(Response.defaultErrorResponse());
        } else if (d(b(applicationInfoA.packageName), componentName)) {
            aVar.a();
        } else {
            s2b.c("Epona->LaunchComponentInterceptor", "launch component:%s failed", componentName);
            call$CallbackCallback.onReceive(Response.defaultErrorResponse());
        }
    }

    public final Uri b(String str) {
        return Uri.parse("content://" + str + ".oplus.epona");
    }

    public final boolean c(String str) {
        return az6.m().a(str) != null;
    }

    public boolean d(Uri uri, String str) {
        Context contextG = az6.g();
        if (contextG == null) {
            return false;
        }
        try {
            Bundle bundleCall = contextG.getContentResolver().call(uri, "launchComponent", (String) null, (Bundle) null);
            boolean z = bundleCall.getBoolean("KEY_LAUNCH_SUCCESS");
            IBinder binder = bundleCall.getBinder("KEY_REMOTE_TRANSFER");
            if (z && binder != null) {
                hl1.c().d(str, binder);
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }
}
