package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.heytap.device.data.sporthealth.ActionPrSender;
import com.heytap.device.data.sporthealth.ExerciseLoadRatioSender;
import com.heytap.device.data.sporthealth.FatMaxRecordRequester;
import com.heytap.device.service.DeviceDataSyncAlarmService;
import com.oplus.aiunit.vision.ay4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class z25 {
    public final String a;
    public final Handler b;
    public final ay4 c;
    public final AtomicBoolean d;

    public static class a {
        public static final z25 a = new z25();
    }

    public static z25 g() {
        return a.a;
    }

    public final List<nk7> d(int i, int i2) {
        return e(i, i2, g25.d(i, gz0.s().v(), true), (int) (System.currentTimeMillis() / 1000));
    }

    public final List<nk7> e(int i, int i2, int i3, int i4) {
        if (i == 7) {
            nk7 nk7VarA = nk7.a(i);
            nk7VarA.f(i3);
            nk7VarA.e(i4);
            return Collections.singletonList(nk7VarA);
        }
        int i5 = i2 * 86400;
        if (i4 - i3 > i5) {
            i3 = i4 - i5;
        }
        ArrayList arrayList = new ArrayList();
        while (i3 < i4) {
            int i6 = i3 + 86400;
            arrayList.add(nk7.b(i, i3, Math.min(i6, i4)));
            f2b.o("Data-Sync", "In power save mode, split request as=" + arrayList.get(arrayList.size() - 1));
            i3 = i6;
        }
        return arrayList;
    }

    public final List<nk7> f(List<nk7> list) {
        List<Integer> listA = q25.a();
        ArrayList arrayList = new ArrayList();
        if (df3.a(list)) {
            f2b.g("Data-Sync", "filterSupportDataType requests is null or empty");
            return arrayList;
        }
        for (nk7 nk7Var : list) {
            if (listA.contains(Integer.valueOf(nk7Var.a))) {
                arrayList.add(nk7Var);
            } else {
                f2b.g("Data-Sync", "Device not support this dataType=" + rck.a(nk7Var.a));
            }
        }
        return arrayList;
    }

    public boolean h(int i) {
        return this.c.d().contains(Integer.valueOf(i));
    }

    public final /* synthetic */ void i(long j, boolean z, yam yamVar) {
        f2b.c("Data-Sync", "DataSyncManager Data sync request complete, isSuccess=" + yamVar.b() + ", cost=" + (System.currentTimeMillis() - j));
        if (z) {
            this.d.set(false);
            m(yamVar.c() ? "WS_SYNC_SUCCEED" : "WS_SYNC_SUCCEED_NO_UPDATE");
            t(yamVar);
            y();
            if (((Boolean) ur5.d(lo4.managerApi.getCurrentConnectId()).a(new x25())).booleanValue()) {
                k21.f().d();
            }
        }
    }

    public final /* synthetic */ void j(List list) {
        p(list, false);
    }

    public void k(String str) {
        f2b.c("Data-Sync", "DataSyncManager onConnected, mac=" + d7b.a(str));
        this.d.set(false);
        this.c.b();
        o(3);
        if (((Boolean) ur5.d(str).a(new u25())).booleanValue()) {
            return;
        }
        j35 j35Var = j35.a;
        j35Var.u();
        j35Var.t();
        j35Var.v();
        ExerciseLoadRatioSender.a.j(str);
        ActionPrSender.a.h(str);
        FatMaxRecordRequester.c(str);
    }

    public void l(String str) {
        f2b.c("Data-Sync", "DataSyncManager onDisconnect, mac=" + d7b.a(str));
        this.c.b();
        this.d.set(false);
    }

    public final void m(String str) {
        f2b.c("Data-Sync", "Post all data sync state=" + str);
        Context contextA = jf8.a();
        Intent intent = new Intent("com.heytap.device.ACTION_DATA_SYNC_STATE");
        intent.putExtra("data_sync_state", str);
        intent.setPackage(contextA.getPackageName());
        contextA.sendBroadcast(intent);
    }

    public final void n(List<nk7> list, final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        f2b.c("Data-Sync", "DataSyncManager Data sync request start...");
        if (z) {
            if (this.d.get()) {
                f2b.o("Data-Sync", "Sync all data is running, return");
                return;
            } else {
                this.d.set(true);
                m("WS_SYNC_START");
            }
        }
        this.c.e(list, new ay4.b() { // from class: com.oplus.aiunit.vision.w25
            @Override // com.oplus.aiunit.vision.ay4.b
            public final void a(yam yamVar) {
                this.a.i(jCurrentTimeMillis, z, yamVar);
            }
        });
    }

    public synchronized void o(int i) {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        v(currentConnectId);
        u(currentConnectId);
        List<Integer> listA = q25.a();
        f2b.o("Data-Sync", "Sync all request, dataTypes=" + w(listA));
        p(x(listA), true);
    }

    public final void p(List<nk7> list, boolean z) {
        q(list, z);
    }

    public final void q(List<nk7> list, boolean z) {
        if (!lo4.managerApi.isCurrentConnected()) {
            if (z) {
                m("WS_SYNC_ERROR_DISCONNECT");
            }
            f2b.c("Data-Sync", "DataSyncManager device not collect");
            return;
        }
        List<nk7> listF = f(list);
        if (!listF.isEmpty()) {
            n(listF, z);
            return;
        }
        if (z) {
            m("WS_SYNC_SUCCEED_NO_UPDATE");
        }
        f2b.c("Data-Sync", "DataSyncManager sync finish, but all data type not support, dataTypes=" + list);
    }

    public synchronized void r(int i, int i2, int i3, int i4) {
        try {
            ArrayList arrayList = new ArrayList();
            ip4 ip4Var = lo4.managerApi;
            if (((Boolean) ur5.d(ip4Var.getCurrentConnectId()).a(new Function1() { // from class: com.oplus.aiunit.vision.v25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((uv5) obj).P7());
                }
            })).booleanValue() && ip4Var.isStubModule()) {
                e(i, 3, i2, i3);
            } else {
                arrayList.add(nk7.b(i, i2, i3));
            }
            p(arrayList, false);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(int i, List<Integer> list) {
        p(x(list), false);
    }

    public final void t(yam yamVar) {
        List<ok7> listA = yamVar.a();
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ok7 ok7Var : listA) {
            if (!ok7Var.c()) {
                arrayList.add(nk7.a(ok7Var.a.a));
                arrayList2.add(Integer.valueOf(ok7Var.a.a));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f2b.o("Data-Sync", "Sync data again when fail, dataTypes=" + arrayList2);
        this.b.removeCallbacksAndMessages(null);
        this.b.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.y25
            @Override // java.lang.Runnable
            public final void run() {
                this.i.j(arrayList);
            }
        }, 5000L);
    }

    public final void u(String str) {
        if (t25.a(str).F1() && t25.a(str).r3(24)) {
            bxb.c();
        }
    }

    public final void v(String str) {
        if (t25.a(str).y2()) {
            jxp.c();
        }
    }

    public final String w(List<Integer> list) {
        if (list == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("\n");
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            sb.append(rck.a(it.next().intValue()));
            sb.append("\n");
        }
        return sb.toString();
    }

    public final List<nk7> x(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        w9k w9kVarA = y9k.a(lo4.managerApi.getCurrentConnectId());
        for (Integer num : list) {
            if (!w9kVarA.J1() || w9kVarA.f5()) {
                arrayList.add(nk7.a(num.intValue()));
            } else {
                arrayList.addAll(d(num.intValue(), 3));
            }
        }
        return arrayList;
    }

    public final void y() {
        DeviceDataSyncAlarmService.b(jf8.a());
    }

    public z25() {
        this.a = "Data-Sync";
        this.b = new Handler(Looper.getMainLooper());
        this.c = ay4.c();
        this.d = new AtomicBoolean(false);
        y();
    }
}
