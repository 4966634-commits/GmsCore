package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.band.bean.DeviceVersionBean;
import com.heytap.health.band.deviceinfo.DeviceCallbackCenter;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.protocol.dm.DMProto$BatteryInfo;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import com.oplus.aiunit.vision.jjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import heytap.health.device.protocol.ota.OTAProto$Ota;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class lx5 {
    public static final String l = "lx5";
    public static final HashMap<String, lx5> m = new HashMap<>();
    public final j11 a;
    public String b;
    public DMProto$ConnectDeviceInfo c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String h;
    public int g = -1;
    public agd i = new e();
    public j66 j = new f();
    public xv5 k = new xv5() { // from class: com.oplus.aiunit.vision.ex5
        @Override // com.oplus.aiunit.vision.xv5
        public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            this.a.F(dMProto$ConnectDeviceInfo);
        }
    };

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.g(lx5.l, "userInfo error " + th.getMessage());
            lx5.this.H(null);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean.getErrorCode() != 0) {
                lx5.this.H(null);
                return;
            }
            try {
                UserInfo userInfo = (UserInfo) ((List) commonBackBean.getObj()).get(0);
                f2b.c(lx5.l, "userInfo = " + userInfo.toString());
                lx5.this.a.h(e5c.b(userInfo.getAccountName(), lx5.this.b));
            } catch (Exception e) {
                f2b.g(lx5.l, "userInfo error " + e.getMessage());
                lx5.this.H(null);
            }
        }
    }

    public class b implements n8d {
        public final /* synthetic */ DMProto$ConnectDeviceInfo a;

        public b(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            this.a = dMProto$ConnectDeviceInfo;
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void a(Throwable th) {
            f2b.g(lx5.l, "[requestOppoOtaNet] onError " + th.getMessage());
            lx5.this.J(this.a, null);
        }

        @Override // com.oplus.aiunit.vision.n8d
        public void b(@Nullable OTAVersion oTAVersion) {
            if (oTAVersion == null) {
                lx5.this.J(this.a, null);
                return;
            }
            DeviceVersionBean deviceVersionBean = new DeviceVersionBean();
            String str = oTAVersion.versionName;
            deviceVersionBean.firmwareVersion = str;
            deviceVersionBean.firmwareUrl = oTAVersion.firmwareUrl;
            deviceVersionBean.isOppoOta = true;
            deviceVersionBean.forceUpdate = oTAVersion.forceUpdate;
            deviceVersionBean.size = oTAVersion.size;
            deviceVersionBean.summary = oTAVersion.summary;
            deviceVersionBean.shortVersion = lx5.B(str);
            lx5.this.J(this.a, deviceVersionBean);
        }
    }

    public class c implements vgd {
        public final /* synthetic */ String a;

        public class a implements Runnable {
            public final /* synthetic */ LSUpgradeState i;
            public final /* synthetic */ int j;
            public final /* synthetic */ String k;

            public a(LSUpgradeState lSUpgradeState, int i, String str) {
                this.i = lSUpgradeState;
                this.j = i;
                this.k = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str = lx5.l;
                    f2b.c(str, "ota update state = " + this.i + ";errorcode = " + this.j);
                    if (this.i == LSUpgradeState.UpgradeSuccess) {
                        c cVar = c.this;
                        lx5.this.h = cVar.a;
                        lx5.this.t(this.k, 5000);
                        yng.c().g(lx5.this.b);
                        hp7.i(new File(rx5.a));
                        f2b.o(str, "ota success delete all ota file");
                    }
                    LSUpgradeState lSUpgradeState = this.i;
                    if (lSUpgradeState != LSUpgradeState.UpgradeFailure && lSUpgradeState != LSUpgradeState.Unknown) {
                        if (lSUpgradeState == LSUpgradeState.Upgrading || lSUpgradeState == LSUpgradeState.EnterUpgradeMode) {
                            f2b.o(str, LSUpgradeState.EnterUpgradeMode == lSUpgradeState ? "enter upgrade mode..." : "upgrading.......");
                            DeviceCallbackCenter.f().k(1002);
                            return;
                        }
                        return;
                    }
                    if (this.j == LSErrorCode.LowBattery.getCode()) {
                        DeviceCallbackCenter.f().k(100111);
                    } else {
                        DeviceCallbackCenter.f().k(1001);
                    }
                    lx5.this.d = false;
                    lx5.this.O(this.k);
                    f2b.o(str, "ota fail code = " + this.j);
                } catch (Exception e) {
                    f2b.g(lx5.l, "[sendOtaFile] exception " + e.getMessage());
                    lx5.this.d = false;
                    lx5.this.O(this.k);
                    DeviceCallbackCenter.f().k(1001);
                }
            }
        }

        public c(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.vgd
        public void a(String str, LSUpgradeState lSUpgradeState, int i) {
            to8.b(new a(lSUpgradeState, i, str));
        }

        @Override // com.oplus.aiunit.vision.vgd
        public void b(String str, int i) {
            try {
                f2b.c(lx5.l, "ota progress= " + i);
                DeviceCallbackCenter.f().k(i);
            } catch (Exception e) {
                f2b.g(lx5.l, "[onProgressUpdate] exception " + e.getMessage());
                lx5.this.d = false;
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ String i;

        public d(String str) {
            this.i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceCallbackCenter.f().k(1003);
            lx5.this.d = false;
            lx5.this.N();
            lx5.this.O(this.i);
        }
    }

    public class e extends t5c {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void b(int i, int i2, byte[] bArr) {
            if (i == 27 || i == 1) {
                if (i2 == 13) {
                    if (lx5.this.g != -1) {
                        lx5.this.I(-1);
                    }
                } else if (i2 == 7) {
                    lx5.this.H(null);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.t5c
        public void g(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            if (TextUtils.equals(lx5.this.b, dMProto$ConnectDeviceInfo.getDeviceBtMac())) {
                lx5.this.c = dMProto$ConnectDeviceInfo;
                lx5.this.H(dMProto$ConnectDeviceInfo);
            }
        }

        @Override // com.oplus.aiunit.vision.t5c
        public void j(OTAProto$Ota oTAProto$Ota) {
            if (lx5.this.g != oTAProto$Ota.getDeviceStatus()) {
                lx5.this.I(oTAProto$Ota.getDeviceStatus());
            }
        }
    }

    public class f implements j66 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.j66
        public void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DeviceVersionBean deviceVersionBean) {
            if (deviceVersionBean == null) {
                f2b.b("auto download no new version");
            } else if (lx5.this.C(deviceVersionBean.firmwareUrl) == null) {
                lx5.this.y(deviceVersionBean.isOppoOta, deviceVersionBean.shortVersion, deviceVersionBean.firmwareUrl, null, false);
            }
        }
    }

    public lx5(String str) {
        this.b = str;
        j11 j11VarA = k11.a();
        this.a = j11VarA;
        j11VarA.c(1, this.i);
        j11VarA.c(27, this.i);
    }

    public static String B(String str) {
        return (str == null || !str.contains("_")) ? str : str.substring(0, str.lastIndexOf("_"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        r2.renameTo(new java.io.File(com.oplus.aiunit.vision.rx5.a, r7));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void d(boolean z, String str, String str2) {
        if (z) {
            f2b.c(l, "unzip && rename && delete");
            String str3 = rx5.a;
            File file = new File(str3, "unzip");
            File file2 = new File(str3, str);
            if (file.exists()) {
                file.delete();
            }
            if (!file.exists()) {
                file.mkdir();
            }
            if (file2.exists()) {
                try {
                    u1q.h(file2, file);
                    hp7.i(file2);
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        int length = fileArrListFiles.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            File file3 = fileArrListFiles[i];
                            if (file3 != null && !file3.isDirectory() && file3.getName().endsWith(rx5.b)) {
                                break;
                            }
                            i++;
                        }
                    }
                } catch (IOException e2) {
                    f2b.v(l, "downloadFile IOException：" + e2);
                }
            }
            if (file.exists()) {
                hp7.i(file);
            }
        }
    }

    public static /* synthetic */ void e(Float f2) {
        f2b.c(l, "download pross：" + f2);
        DeviceCallbackCenter.f().j(f2);
    }

    public static lx5 z(String str) {
        HashMap<String, lx5> map = m;
        if (map.get(str) != null) {
            return map.get(str);
        }
        lx5 lx5Var = new lx5(str);
        map.put(str, lx5Var);
        return lx5Var;
    }

    public void A(xv5 xv5Var) {
        DeviceCallbackCenter.f().b(xv5Var);
        if (this.e) {
            return;
        }
        if (TextUtils.isEmpty(this.b)) {
            H(null);
            return;
        }
        if (this.c != null) {
            f2b.v(l, "[getDeviceVersion] mDeviceInfo != null.");
            H(this.c);
            return;
        }
        j11 j11Var = this.a;
        if (j11Var == null || TextUtils.isEmpty(j11Var.j())) {
            f2b.v(l, "[getDeviceVersion] mMac = null or mBtsdkInitializer = null.");
            H(null);
            return;
        }
        if (!TextUtils.equals(this.a.j(), this.b)) {
            f2b.v(l, "[getDeviceVersion] mac is not current device.");
            H(null);
            return;
        }
        this.e = true;
        String ssoid = bm.a().getSsoid();
        f2b.c(l, "queryAccountInfo : ssoid = " + ssoid);
        SportHealthDataAPI.getInstance().getUserInfo(ssoid).h0(oc0.b()).subscribe(new a());
    }

    public File C(String str) {
        File fileA = rx5.a(str);
        if (fileA == null || !fileA.exists()) {
            return null;
        }
        f2b.c(l, "otaUpdate locafile = " + fileA.getAbsolutePath());
        return fileA;
    }

    public final /* synthetic */ void D(Throwable th) throws Throwable {
        this.f = false;
        DeviceCallbackCenter.f().j(Float.valueOf(1001.0f));
        f2b.g(l, "download error：" + th.toString());
    }

    public final /* synthetic */ void E(String str, boolean z, String str2, String str3, m2o m2oVar) throws Throwable {
        this.f = false;
        rx5.c(str, Float.valueOf(1.0f));
        if (z) {
            P(str2, rx5.a(str3), m2oVar);
        }
        f2b.o(l, "download onComplete：");
    }

    public final /* synthetic */ void F(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (dMProto$ConnectDeviceInfo == null) {
            J(null, null);
            f2b.c(l, "[onDeviceResult] device info is null");
            return;
        }
        f2b.o(l, "[onDeviceResult]  ota deviceInfo = " + dMProto$ConnectDeviceInfo);
        q8d.p(dMProto$ConnectDeviceInfo, new OTAVersionParam(false, false, false, bra.b()), new b(dMProto$ConnectDeviceInfo));
    }

    public final /* synthetic */ void G(m2o m2oVar, DeviceVersionBean deviceVersionBean, jjc.a aVar) throws Throwable {
        try {
            if (!aVar.e()) {
                m2oVar.b(1001.0f);
                f2b.o(l, "ota read batteryInfo fail");
                return;
            }
            DMProto$BatteryInfo from = DMProto$BatteryInfo.parseFrom(aVar.d().getData());
            f2b.o(l, "ota read batteryInfo = " + from.toString());
            if (from.getBatteryPercent() < 30) {
                m2oVar.b(100111.0f);
            } else {
                L(deviceVersionBean, m2oVar);
            }
        } catch (Exception unused) {
            f2b.g(l, "[otaUpdate] ota read batteryInfo crash");
            m2oVar.b(1001.0f);
        }
    }

    public void H(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        this.e = false;
        DeviceCallbackCenter.f().g(dMProto$ConnectDeviceInfo);
    }

    public final void I(int i) {
        this.g = i;
        OTAProto$Ota oTAProto$OtaBuild = OTAProto$Ota.newBuilder().setDeviceStatus(i).build();
        f2b.c(l, "ota status is = " + oTAProto$OtaBuild.getDeviceStatus());
        DeviceCallbackCenter.f().h(this.a.j(), oTAProto$OtaBuild);
    }

    public void J(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DeviceVersionBean deviceVersionBean) {
        DeviceCallbackCenter.f().i(dMProto$ConnectDeviceInfo, deviceVersionBean);
    }

    public void K(final DeviceVersionBean deviceVersionBean, final m2o m2oVar) {
        if (m2oVar == null) {
            f2b.g(l, "otaupdate callback is null");
            return;
        }
        if (deviceVersionBean == null) {
            m2oVar.a(1001.0f);
        } else if (TextUtils.isEmpty(this.b) || !TextUtils.equals(this.a.j(), this.b)) {
            m2oVar.b(10012.0f);
        } else {
            this.a.d(e5c.a(this.b), new jjc() { // from class: com.oplus.aiunit.vision.fx5
                @Override // com.oplus.aiunit.vision.jjc
                public final void e(jjc.a aVar) throws Throwable {
                    this.i.G(m2oVar, deviceVersionBean, aVar);
                }
            });
        }
    }

    public void L(DeviceVersionBean deviceVersionBean, m2o m2oVar) throws Throwable {
        File fileC = C(deviceVersionBean.firmwareUrl);
        if (fileC != null) {
            P(deviceVersionBean.shortVersion, fileC, m2oVar);
            return;
        }
        f2b.c(l, "otaUpdate downloadFile = " + deviceVersionBean.firmwareUrl);
        y(deviceVersionBean.isOppoOta, deviceVersionBean.shortVersion, deviceVersionBean.firmwareUrl, m2oVar, true);
    }

    public void M(w06 w06Var) {
        DeviceCallbackCenter.f().l(w06Var);
    }

    public final void N() {
        this.c = null;
    }

    public final void O(String str) {
        ip4 ip4Var = lo4.managerApi;
        ip4Var.connectDeviceByMac(new ConnectParams(this.b, "DeviceInfoManager connect"));
        ip4Var.disableTryConnect(false, "DeviceInfoManager connect");
    }

    public void P(String str, File file, m2o m2oVar) throws Throwable {
        if (TextUtils.isEmpty(this.b) || !TextUtils.equals(this.a.j(), this.b)) {
            f2b.v(l, "[sendOtaFile] sendOtaFile mMac is null or is not current.");
            m2oVar.b(10012.0f);
            return;
        }
        if (file == null) {
            f2b.c(l, "sendOtaFile ota file is null");
            return;
        }
        String str2 = l;
        f2b.c(str2, "sendOtaFile ota file path=" + file.getAbsolutePath());
        if (m2oVar != null) {
            DeviceCallbackCenter.f().d(m2oVar);
            m2oVar.b(1002.0f);
        }
        if (this.d) {
            f2b.c(str2, "sendOtaFile last time hasn't finish");
            return;
        }
        f2b.c(str2, "sendOtaFile starting ");
        this.d = true;
        x(this.b);
        bqa bqaVar = new bqa();
        bqaVar.e(ml0.n());
        bqaVar.d(true);
        bqaVar.f(3);
        vpa.u().y(jf8.a());
        vpa.u().D(bqaVar);
        vpa.u().C(v9k.a());
        vpa.u().F(this.b, file, new c(str));
    }

    public void Q() {
        I(this.g);
        this.a.b(new MessageEvent(27, 13, new byte[0]));
    }

    public void q(w06 w06Var) {
        DeviceCallbackCenter.f().c(w06Var);
    }

    public final void r() {
        boolean zB = g3o.c(this.b).b();
        Context contextA = jf8.a();
        f2b.c(l, "auto download iswifi = " + wrc.g(contextA) + "is AutoDownload=" + zB);
        if (wrc.g(contextA) && zB) {
            w(null, this.j);
            dxg.f("1001002");
        }
    }

    public final j11 s() {
        return k11.a();
    }

    public final void t(String str, int i) {
        to8.c(new d(str), i);
    }

    public void u(m2o m2oVar) {
        vpa.u().q(this.b);
        DeviceCallbackCenter.f().m(m2oVar);
    }

    public void v() {
        f2b.c(l, "ota connect again===");
        if (this.d) {
            s().k(this.b);
            return;
        }
        this.g = -1;
        N();
        r();
        Q();
    }

    public void w(LifecycleOwner lifecycleOwner, j66 j66Var) {
        DeviceCallbackCenter.f().e(j66Var);
        A(this.k);
    }

    public final void x(String str) {
        lo4.managerApi.disableTryConnect(true, "deviceinfomanager disconnect");
        s().k(str);
    }

    @SuppressLint({"CheckResult"})
    public void y(final boolean z, final String str, final String str2, final m2o m2oVar, final boolean z2) {
        if (m2oVar != null) {
            m2oVar.a(0.0f);
            DeviceCallbackCenter.f().d(m2oVar);
        }
        if (this.f) {
            f2b.c(l, "downloadFile last time has'nt finish");
            return;
        }
        f2b.c(l, "downloadFile starting = " + str2);
        this.f = true;
        final String strB = rx5.b(str2);
        final String lastPathSegment = z ? Uri.parse(str2).getLastPathSegment() : strB;
        oi6.j().i(str2, rx5.a, lastPathSegment).D0(mqh.d()).h0(mqh.d()).z(new qr() { // from class: com.oplus.aiunit.vision.gx5
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                lx5.d(z, lastPathSegment, strB);
            }
        }).h0(oc0.b()).B0(new a04() { // from class: com.oplus.aiunit.vision.hx5
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                lx5.e((Float) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.ix5
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.D((Throwable) obj);
            }
        }, new qr() { // from class: com.oplus.aiunit.vision.jx5
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws Throwable {
                this.a.E(strB, z2, str, str2, m2oVar);
            }
        });
    }
}
