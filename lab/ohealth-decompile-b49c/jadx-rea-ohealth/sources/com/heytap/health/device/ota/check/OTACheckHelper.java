package com.heytap.health.device.ota.check;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mrd;
import com.oplus.aiunit.vision.o6b;
import com.oplus.aiunit.vision.v6d;
import com.oplus.aiunit.vision.wmh;
import com.oplus.aiunit.vision.yfn;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class OTACheckHelper {
    public static boolean a(int i, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        f2b.o("OTACheckHelper", "[checkDeviceBattery] --> deviceBattery: " + i + ", deviceModel: " + dMProto$ConnectDeviceInfo.getDeviceModel());
        return mrd.a(dMProto$ConnectDeviceInfo.getDeviceBtMac()).X3() ? i >= 40 : i >= 30;
    }

    public static void b(String str, String str2) {
        String str3 = "key_ota_file_url" + o6b.b(str);
        String strT = wmh.a().t(str3);
        if (TextUtils.isEmpty(strT)) {
            return;
        }
        HashMap map = (HashMap) GsonUtil.b(strT, new TypeToken<HashMap<String, String>>() { // from class: com.heytap.health.device.ota.check.OTACheckHelper.1
        }.getType());
        if (map != null && !TextUtils.equals(str2, (CharSequence) map.get("key_ota_version"))) {
            v6d.b((String) map.get("key_ota_file_url"));
        }
        wmh.a().H(str3);
    }

    public static void c(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("key_ota_version", str2);
        map.put("key_ota_file_url", str3);
        wmh.a().B("key_ota_file_url" + o6b.b(str), GsonUtil.e(map));
    }

    public static boolean d(String str, OTAVersion oTAVersion) {
        if (System.currentTimeMillis() - wmh.a().r("key_ota_oobe_timestamp" + str, 0L) < 14400000) {
            f2b.o("OTACheckHelper", "in oobe protect time");
            return false;
        }
        if (oTAVersion.forceUpdate) {
            f2b.o("OTACheckHelper", "force update");
            return true;
        }
        if (!TextUtils.equals(wmh.a().t("key_ota_dialog_version" + str), oTAVersion.otaVersion)) {
            f2b.c("OTACheckHelper", "newer version");
            return true;
        }
        long jR = wmh.a().r("key_ota_dialog_timestamp" + str, 0L);
        f2b.c("OTACheckHelper", "timestamp: " + yfn.a(jR));
        return System.currentTimeMillis() - jR > 86400000;
    }

    public static boolean e(String str, OTAVersion oTAVersion) {
        if (System.currentTimeMillis() - wmh.a().r("key_ota_oobe_timestamp" + str, 0L) < 14400000) {
            f2b.o("OTACheckHelper", "in oobe protect time");
            return false;
        }
        if (!TextUtils.equals(wmh.a().t("key_ota_notification_version" + str), oTAVersion.otaVersion)) {
            f2b.c("OTACheckHelper", "newer version");
            return true;
        }
        long jR = wmh.a().r("key_ota_notification_timestamp" + str, 0L);
        f2b.c("OTACheckHelper", "timestamp: " + yfn.a(jR));
        return System.currentTimeMillis() - jR > 86400000;
    }

    public static void f(String str) {
        wmh.a().A("key_ota_oobe_timestamp" + str, System.currentTimeMillis());
    }

    public static void g(String str, OTAVersion oTAVersion) {
        wmh.a().A("key_ota_dialog_timestamp" + str, System.currentTimeMillis());
        wmh.a().B("key_ota_dialog_version" + str, oTAVersion.otaVersion);
    }

    public static void h(String str, OTAVersion oTAVersion) {
        wmh.a().A("key_ota_notification_timestamp" + str, System.currentTimeMillis());
        wmh.a().B("key_ota_notification_version" + str, oTAVersion.otaVersion);
    }
}
