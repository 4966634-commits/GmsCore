package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Binder;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.epona.ipc.local.RemoteTransfer;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class mde {
    public static mde d;
    public volatile boolean a = false;
    public Context b;
    public fu0 c;

    public static mde a() {
        if (d == null) {
            synchronized (mde.class) {
                try {
                    if (d == null) {
                        d = new mde();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public synchronized void b(@NonNull Context context) {
        if (this.a) {
            return;
        }
        this.a = true;
        this.b = context instanceof Application ? context : context.getApplicationContext();
        this.c = new fu0(context);
        j4i.a();
        Context context2 = this.b;
        if (context2 != null && TextUtils.equals(context2.getPackageName(), RemoteTransfer.APP_PLATFORM_PACKAGE_NAME)) {
            v1e.e(this.b);
            w75.e().f(this.b);
        }
    }

    public boolean c() {
        return !w75.e().g();
    }

    public boolean d(String str, String str2, String str3) {
        if (Binder.getCallingUid() == 1000) {
            return true;
        }
        String strC = g00.e.c(this.b, Binder.getCallingUid(), Binder.getCallingPid());
        if (TextUtils.isEmpty(str)) {
            v1e.c("Epona Authentication Failed Cause Component Empty : " + strC);
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            v1e.c("Epona Authentication Failed Cause ActionName Empty : " + strC);
            return false;
        }
        if (TextUtils.isEmpty(str3)) {
            v1e.c("Epona Authentication Failed Cause Register Package Empty : " + strC);
            return false;
        }
        v1e.b("Start epona verify Component : [" + str + "] action : [" + str2 + "] register pacage : [" + str3 + "] caller pacakge : [" + strC + "]");
        if (this.c.b("728E6B5E6D3FAA00E2DE12CC464D027BFFE2DD87329967F72028F2FD13C122E9")) {
            v1e.b("Epona verity SUCCESS cause local version, Caller Package [" + strC + "]");
            return true;
        }
        if (TextUtils.isEmpty(strC)) {
            v1e.c("Get caller package is null");
            String[] packagesForUid = this.b.getPackageManager().getPackagesForUid(Binder.getCallingUid());
            if (packagesForUid == null || packagesForUid.length <= 0) {
                v1e.c("Get packages Error : Calling pid [" + Binder.getCallingPid() + "] Calling uid [" + Binder.getCallingUid() + "]");
                return false;
            }
            v1e.c("Get UID [" + Binder.getCallingUid() + "] PID [" + Binder.getCallingPid() + "] Packages [" + Arrays.toString(packagesForUid) + "]");
            strC = packagesForUid[0];
        }
        String strE = w13.e(this.b, strC);
        if (this.c.b(strE)) {
            v1e.b("Epona verity SUCCESS Caller Package [" + strC + "] is platform signature");
            return true;
        }
        if (!TextUtils.equals(RemoteTransfer.APP_PLATFORM_PACKAGE_NAME, str3)) {
            boolean zEquals = TextUtils.equals(w13.d(this.b, str3), w13.d(this.b, strC));
            StringBuilder sb = new StringBuilder();
            sb.append("Epona verity ");
            sb.append(zEquals ? "SUCCESS" : "FAILED");
            sb.append(" Caller : [");
            sb.append(strC);
            sb.append("] Component : [");
            sb.append(str);
            sb.append("] ActionName : [");
            sb.append(str2);
            sb.append("]");
            v1e.b(sb.toString());
            return zEquals;
        }
        if (TextUtils.equals(RemoteTransfer.APP_PLATFORM_PACKAGE_NAME, strC)) {
            return true;
        }
        if (this.c.a(strC, strE)) {
            boolean zD = this.c.d(strC, str, str2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Epona verity ");
            sb2.append(zD ? "SUCCESS" : "FAILED");
            sb2.append(" Caller : [");
            sb2.append(strC);
            sb2.append("] Component : [");
            sb2.append(str);
            sb2.append("] ActionName : [");
            sb2.append(str2);
            sb2.append("]");
            v1e.b(sb2.toString());
            return zD;
        }
        nu0 nu0VarC = uu0.c(this.b, strC);
        int iB = nu0VarC.b();
        if (iB != 1001) {
            v1e.c("Epona Authentication Failed " + cj3.a(iB) + " Package : " + strC);
            return false;
        }
        this.c.c(strC, nu0VarC, strE);
        boolean zD2 = this.c.d(strC, str, str2);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Epona verity ");
        sb3.append(zD2 ? "SUCCESS" : "FAILED");
        sb3.append(" Caller : [");
        sb3.append(strC);
        sb3.append("] Component : [");
        sb3.append(str);
        sb3.append("] ActionName : [");
        sb3.append(str2);
        sb3.append("]");
        v1e.b(sb3.toString());
        return zD2;
    }
}
