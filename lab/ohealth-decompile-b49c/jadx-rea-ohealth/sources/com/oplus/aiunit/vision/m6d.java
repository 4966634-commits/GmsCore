package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.device.ota.check.OTACheckHelper;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;

/* loaded from: classes10.dex */
public class m6d {
    public final e00 a;

    public class a implements n8d {
        public final /* synthetic */ String a;
        public final /* synthetic */ DMProto$ConnectDeviceInfo b;

        public a(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            this.a = str;
            this.b = dMProto$ConnectDeviceInfo;
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void a(Throwable th) {
            f2b.g("OTACheckScheduler", th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void b(@Nullable OTAVersion oTAVersion) {
            if (oTAVersion == null) {
                f2b.o("OTACheckScheduler", "otaVersion is null, return");
                return;
            }
            f2b.c("OTACheckScheduler", oTAVersion.toString());
            if (!xim.b()) {
                f2b.g("OTACheckScheduler", "have no post notification permission!");
            } else if (!OTACheckHelper.e(this.a, oTAVersion)) {
                f2b.o("OTACheckScheduler", "show only once in one day");
            } else {
                e7d.e(this.b, oTAVersion);
                OTACheckHelper.h(this.a, oTAVersion);
            }
        }
    }

    public static final class b {
        public static final m6d a = new m6d();
    }

    public static m6d c() {
        return b.a;
    }

    public final long d() throws NumberFormatException {
        try {
            String strB = mim.b("log.tag.Ota_scheduler_time_interval", "");
            if (TextUtils.isEmpty(strB)) {
                return 28800000L;
            }
            if (Integer.parseInt(strB) != 0) {
                return r2 * 1000;
            }
            return 28800000L;
        } catch (Exception e) {
            f2b.c("OTACheckScheduler", e.getMessage());
            return 28800000L;
        }
    }

    public final /* synthetic */ void e(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (dMProto$ConnectDeviceInfo == null) {
            f2b.o("OTACheckScheduler", "deviceInfo is empty, return");
            return;
        }
        f2b.c("OTACheckScheduler", "deviceInfo: " + dMProto$ConnectDeviceInfo);
        if (TextUtils.isEmpty(dMProto$ConnectDeviceInfo.getDeviceOtaVersion())) {
            f2b.o("OTACheckScheduler", "device ota version is empty, return");
            return;
        }
        if (mrd.a(str).K1()) {
            q8d.p(dMProto$ConnectDeviceInfo, new OTAVersionParam(), new a(str, dMProto$ConnectDeviceInfo));
            return;
        }
        f2b.o("OTACheckScheduler", "device cannot push notification: " + dMProto$ConnectDeviceInfo.getDeviceModel());
    }

    public final /* synthetic */ void f() {
        f2b.o("OTACheckScheduler", "start to check ota version");
        final String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            f2b.o("OTACheckScheduler", "current device mac is empty, return");
        } else {
            r6d.c().d(currentConnectId, new yv5() { // from class: com.oplus.aiunit.vision.l6d
                @Override // com.oplus.aiunit.vision.yv5
                public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                    this.a.e(currentConnectId, dMProto$ConnectDeviceInfo);
                }
            });
        }
    }

    public void g() {
        f2b.c("OTACheckScheduler", "register ota check scheduler");
        if (this.a.h()) {
            return;
        }
        this.a.l();
    }

    public void h() {
        f2b.c("OTACheckScheduler", "unregister ota check scheduler");
        if (this.a.h()) {
            this.a.m();
        }
    }

    public m6d() {
        e00 e00Var = new e00(jf8.a(), "OTACheckScheduler", d());
        this.a = e00Var;
        e00Var.j(new Runnable() { // from class: com.oplus.aiunit.vision.k6d
            @Override // java.lang.Runnable
            public final void run() {
                this.i.f();
            }
        });
    }
}
