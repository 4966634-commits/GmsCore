package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.List;

/* loaded from: classes10.dex */
public class w56 {
    public static String a(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    public static UserDeviceInfo b(String str) {
        return lo4.managerApi.getBoundDeviceInfoByMac(str);
    }

    public static String c(String str) {
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        if (boundDeviceInfos != null && boundDeviceInfos.size() != 0) {
            for (UserDeviceInfo userDeviceInfo : boundDeviceInfos) {
                if (TextUtils.equals(userDeviceInfo.getMac(), str)) {
                    return userDeviceInfo.getModel();
                }
            }
        }
        return null;
    }

    public static boolean d(String str) {
        try {
            return Integer.parseInt(String.valueOf(str.charAt(1))) == 3;
        } catch (Exception unused) {
            f2b.o("DeviceTypeUtil", "parse os version fail");
            return false;
        }
    }

    public static boolean e(int i) {
        return es5.INSTANCE.m().containsKey(Integer.valueOf(i));
    }
}
