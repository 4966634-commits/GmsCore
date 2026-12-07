package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class as5 implements wr5 {
    public final wr5 a;
    public ArrayList<f22> b = new ArrayList<>();

    public as5(@NonNull wr5 wr5Var) {
        this.a = wr5Var;
    }

    @Override // com.oplus.aiunit.vision.wr5
    public List<BTDevice> a() {
        return this.a.a();
    }

    @Override // com.oplus.aiunit.vision.wr5
    public boolean b(MessageEvent messageEvent) {
        return this.a.b(messageEvent);
    }

    @Override // com.oplus.aiunit.vision.wr5
    public List<String> c() {
        return this.a.c();
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void d(t1 t1Var) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = jf8.a().getApplicationContext().getPackageManager();
        if (packageManager == null) {
            t1Var.a(1);
            f2b.c("DeviceConnectionOverseaImpl", "[checkAPIConnect] packagemanager is null");
            return;
        }
        boolean zM = m(packageManager, "com.google.android.wearable.app");
        f2b.c("DeviceConnectionOverseaImpl", "[checkAPIConnect] wear os is not install wearOsInstalled is " + zM);
        if (zM) {
            t1Var.onConnected();
        } else {
            t1Var.a(3);
        }
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void e(ykd ykdVar) {
        this.a.e(ykdVar);
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void f(@NonNull f22 f22Var) {
        if (f22Var == null) {
            f2b.c("DeviceConnectionOverseaImpl", "[getConnectedNodeInternal] no callback");
        } else {
            l(f22Var);
            k(f22Var);
        }
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void g(f22 f22Var) {
        f2b.c("DeviceConnectionOverseaImpl", "[removeDeviceFindCallback]");
        this.b.remove(f22Var);
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void h(String str, String str2, String str3) {
        this.a.h(str, str2, str3);
    }

    @Override // com.oplus.aiunit.vision.wr5
    public String i(String str) {
        return this.a.i(str);
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void init(Context context) {
        this.a.init(context);
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void j(ykd ykdVar) {
        this.a.j(ykdVar);
    }

    public final void k(@NonNull f22 f22Var) {
        if (f22Var == null) {
            f2b.c("DeviceConnectionOverseaImpl", "[getConnectedNodeInternal] no callback");
            return;
        }
        l(f22Var);
        lo4.managerApi.s(new up7(f22Var));
    }

    public final void l(f22 f22Var) {
        f2b.c("DeviceConnectionOverseaImpl", "[manageDeviceFindCallback]");
        if (this.b.contains(f22Var)) {
            return;
        }
        this.b.add(f22Var);
    }

    public final boolean m(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        try {
            f2b.c("DeviceConnectionOverseaImpl", "testPackageInfo() called " + packageManager.getPackageInfo(str, 16384));
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            f2b.c("DeviceConnectionOverseaImpl", "testPackageInfo() called " + e);
            return false;
        }
    }
}
