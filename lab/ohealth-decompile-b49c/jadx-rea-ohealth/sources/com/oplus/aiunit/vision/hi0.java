package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.ArraySet;
import androidx.annotation.NonNull;
import com.heytap.health.device_app_store.impl.connect.msgs.request.AppListInfoMsg;
import com.heytap.health.device_app_store.install.AppStatusInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppListInfo;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class hi0 {
    public boolean a = false;

    public class a implements up4.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(@NonNull final Node node, @NonNull mvc mvcVar) {
            if (mvcVar == mvc.a.e) {
                lki.f(new gli() { // from class: com.oplus.aiunit.vision.fi0
                    @Override // com.oplus.aiunit.vision.gli
                    public final void a(vki vkiVar) throws Throwable {
                        this.a.d(node, vkiVar);
                    }
                }).y(pz8.a()).v();
            } else if (mvcVar == mvc.f.e) {
                f2b.o("AppInstallStatusManager", "[onPeerDisconnected] --> force save watch3 weather installed");
                hi0.this.l("com.heytap.wearable.weather", true);
            }
        }

        public final /* synthetic */ void c(boolean z, boolean z2) {
            hi0.this.l("com.heytap.wearable.weather", z);
            hi0.this.l("com.heytap.wearable.musiccontroller", z2);
        }

        public final /* synthetic */ void d(Node node, vki vkiVar) throws Throwable {
            hi0.this.e(node.getNodeId(), new ifd() { // from class: com.oplus.aiunit.vision.gi0
                @Override // com.oplus.aiunit.vision.ifd
                public final void a(boolean z, boolean z2) {
                    this.a.c(z, z2);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
            arraySet.add(mvc.a.e);
            arraySet.add(mvc.f.e);
        }
    }

    public class b implements ft9<WatchAppProto$AppListInfo> {
        public final /* synthetic */ ifd a;

        public b(ifd ifdVar) {
            this.a = ifdVar;
        }

        @Override // com.oplus.aiunit.vision.ft9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WatchAppProto$AppListInfo watchAppProto$AppListInfo) {
            cro.a("AppInstallStatusManager", "checkWatchAppList() list count: " + watchAppProto$AppListInfo.getTotalCount());
            Iterator<WatchAppProto$AppInfo> it = watchAppProto$AppListInfo.getAppInfoList().iterator();
            boolean z = false;
            boolean z2 = false;
            while (it.hasNext()) {
                String pkgName = it.next().getPkgName();
                if (hi0.this.j(pkgName)) {
                    z = true;
                } else if (hi0.this.i(pkgName)) {
                    z2 = true;
                }
            }
            this.a.a(z, z2);
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onFail(int i) {
            cro.a("AppInstallStatusManager", "checkWatchAppList() errorCode: " + i);
        }
    }

    public static class c {
        public static final hi0 a = new hi0();
    }

    public static hi0 f() {
        return c.a;
    }

    public void e(String str, ifd ifdVar) {
        cro.d("AppInstallStatusManager", "checkWatchAppList()");
        if (ej0.a(str).Q1()) {
            tk0.d().h(new AppListInfoMsg(new b(ifdVar)));
        } else {
            cro.a("AppInstallStatusManager", "checkWatchAppList() watch does not support uninstall app");
        }
    }

    public void g() {
        aj0.n().g(1, new vt9() { // from class: com.oplus.aiunit.vision.ei0
            @Override // com.oplus.aiunit.vision.vt9
            public final void a(AppStatusInfo appStatusInfo) {
                this.a.k(appStatusInfo);
            }
        });
        aj0.n().z();
        lo4.devicePrimary.nodeApi.b(new a());
    }

    public boolean h(int i) {
        return i == 1 || i == 2;
    }

    public final boolean i(String str) {
        return "com.heytap.wearable.musiccontroller".equals(str);
    }

    public final boolean j(String str) {
        return "com.heytap.wearable.weather".equals(str);
    }

    public final /* synthetic */ void k(AppStatusInfo appStatusInfo) {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            cro.a("AppInstallStatusManager", "saveAppInstallStatus() is disable because mac is empty");
            return;
        }
        if (ej0.a(currentConnectId).Q1()) {
            cro.d("AppInstallStatusManager", "pkgChange info: " + appStatusInfo.toString());
            int status = appStatusInfo.getStatus();
            if (h(status)) {
                l(appStatusInfo.getPkgName(), status == 1);
            } else {
                cro.a("AppInstallStatusManager", "install status is not changed");
            }
        }
    }

    public final void l(String str, boolean z) {
        cro.d("AppInstallStatusManager", "saveAppInstallStatus() pkgName: " + str + "; installed: " + z);
        if (!j(str) && !i(str)) {
            cro.a("AppInstallStatusManager", "saveAppInstallStatus() do nothing because app pkg is not legal");
            return;
        }
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            cro.a("AppInstallStatusManager", "saveAppInstallStatus() is disable because mac is empty");
            return;
        }
        if (!j(str)) {
            if (i(str)) {
                xso.a(currentConnectId, z);
            }
        } else {
            f2b.o("AppInstallStatusManager", "[saveAppInstallStatus] --> " + z);
            xso.c(currentConnectId, z);
        }
    }
}
