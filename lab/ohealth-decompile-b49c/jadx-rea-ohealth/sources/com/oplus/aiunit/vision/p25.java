package com.oplus.aiunit.vision;

import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.store.business.menstrualcycle.MenstrualCycleDeleteHelper;
import com.heytap.databaseengineservice.store.stat.StatFamilySummaryData;
import com.heytap.databaseengineservice.sync.syncdata.MergeVersionType;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthArchiveRecord;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorDetail;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorStat;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthReviewPlan;
import com.heytap.databaseengineservice.sync.thirdsportimport.SyncThirdSportImportOperationRecord;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class p25 {
    public static ConcurrentHashMap<String, AtomicInteger> d = new ConcurrentHashMap<>();
    public static int e = 0;
    public static Integer[] f = {Integer.MIN_VALUE};
    public static Integer[] g = {Integer.MIN_VALUE};
    public static AtomicInteger h = new AtomicInteger(0);
    public static AtomicInteger i = new AtomicInteger(0);
    public static ConcurrentHashMap<String, Boolean> j = new ConcurrentHashMap<>();
    public final String a;
    public final DataSyncOption b;
    public int c;

    public p25(String str, DataSyncOption dataSyncOption) {
        this.a = str;
        this.b = dataSyncOption;
    }

    public static void c(String str) {
        if (o2m.i().q(str)) {
            if (i.getAndIncrement() == 0) {
                q42.syncCloudEncrypt.G(g);
            }
        } else if (h.getAndIncrement() == 0) {
            q42.syncCloudEncrypt.Q(f);
        }
    }

    public final void A() {
        new e9m(this.b).b();
    }

    public final void B() {
        new q9m(this.b).b();
    }

    public final void C() {
        new zfm(this.b).b();
    }

    public final void D() {
        new egm(this.b).b();
    }

    public final void E() {
        Boolean bool = Boolean.TRUE;
        if (bool.equals(j.getOrDefault(this.a + "_TUMBLE_RECORD", bool))) {
            j.put(this.a + "_TUMBLE_RECORD", Boolean.FALSE);
            new ehm().b();
        }
    }

    public final void F() {
        new ghm().k();
    }

    public final void G(boolean z) {
        new a6f(z).o(this.a);
    }

    public final /* synthetic */ void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        wm4.c("DP_SyncCloud", "handleSync start! time: " + System.currentTimeMillis());
        if (this.b == null || l80.a(this.a)) {
            wm4.d("DP_SyncCloud", "option is null or user is null");
            return;
        }
        boolean z = !Objects.equals(qm.a.b(), this.a);
        try {
            e(this.b, this.a, z);
            wm4.c("DP_SyncCloud", "sync cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e2) {
            wm4.b("DP_SyncCloud", e2.getMessage() == null ? "" : e2.getMessage());
            j(z);
        }
    }

    public final void d(String str) {
        StatFamilySummaryData statFamilySummaryData = (StatFamilySummaryData) uck.b(1020);
        statFamilySummaryData.o(str);
        statFamilySummaryData.r();
    }

    public final void e(DataSyncOption dataSyncOption, String str, boolean z) {
        wm4.c("DP_SyncCloud", "startSync() enter");
        wm4.a("DP_SyncCloud", "startSync() enter ssoid = " + str);
        int syncDataType = dataSyncOption.getSyncDataType();
        this.c = syncDataType;
        if (syncDataType == 9) {
            D();
            C();
            return;
        }
        if (syncDataType == 1000) {
            if (z) {
                c(str);
                i();
                new r4m().d(dataSyncOption);
                return;
            }
            o2m.A(true);
            e = MergeVersionType.values().length;
            d.put(str, new AtomicInteger(0));
            wm4.c("DP_SyncCloud", "syncMergeSize:" + e);
            c(str);
            MenstrualCycleDeleteHelper.m(str);
            F();
            G(false);
            i();
            E();
            y();
            new n8m().j(dataSyncOption);
            t();
            d(str);
            SyncThirdSportImportOperationRecord.b(str);
            return;
        }
        switch (syncDataType) {
            case 1:
                z();
                x();
                break;
            case 2:
                A();
                B();
                l();
                k();
                break;
            case 3:
                F();
                break;
            case 4:
                y();
                break;
            case 5:
                wm4.c("DP_SyncCloud", "ECG data should not sync to cloud, skip ECG sync");
                break;
            case 6:
                w();
                v();
                break;
            default:
                switch (syncDataType) {
                    case 11:
                        G(true);
                        break;
                    case 12:
                        g();
                        f();
                        break;
                    case 13:
                        u();
                        break;
                    case 14:
                        s();
                        r();
                        break;
                    default:
                        switch (syncDataType) {
                            case 16:
                                i();
                                break;
                            case 17:
                                n();
                                break;
                            case 18:
                                new gam(dataSyncOption).b();
                                break;
                        }
                }
        }
    }

    public final void f() {
        new l1m().b();
    }

    public final void g() {
        new v1m().b();
    }

    public void h() {
        q42.common.d("DP_SyncCloud").execute(new Runnable() { // from class: com.oplus.aiunit.vision.o25
            @Override // java.lang.Runnable
            public final void run() {
                this.i.b();
            }
        });
    }

    public final void i() {
        new g3m(this.b).x();
    }

    public final void j(boolean z) {
        int i2;
        if (!z && ((i2 = this.c) == 1000 || i2 == 2)) {
            o2m.A(false);
            if (this.c == 1000 && o2m.i().q(this.a)) {
                o2m.i().H(this.a, false);
            }
        }
        wm4.c("DP_SyncCloud", "syncEnd() fri sync:" + z);
    }

    public final void k() {
        new f4m().b();
        new ygm().b();
    }

    public final void l() {
        new o4m().b();
    }

    public final void m() {
        new SyncHealthArchiveRecord(this.b).b();
    }

    public final void n() {
        m();
        o();
        p();
        q();
    }

    public final void o() {
        new SyncHealthIndicatorDetail(this.b).b();
    }

    public final void p() {
        new SyncHealthIndicatorStat(this.b).b();
    }

    public final void q() {
        new SyncHealthReviewPlan(this.b).b();
    }

    public final void r() {
        new g8m().b();
    }

    public final void s() {
        new drd(this.b).b();
    }

    public final void t() {
        new w9m().c();
    }

    public final void u() {
        new wam().b();
    }

    public final void v() {
        new ccm(this.b).b();
    }

    public final void w() {
        new hcm(this.b).b();
    }

    public final void x() {
        new jfm(this.b).b();
    }

    public final void y() {
        new kfm().i();
    }

    public final void z() {
        new efm(this.b).b();
    }
}
