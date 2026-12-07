package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public class vop {
    public static Map<String, String> a(Context context, String str) {
        TreeMap treeMap = new TreeMap();
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        if (deviceInfoH == null) {
            hnp.g("WfStoreHttpHeaderUtil", "[getHeadersMap] currentDeviceInfo = null,and return ");
            return treeMap;
        }
        String model = deviceInfoH.getModel();
        String firmwareVersion = deviceInfoH.getFirmwareVersion();
        treeMap.put("os", "1");
        treeMap.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
        treeMap.put("deviceType", deviceInfoH.getDeviceCategory());
        treeMap.put("deviceModel", model);
        treeMap.put("skuCode", model + "/" + deviceInfoH.getSku());
        treeMap.put("healthVersion", String.valueOf(ml0.g()));
        treeMap.put("deviceAppVersion", String.valueOf(deviceInfoH.getDeviceAppVersion()));
        treeMap.put("firmwareId", ut7.a(firmwareVersion));
        treeMap.put("firmwareVersion", String.valueOf(ut7.c(firmwareVersion)));
        treeMap.put("shape", String.valueOf(deviceInfoH.getScreenTypeValue()));
        treeMap.put("lang", context.getString(com.heytap.health.watch.watchface.R$string.watch_face_env_language));
        treeMap.put("region", "CN");
        treeMap.put("ch", "OPPO");
        treeMap.put("source", "1");
        treeMap.put("screen", deviceInfoH.getScreenHeight() + "#" + deviceInfoH.getScreenWidth());
        treeMap.put("colorOsVersion", String.valueOf(xim.o()));
        return treeMap;
    }
}
