package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import com.heytap.epona.Response;
import com.heytap.epona.ipc.local.RemoteTransfer;
import com.oplus.aiunit.vision.wea;

/* loaded from: classes8.dex */
public class ora implements wea {
    @Override // com.oplus.aiunit.vision.wea
    public void a(wea.a aVar) {
        String componentName = aVar.request().getComponentName();
        if (c(componentName)) {
            o2b.b("LaunchComponentInterceptor", "RemoteTransfer with componentName = %s found. Proceed", componentName);
            aVar.a();
            return;
        }
        zn2 zn2VarCallback = aVar.callback();
        ApplicationInfo applicationInfoA = new oh0().a(componentName);
        if (applicationInfoA == null) {
            o2b.b("LaunchComponentInterceptor", "find component:%s failed", componentName);
            zn2VarCallback.onReceive(Response.defaultErrorResponse());
        } else if (d(b(applicationInfoA.packageName))) {
            aVar.a();
        } else {
            o2b.b("LaunchComponentInterceptor", "launch component:%s failed", componentName);
            zn2VarCallback.onReceive(Response.defaultErrorResponse());
        }
    }

    public final Uri b(String str) {
        return Uri.parse("content://" + str + ".epona");
    }

    public final boolean c(String str) {
        return RemoteTransfer.getInstance().findRemoteTransfer(str) != null;
    }

    public final boolean d(Uri uri) {
        Context contextF = bz6.f();
        if (contextF == null) {
            return false;
        }
        try {
            return contextF.getContentResolver().call(uri, "launchComponent", (String) null, (Bundle) null).getBoolean("KEY_LAUNCH_SUCCESS");
        } catch (Exception unused) {
            return false;
        }
    }
}
