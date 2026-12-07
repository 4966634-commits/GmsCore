package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager;
import com.heytap.health.device_app_store.impl.connect.msgs.request.ActiveAppListInfoMsg;
import com.heytap.health.device_app_store.impl.connect.msgs.request.AppListInfoMsg;
import com.heytap.health.device_app_store.impl.connect.msgs.request.WatchDeviceInfoMsg;
import com.heytap.health.device_app_store.install.AppStatusInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ActiveAppStatusListInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppListInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$WatchDeviceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class gk0 {
    public WatchAppProto$WatchDeviceInfo a;
    public final aj0 b;
    public io.reactivex.rxjava3.disposables.a c;
    public CountDownLatch d;

    public static class a {
        public static final gk0 a = new gk0();
    }

    public static gk0 d() {
        return a.a;
    }

    @NotNull
    public List<AppStatusInfo> e(JsonArray jsonArray) throws InterruptedException {
        try {
            CountDownLatch countDownLatch = this.d;
            if (countDownLatch != null) {
                countDownLatch.await(10000L, TimeUnit.MILLISECONDS);
            }
        } catch (InterruptedException e) {
            cro.g("AppStoreJsDataManager", "getAppStatusInfos InterruptedException " + e);
            Thread.currentThread().interrupt();
        }
        ArrayList arrayList = new ArrayList();
        if (jsonArray == null || jsonArray.size() == 0) {
            Iterator<Map.Entry<String, AppStatusInfo>> it = this.b.p().entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
        } else {
            Iterator<JsonElement> it2 = jsonArray.iterator();
            while (it2.hasNext()) {
                AppStatusInfo appStatusInfoO = this.b.o(it2.next().getAsString());
                if (appStatusInfoO != null) {
                    arrayList.add(appStatusInfoO);
                }
            }
        }
        return arrayList;
    }

    public WatchAppProto$WatchDeviceInfo f() {
        return this.a;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final void i(xt9<Boolean> xt9Var, Throwable th) {
        cro.h("AppStoreJsDataManager", "[loadWatchData] throwable ", th);
        xt9Var.onError(th);
    }

    public final /* synthetic */ void j(xt9 xt9Var, WatchAppProto$WatchDeviceInfo watchAppProto$WatchDeviceInfo) throws Throwable {
        this.a = watchAppProto$WatchDeviceInfo;
        xt9Var.onSuccess(watchAppProto$WatchDeviceInfo);
    }

    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void h(xt9<Boolean> xt9Var, dro droVar) {
        this.b.l();
        this.b.k(droVar.b().getAppInfoList(), droVar.a().getActiveAppStatusInfoList());
        o();
        xt9Var.onSuccess(Boolean.TRUE);
    }

    public void l(@NonNull final xt9<Boolean> xt9Var) {
        this.d = new CountDownLatch(1);
        Boolean bool = (Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new uj0());
        if (bool.booleanValue()) {
            AppStoreDownloadInstallManager.a.B();
        }
        this.c = ocd.W0(p(AppListInfoMsg.class), bool.booleanValue() ? ocd.d0(AppStoreDownloadInstallManager.a.t()) : p(ActiveAppListInfoMsg.class), new mk1() { // from class: com.oplus.aiunit.vision.dk0
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return new dro((WatchAppProto$AppListInfo) obj, (WatchAppProto$ActiveAppStatusListInfo) obj2);
            }
        }).D0(pz8.a()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.ek0
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.h(xt9Var, (dro) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.fk0
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.i(xt9Var, (Throwable) obj);
            }
        });
    }

    public void m(@NonNull final xt9<WatchAppProto$WatchDeviceInfo> xt9Var) {
        ocd ocdVarH0 = p(WatchDeviceInfoMsg.class).D0(pz8.a()).h0(oc0.b());
        a04 a04Var = new a04() { // from class: com.oplus.aiunit.vision.bk0
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.j(xt9Var, (WatchAppProto$WatchDeviceInfo) obj);
            }
        };
        Objects.requireNonNull(xt9Var);
        ocdVarH0.b(a04Var, new a04() { // from class: com.oplus.aiunit.vision.ck0
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                xt9Var.onError((Throwable) obj);
            }
        });
    }

    public void n() {
        io.reactivex.rxjava3.disposables.a aVar = this.c;
        if (aVar != null && !aVar.isDisposed()) {
            this.c.dispose();
        }
        this.b.l();
    }

    public final void o() {
        CountDownLatch countDownLatch = this.d;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final <T> ocd<T> p(Class<? extends i7<T>> cls) {
        return tk0.d().g(cls);
    }

    public gk0() {
        aj0 aj0VarN = aj0.n();
        this.b = aj0VarN;
        aj0VarN.s();
    }
}
