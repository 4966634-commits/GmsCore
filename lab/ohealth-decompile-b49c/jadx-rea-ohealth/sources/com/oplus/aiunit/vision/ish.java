package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.operation.IOperationDeviceInfoService;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;

/* loaded from: classes10.dex */
public class ish {
    public static IOperationDeviceInfoService a;

    public static Bundle a(Bundle bundle) {
        if (a == null) {
            a = (IOperationDeviceInfoService) u1.c().a("/device_settings_impl/connect/operation").navigation();
        }
        if (!TextUtils.isEmpty(a.F2())) {
            bundle.putString("currentMac", a.F2());
        }
        if (bundle.containsKey("needModel") && !TextUtils.isEmpty(a.S1())) {
            bundle.putString("model", a.S1());
        }
        if (bundle.containsKey("needSoftVersion") && !TextUtils.isEmpty(a.w3())) {
            bundle.putString("softVersion", a.w3());
        }
        if (bundle.containsKey("needBleMac") && !TextUtils.isEmpty(a.c4())) {
            bundle.putString("ble_mac", a.c4());
        }
        if (bundle.containsKey("isConnected")) {
            bundle.putBoolean("isConnected", bundle.getString("isConnected").equalsIgnoreCase("true"));
        }
        if (bundle.containsKey("needConnectionState")) {
            bundle.putInt("connectionState", a.N0());
        }
        if (bundle.containsKey("needDeviceName")) {
            bundle.putString(ServiceNodeBundleKeys.DEVICE_NAME, a.E1());
        }
        if (bundle.containsKey("needDeviceIcon")) {
            bundle.putParcelable("deviceIcon", a.G1());
        }
        if (bundle.containsKey("needDeviceIconPath")) {
            bundle.putString("deviceIconPath", a.j0());
        }
        if (bundle.containsKey("needOtaVersion")) {
            bundle.putString("otaVersion", a.y1());
        }
        if (bundle.containsKey("needDeviceType")) {
            bundle.putInt("deviceType", a.n3());
        }
        if (bundle.containsKey("needDeviceUniqueId")) {
            bundle.putString("deviceUniqueId", a.P());
        }
        if (bundle.containsKey("needHardwareVersion")) {
            bundle.putString("hardwareVersion", a.w2());
        }
        if (bundle.containsKey("needDeviceSn")) {
            bundle.putString("deviceSn", a.P2());
        }
        if (bundle.containsKey("needDeviceImei")) {
            bundle.putString(DBTableConstants.UserBoundDeviceTable.IMEI, a.C3());
        }
        if (bundle.containsKey("needDeviceBleSecret")) {
            bundle.putString("bleSecretMetadata", a.R0());
        }
        if (bundle.containsKey("needAppTerminalId")) {
            bundle.putString("appTerminalId", a.J3());
        }
        if (bundle.containsKey("needDeviceBindingTime")) {
            bundle.putLong("bindingTime", a.E2());
        }
        if (bundle.containsKey("needDeviceSku")) {
            bundle.putString("sku", a.v());
        }
        if (bundle.containsKey("needDeviceSkuCode")) {
            bundle.putString("skuCode", a.W3());
        }
        if (bundle.containsKey("needDeviceManageIdImage")) {
            bundle.putString("deviceManageIdImage", a.X2());
        }
        if (bundle.containsKey("needDeviceMarketMode")) {
            bundle.putInt("marketMode", a.g3());
        }
        if (bundle.containsKey("needMarketModeTimestamp")) {
            bundle.putLong("marketModeTimestamp", a.P0());
        }
        if (bundle.containsKey("needProjectId")) {
            bundle.putString("projectId", a.P3());
        }
        if (bundle.containsKey("needBoardId")) {
            bundle.putString("boardId", a.z0());
        }
        if (bundle.containsKey("needSubDeviceType")) {
            bundle.putInt("subDeviceType", a.f0());
        }
        if (bundle.containsKey("needDeviceOsVersion")) {
            bundle.putString("deviceOsVersion", a.n2());
        }
        if (bundle.containsKey("needDeviceMarketName")) {
            bundle.putString("deviceMarketName", a.Q2());
        }
        if (bundle.containsKey("needSkuMarketName")) {
            bundle.putString("skuMarketName", a.k1());
        }
        if (bundle.containsKey("needConnectionState")) {
            bundle.putInt("connectionState", a.N0());
        }
        if (bundle.containsKey("needCapacityPercent")) {
            bundle.putInt("capacityPercent", a.R3());
        }
        if (bundle.containsKey("needClickable")) {
            bundle.putBoolean("clickable", a.S3());
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004f A[PHI: r1
  0x004f: PHI (r1v21 java.lang.String) = (r1v8 java.lang.String), (r1v9 java.lang.String) binds: [B:9:0x004d, B:12:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bundle b(Uri uri) {
        Bundle bundle = new Bundle();
        String string = uri.toString();
        if (!TextUtils.isEmpty(string)) {
            String strSubstring = string.substring(string.indexOf("?") + 1, string.length());
            if (!TextUtils.isEmpty(strSubstring)) {
                String str = "";
                String strReplaceAll = strSubstring.replaceAll(" ", "");
                f2b.c("SchemesUtils", "queryUri = " + strReplaceAll);
                String str2 = "website";
                if (strReplaceAll.contains("website")) {
                    str = str2;
                    if (!TextUtils.isEmpty(str)) {
                        bundle.putString(str, strReplaceAll.substring(strReplaceAll.indexOf(str) + str.length() + 1));
                        strReplaceAll = strReplaceAll.substring(0, strReplaceAll.indexOf(str));
                    }
                    if (!TextUtils.isEmpty(strReplaceAll)) {
                        String[] strArrSplit = strReplaceAll.split(SmartXAxisRenderer.STR);
                        for (int i = 0; i < strArrSplit.length; i++) {
                            String str3 = strArrSplit[i];
                            String strSubstring2 = str3.substring(0, str3.indexOf(zzfjs.zzaO));
                            String str4 = strArrSplit[i];
                            String strSubstring3 = str4.substring(str4.indexOf(zzfjs.zzaO) + 1, strArrSplit[i].length());
                            f2b.c("SchemesUtils", strSubstring2 + " = " + strSubstring3);
                            bundle.putString(strSubstring2, strSubstring3);
                        }
                        if (bundle.containsKey("needMac")) {
                            return a(bundle);
                        }
                    }
                } else {
                    str2 = "jumpUrl";
                    if (strReplaceAll.contains("jumpUrl")) {
                    }
                    if (!TextUtils.isEmpty(str)) {
                    }
                    if (!TextUtils.isEmpty(strReplaceAll)) {
                    }
                }
            }
        }
        return bundle;
    }
}
