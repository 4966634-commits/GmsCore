package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.fm7;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class k21 {
    public long a = 0;
    public String b = jf8.a().getFilesDir().getAbsolutePath() + "/band_report/";

    public static class a {
        public static final k21 a = new k21();
    }

    public static k21 f() {
        return a.a;
    }

    public void d() {
        String strV = gz0.s().v();
        boolean zG = hnh.m("preference_oobe").g("key_band_report_enable_" + strV);
        boolean z = this.a == 0 || System.currentTimeMillis() - this.a >= 180000;
        f2b.o("BandReportManager", "collectReport | || needCollectReport=" + z + " report=" + zG + " deviceMac=" + strV);
        if (z) {
            this.a = System.currentTimeMillis();
            xl7.c(new File(this.b));
            fm7 fm7Var = new fm7(2, "band_report", this.b);
            fm7Var.S(new fm7.b() { // from class: com.oplus.aiunit.vision.h21
                @Override // com.oplus.aiunit.vision.fm7.b
                public final void a(String str, String str2) {
                    this.a.g(str, str2);
                }
            });
            fm7Var.w();
        }
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void g(final String str, final String str2) {
        f2b.o("BandReportManager", "getDeviceInfoAndReport | filePath=" + str + " mac=" + str2);
        kx5.c(str2).e(new zv5() { // from class: com.oplus.aiunit.vision.i21
            @Override // com.oplus.aiunit.vision.zv5
            public final void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
                this.a.i(str2, str, dMProto$ConnectDeviceInfo);
            }
        });
    }

    public final /* synthetic */ void h(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, add addVar) throws Exception {
        j(str, dMProto$ConnectDeviceInfo);
        addVar.onNext(Boolean.TRUE);
    }

    public final /* synthetic */ void i(String str, final String str2, final DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        boolean zG = hnh.m("preference_oobe").g("key_band_report_enable_" + str);
        f2b.c("BandReportManager", "getDeviceInfoAndReport | report=" + zG + " mac=" + str);
        if (zG) {
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.j21
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Exception {
                    this.a.h(str2, dMProto$ConnectDeviceInfo, addVar);
                }
            }).D0(mqh.d()).h0(mqh.d()).c();
        }
    }

    public final void j(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) throws Exception {
        try {
            HashMap map = new HashMap(8);
            if (dMProto$ConnectDeviceInfo != null) {
                map.put("device_model", dMProto$ConnectDeviceInfo.getDeviceModel());
                map.put("device_sku", dMProto$ConnectDeviceInfo.getDeviceSku());
                map.put("device_sn", dMProto$ConnectDeviceInfo.getDeviceSn());
                map.put("device_soft_version", dMProto$ConnectDeviceInfo.getDeviceSoftVersion());
            }
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[2];
            loop0: while (true) {
                boolean z = true;
                while (fileInputStream.read(bArr) != -1) {
                    if (z && (bArr[0] & 255) != 165) {
                        throw new Exception("parse error!!");
                    }
                    if (z && (bArr[0] & 255) == 165) {
                        bArr = new byte[bArr[1]];
                        z = false;
                    } else {
                        o11 o11Var = new o11(bArr);
                        Map<String, Object> map2 = o11Var.c;
                        if (map2 != null) {
                            map2.putAll(map);
                        }
                        f2b.o("BandReportManager", "report | eventId=" + o11Var.a + " map=" + o11Var.c);
                        TextUtils.isEmpty(o11Var.a);
                        bArr = new byte[2];
                    }
                }
                fileInputStream.close();
                break loop0;
            }
        } catch (Exception e) {
            f2b.g("BandReportManager", "[report] --> " + e.getMessage());
        }
        f2b.c("BandReportManager", "report | path=" + this.b + " delete=" + xl7.c(new File(this.b)));
    }
}
