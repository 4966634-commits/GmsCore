package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.heytap.health.device_app_store.impl.connect.core.download.AppInfo;
import com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager;
import com.heytap.health.device_app_store.impl.connect.core.download.b;
import com.heytap.health.device_app_store.install.AppStatusInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ActiveAppStatusInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppChangeEvent;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppChangeType;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class aj0 {
    public final Map<String, AppStatusInfo> a;
    public final Map<Activity, wt9> b;
    public final Map<Activity, vt9> c;
    public final Map<Integer, vt9> d;

    public static class a {
        public static final aj0 a = new aj0();
    }

    public static aj0 n() {
        return a.a;
    }

    public final void A() {
        AppStoreDownloadInstallManager.a.z(new AppStoreDownloadInstallManager.c() { // from class: com.oplus.aiunit.vision.zi0
            @Override // com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager.c
            public final void a(AppInfo appInfo, com.heytap.health.device_app_store.impl.connect.core.download.b bVar) {
                this.a.w(appInfo, bVar);
            }
        });
    }

    public final void B() {
        tk0.d().f(new ci0(new dt9() { // from class: com.oplus.aiunit.vision.xi0
            @Override // com.oplus.aiunit.vision.dt9
            public final void a(Object obj) {
                AppStoreDownloadInstallManager.a.r((WatchAppProto$ActiveAppStatusInfo) obj);
            }
        }));
    }

    public void C(WatchAppProto$AppInfo watchAppProto$AppInfo) {
        cro.a("AppStatusManager", "[removeApp] " + watchAppProto$AppInfo);
        this.a.remove(r(watchAppProto$AppInfo.getPkgName()));
    }

    public void D(@NonNull Activity activity) {
        this.c.remove(activity);
    }

    public void E(@NonNull Activity activity) {
        this.b.remove(activity);
    }

    public void F(@NonNull Activity activity) {
        E(activity);
        D(activity);
    }

    public void d(WatchAppProto$AppInfo watchAppProto$AppInfo) {
        cro.a("AppStatusManager", "[addApp] " + watchAppProto$AppInfo);
        e(watchAppProto$AppInfo, new AppStatusInfo(watchAppProto$AppInfo.getPkgName(), watchAppProto$AppInfo.getVersion()));
    }

    public void e(WatchAppProto$AppInfo watchAppProto$AppInfo, AppStatusInfo appStatusInfo) {
        AppStatusInfo appStatusInfoPutIfAbsent;
        cro.a("AppStatusManager", "addApp appInfo:" + o1e.c(watchAppProto$AppInfo) + " appStatusInfo:" + o1e.c(appStatusInfo));
        String strR = r(watchAppProto$AppInfo.getPkgName());
        AppStatusInfo appStatusInfoM = m(appStatusInfo);
        if (appStatusInfoM == null || (appStatusInfoPutIfAbsent = this.a.putIfAbsent(strR, appStatusInfoM)) == null) {
            return;
        }
        appStatusInfoPutIfAbsent.setStatus(appStatusInfoM.getStatus());
        if (appStatusInfoM.getCurrStatus() != -1) {
            appStatusInfoPutIfAbsent.setCurrStatus(appStatusInfoM.getCurrStatus());
        }
    }

    public void f(@NonNull Activity activity, @NonNull vt9 vt9Var) {
        if (!t(activity)) {
            this.c.put(activity, vt9Var);
            return;
        }
        cro.d("AppStatusManager", "addAppPkgChangedListener: " + activity);
    }

    public void g(@NonNull Integer num, @NonNull vt9 vt9Var) {
        if (u(num)) {
            this.d.put(num, vt9Var);
            return;
        }
        cro.d("AppStatusManager", "addAppPkgChangedListener: " + num);
    }

    public void h(@NonNull Activity activity, @NonNull wt9 wt9Var) {
        if (!t(activity)) {
            this.b.put(activity, wt9Var);
            return;
        }
        cro.d("AppStatusManager", "addAppStatusChangedListener: " + activity);
    }

    public void i(List<WatchAppProto$AppInfo> list) {
        Iterator<WatchAppProto$AppInfo> it = list.iterator();
        while (it.hasNext()) {
            d(it.next());
        }
    }

    public void j(List<WatchAppProto$ActiveAppStatusInfo> list) {
        cro.a("AppStatusManager", "[addAppsWithStatusInfo] " + list);
        for (WatchAppProto$ActiveAppStatusInfo watchAppProto$ActiveAppStatusInfo : list) {
            WatchAppProto$AppInfo appInfo = watchAppProto$ActiveAppStatusInfo.getAppInfo();
            AppStatusInfo appStatusInfo = new AppStatusInfo(appInfo.getPkgName(), appInfo.getVersion(), q(watchAppProto$ActiveAppStatusInfo));
            appStatusInfo.setCurrStatus(watchAppProto$ActiveAppStatusInfo.getModel());
            e(watchAppProto$ActiveAppStatusInfo.getAppInfo(), appStatusInfo);
        }
    }

    public void k(List<WatchAppProto$AppInfo> list, List<WatchAppProto$ActiveAppStatusInfo> list2) {
        cro.a("AppStatusManager", "[addAppsWithStatusInfo] " + list + " --> " + list2);
        i(list);
        j(list2);
    }

    public void l() {
        this.a.clear();
    }

    public final AppStatusInfo m(AppStatusInfo appStatusInfo) {
        AppStatusInfo appStatusInfoM4839clone;
        try {
            appStatusInfoM4839clone = appStatusInfo.m4839clone();
            try {
                if (appStatusInfoM4839clone.getStatus() != -1) {
                    return appStatusInfoM4839clone;
                }
                appStatusInfoM4839clone.setStatus(0);
                return appStatusInfoM4839clone;
            } catch (CloneNotSupportedException e) {
                e = e;
                cro.g("AppStatusManager", "[registerAppStatusChangedListener] CloneNotSupportedException " + e.getMessage());
                return appStatusInfoM4839clone;
            }
        } catch (CloneNotSupportedException e2) {
            e = e2;
            appStatusInfoM4839clone = null;
        }
    }

    public AppStatusInfo o(String str) {
        return this.a.get(r(str));
    }

    public Map<String, AppStatusInfo> p() {
        return this.a;
    }

    public final int q(WatchAppProto$ActiveAppStatusInfo watchAppProto$ActiveAppStatusInfo) {
        return com.heytap.health.device_app_store.impl.connect.core.download.c.a(watchAppProto$ActiveAppStatusInfo).b();
    }

    public final String r(String str) {
        return str;
    }

    public void s() {
        B();
        z();
        A();
    }

    public boolean t(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }

    public boolean u(Integer num) {
        return !this.d.containsKey(num);
    }

    public final /* synthetic */ void v(WatchAppProto$AppChangeEvent watchAppProto$AppChangeEvent) {
        int i;
        WatchAppProto$AppChangeType appChangeType = watchAppProto$AppChangeEvent.getAppChangeType();
        WatchAppProto$AppInfo appInfo = watchAppProto$AppChangeEvent.getAppInfo();
        if (appChangeType == WatchAppProto$AppChangeType.APP_UNINSTALLED) {
            C(appInfo);
            i = 0;
        } else {
            d(appInfo);
            i = 5;
        }
        AppStoreDownloadInstallManager.a.o(appInfo, i);
        x(appChangeType, appInfo);
    }

    public final /* synthetic */ void w(AppInfo appInfo, com.heytap.health.device_app_store.impl.connect.core.download.b bVar) {
        AppStatusInfo appStatusInfo = new AppStatusInfo(appInfo.getPackageName(), appInfo.getVersion(), bVar.b());
        if (bVar instanceof b.Downloading) {
            appStatusInfo.setProgress(((b.Downloading) bVar).getProgress());
        }
        if (appInfo.getDeviceReason() != 0) {
            appStatusInfo.setReason(appInfo.getDeviceReason());
        }
        if (appInfo.getDeviceFrom() != -1) {
            appStatusInfo.setFrom(appInfo.getDeviceFrom());
        }
        y(appStatusInfo);
        e(WatchAppProto$AppInfo.newBuilder().setPkgName(appInfo.getPackageName()).setVersion(appInfo.getVersion()).build(), appStatusInfo);
    }

    public void x(WatchAppProto$AppChangeType watchAppProto$AppChangeType, WatchAppProto$AppInfo watchAppProto$AppInfo) {
        AppStatusInfo appStatusInfo = new AppStatusInfo(watchAppProto$AppInfo.getPkgName(), watchAppProto$AppInfo.getVersion(), watchAppProto$AppChangeType.getNumber());
        Iterator<Map.Entry<Activity, vt9>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().a(appStatusInfo);
            } catch (Exception e) {
                cro.b("AppStatusManager", "notifyPkgChanged listener error: " + e.getMessage());
            }
        }
        Iterator<Map.Entry<Integer, vt9>> it2 = this.d.entrySet().iterator();
        while (it2.hasNext()) {
            try {
                it2.next().getValue().a(appStatusInfo);
            } catch (Exception e2) {
                cro.b("AppStatusManager", "notifyPkgChanged listener2 error: " + e2.getMessage());
            }
        }
    }

    public void y(AppStatusInfo appStatusInfo) {
        Iterator<Map.Entry<Activity, wt9>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().a(appStatusInfo);
            } catch (Exception e) {
                cro.b("AppStatusManager", "notifyStatusChanged listener error: " + e.getMessage());
            }
        }
    }

    public void z() {
        tk0.d().f(new jg0(new dt9() { // from class: com.oplus.aiunit.vision.yi0
            @Override // com.oplus.aiunit.vision.dt9
            public final void a(Object obj) {
                this.a.v((WatchAppProto$AppChangeEvent) obj);
            }
        }));
    }

    public aj0() {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
    }
}
