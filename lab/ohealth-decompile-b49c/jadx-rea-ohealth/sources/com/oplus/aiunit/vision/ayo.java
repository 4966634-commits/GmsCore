package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchface.WatchFaceApi;

/* loaded from: classes2.dex */
public class ayo {
    public static void a(String str) {
        WatchFaceApi watchFaceApiB = b();
        if (watchFaceApiB != null) {
            watchFaceApiB.e(str);
        }
    }

    public static WatchFaceApi b() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null) {
            return c(userDeviceInfoH.getModel());
        }
        f2b.g("WatchFaceRequester", "[request] UserDeviceInfo = null");
        return null;
    }

    public static WatchFaceApi c(String str) {
        String str2 = ((Boolean) ur5.e(str).a(new cg4())).booleanValue() ? "/watch_face_oneplus/getCurrentPreview" : "/watch_face/getCurrentPreview";
        f2b.c("WatchFaceRequester", "[getWatchFaceApi] routePath " + str2);
        return (WatchFaceApi) u1.c().a(str2).navigation();
    }

    public static void d(String str) {
        WatchFaceApi watchFaceApiB = b();
        if (watchFaceApiB != null) {
            watchFaceApiB.onDeviceConnected(str);
        }
    }

    public static void e(boolean z) {
        f2b.c("WatchFaceRequester", "[request] watch face preview， isForceUpdate=" + z);
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            f2b.g("WatchFaceRequester", "[request] UserDeviceInfo = null");
            return;
        }
        if (((Boolean) ur5.b(userDeviceInfoH).a(new x25())).booleanValue()) {
            f2b.c("WatchFaceRequester", "[request] type is band,and return");
            return;
        }
        WatchFaceApi watchFaceApiB = b();
        if (watchFaceApiB != null) {
            watchFaceApiB.t3(userDeviceInfoH.getMac(), z);
        }
    }

    public static void f(String str, bgd bgdVar) {
        if (TextUtils.isEmpty(str) || bgdVar == null) {
            f2b.v("WatchFaceRequester", "mac is null or listener is null");
            return;
        }
        WatchFaceApi watchFaceApiB = b();
        if (watchFaceApiB != null) {
            watchFaceApiB.V(str, bgdVar);
        }
    }

    public static void g(String str, String str2) {
        WatchFaceApi watchFaceApiC = c(str);
        if (watchFaceApiC != null) {
            watchFaceApiC.E(str, str2);
        }
    }
}
