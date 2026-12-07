package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.un4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class u6k implements un4.a {
    public final String i;
    public final int j;
    public final int k;
    public final int l;
    public final Map<String, List<un4.a>> m;
    public volatile boolean n;

    public static class a {
        public static final u6k a = new u6k();
    }

    public static u6k g() {
        return a.a;
    }

    public static u6k i() {
        f2b.o("Data-Sync", "Init sport file receiver");
        return a.a;
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void a(String str, yn7 yn7Var) {
        f(str, yn7Var, 2);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void b(String str, yn7 yn7Var) {
        f(str, yn7Var, 3);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public void c(String str, yn7 yn7Var) {
        f2b.o("Data-Sync", "On sport file requested, fileName=" + yn7Var.b() + ", taskId=" + yn7Var.h() + ", fileSize=" + yn7Var.c());
        h(yn7Var);
        f(str, yn7Var, 1);
    }

    public void e(String str, un4.a aVar) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        l();
        synchronized (this.m) {
            try {
                List<un4.a> arrayList = this.m.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.m.put(str, arrayList);
                }
                arrayList.add(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(String str, yn7 yn7Var, int i) {
        String strI = yn7Var.i();
        if (TextUtils.isEmpty(strI)) {
            f2b.g("Data-Sync", "File transform uri is null");
            return;
        }
        synchronized (this.m) {
            try {
                List<un4.a> list = this.m.get(strI);
                if (list == null) {
                    return;
                }
                for (un4.a aVar : new ArrayList(list)) {
                    if (i == 1) {
                        aVar.c(str, yn7Var);
                    } else if (i == 2) {
                        aVar.a(str, yn7Var);
                    } else if (i == 3) {
                        aVar.b(str, yn7Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(yn7 yn7Var) {
        if (((Boolean) ur5.d(lo4.managerApi.getCurrentConnectId()).a(new t6k())).booleanValue()) {
            f2b.o("Data-Sync", "Watch1 file transfer request");
            if (j()) {
                f2b.o("Data-Sync", "Watch1 ports relative data is in syncing");
            } else {
                gz0.s().F(yn7Var.h());
                ((IDataSyncService) u1.c().g(IDataSyncService.class)).e3(2);
            }
        }
    }

    public final boolean j() {
        return os5.c();
    }

    public final /* synthetic */ void k(vki vkiVar) throws Throwable {
        gz0.s().O("health_sport_record", this);
        gz0.s().O("sport_record_LS", this);
        gz0.s().O("health_ecg_record", this);
        f2b.o("Data-Sync", "Start register sports file listener");
        boolean zE = gz0.s().E("health_sport_record", this);
        boolean zE2 = gz0.s().E("sport_record_LS", this);
        boolean zE3 = gz0.s().E("health_ecg_record", this);
        f2b.o("Data-Sync", "Register file listener result, " + zE + Consistents.CONTACT_DOS + zE2 + Consistents.CONTACT_DOS + zE3);
        if (zE && zE2 && zE3) {
            this.n = true;
        }
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final void l() {
        if (this.n) {
            return;
        }
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.s6k
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.k(vkiVar);
            }
        }).y(mqh.d()).v();
    }

    public void m(String str, un4.a aVar) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.m) {
            try {
                List<un4.a> list = this.m.get(str);
                if (list != null) {
                    list.remove(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public u6k() {
        this.i = "Data-Sync";
        this.j = 1;
        this.k = 2;
        this.l = 3;
        this.m = new HashMap();
        this.n = false;
        l();
    }
}
