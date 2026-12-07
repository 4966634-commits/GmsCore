package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ly8 {
    public static /* synthetic */ void d(ci3 ci3Var, Boolean bool) {
        if (bool.booleanValue()) {
            ci3Var.onResult(0);
        } else {
            ci3Var.onResult(0);
        }
    }

    public static void e(boolean z, ci3<Boolean> ci3Var) {
        String strL = l();
        if (TextUtils.isEmpty(strL)) {
            f2b.c("HealthModuleDevices", "enableAutoStopSnoringRisk mac is null");
            ci3Var.onResult(Boolean.FALSE);
        } else {
            f2b.c("HealthModuleDevices", "enableAutoStopSnoringRisk:" + strL);
        }
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).Q3(strL, z, ci3Var);
    }

    public static void f(final ci3<Integer> ci3Var) {
        String strL = l();
        if (TextUtils.isEmpty(strL)) {
            f2b.c("HealthModuleDevices", "enableRealTimeSpo2 mac is null");
            ci3Var.onResult(-2);
            return;
        }
        f2b.c("HealthModuleDevices", "enableRealTimeSpo2:" + strL);
        if (((Boolean) ur5.d(strL).a(new Function1() { // from class: com.oplus.aiunit.vision.iy8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).k9());
            }
        })).booleanValue()) {
            ci3Var.onResult(-3);
        } else {
            ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).O(strL, Boolean.TRUE, new ci3() { // from class: com.oplus.aiunit.vision.jy8
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    ly8.d(ci3Var, (Boolean) obj);
                }
            });
        }
    }

    public static boolean g() {
        String strH = h();
        if (TextUtils.isEmpty(strH)) {
            return false;
        }
        return ((Boolean) ur5.d(strH).a(new Function1() { // from class: com.oplus.aiunit.vision.ky8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).F7());
            }
        })).booleanValue();
    }

    public static String h() {
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (((Boolean) ur5.d(currActiveMac).a(new Function1() { // from class: com.oplus.aiunit.vision.gy8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                uv5 uv5Var = (uv5) obj;
                return Boolean.valueOf(uv5Var.a0() && !uv5Var.e9());
            }
        })).booleanValue()) {
            return currActiveMac;
        }
        f2b.c("HealthModuleDevices", "getConnectDevicesMac mac is null");
        return null;
    }

    public static String i() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null && userDeviceInfoH.isCurrTerminal()) {
            String mac = userDeviceInfoH.getMac();
            if (((Boolean) ur5.d(mac).a(new fy8())).booleanValue()) {
                f2b.o("HealthModuleDevices", "getConnectDevicesMac2:" + d7b.a(mac));
                return mac;
            }
        }
        f2b.o("HealthModuleDevices", "getConnectDevicesMac2 mac is null");
        return null;
    }

    public static UserDeviceInfo j() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null && userDeviceInfoH.isCurrTerminal()) {
            String mac = userDeviceInfoH.getMac();
            if (((Boolean) ur5.d(mac).a(new fy8())).booleanValue()) {
                f2b.o("HealthModuleDevices", "getConnectUserDeviceInfo:" + d7b.a(mac));
                return userDeviceInfoH;
            }
        }
        f2b.o("HealthModuleDevices", "getConnectUserDeviceInfo is null");
        return null;
    }

    public static List<UserDeviceInfo> k() {
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        ArrayList arrayList = new ArrayList();
        for (UserDeviceInfo userDeviceInfo : boundDeviceInfos) {
            if (((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.hy8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    uv5 uv5Var = (uv5) obj;
                    return Boolean.valueOf(uv5Var.a0() && !uv5Var.e9());
                }
            })).booleanValue()) {
                arrayList.add(userDeviceInfo);
            }
        }
        f2b.c("HealthModuleDevices", "getCurBindDevices list:" + boundDeviceInfos.size() + "/list2:" + arrayList.size());
        return arrayList;
    }

    public static String l() {
        for (UserDeviceInfo userDeviceInfo : k()) {
            if (userDeviceInfo.isConnect()) {
                return userDeviceInfo.getMac();
            }
        }
        return null;
    }

    public static void m(ci3<Boolean> ci3Var) {
        String strL = l();
        if (TextUtils.isEmpty(strL)) {
            f2b.c("HealthModuleDevices", "isAutoStopSnoringRiskEnable mac is null");
            ci3Var.onResult(Boolean.FALSE);
        } else {
            f2b.c("HealthModuleDevices", "isAutoStopSnoringRiskEnable:" + strL);
        }
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).x(strL, ci3Var);
    }

    public static void n(ci3<Boolean> ci3Var) {
        String strH = h();
        if (TextUtils.isEmpty(strH)) {
            f2b.c("HealthModuleDevices", "isConnectDevicesAutoStopSnoringRiskEnable mac is null");
            ci3Var.onResult(Boolean.FALSE);
        } else {
            f2b.c("HealthModuleDevices", "isConnectDevicesAutoStopSnoringRiskEnable:" + strH);
        }
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).x(strH, ci3Var);
    }

    public static void o(ci3<Boolean> ci3Var) {
        String strH = h();
        if (TextUtils.isEmpty(strH)) {
            f2b.c("HealthModuleDevices", "isOsaEnable mac is null");
            ci3Var.onResult(Boolean.FALSE);
            return;
        }
        f2b.c("HealthModuleDevices", "isOsaEnable:" + strH);
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).f3(strH, ci3Var);
    }

    public static void p(ci3<Boolean> ci3Var) {
        String strH = h();
        if (TextUtils.isEmpty(strH)) {
            f2b.c("HealthModuleDevices", "isOsaEnable mac is null");
            ci3Var.onResult(Boolean.FALSE);
            return;
        }
        f2b.c("HealthModuleDevices", "isOsaEnable:" + strH);
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).Z(strH, ci3Var);
    }

    public static void q(Context context) {
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).t1(context, h());
    }

    public static void r(Context context) {
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).k2(context, h());
    }
}
