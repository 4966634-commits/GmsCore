package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.List;

/* loaded from: classes10.dex */
public class u3p {
    public static boolean a(String str, int i) {
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        if (boundDeviceInfos.size() == 0) {
            return false;
        }
        for (UserDeviceInfo userDeviceInfo : boundDeviceInfos) {
            if (TextUtils.equals(userDeviceInfo.getMac(), str)) {
                return c(userDeviceInfo.getFirmwareVersion(), i);
            }
        }
        return false;
    }

    public static int b(String str) {
        try {
            String[] strArrSplit = str.split("_");
            if (strArrSplit.length < 4 || strArrSplit[2].length() <= 2) {
                return 0;
            }
            return Integer.parseInt(strArrSplit[2].substring(2));
        } catch (Exception e) {
            f2b.g("WatchVersionUtil", "getDeviceVersion error=" + e);
            return 0;
        }
    }

    public static boolean c(String str, int i) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            f2b.g("WatchVersionUtil", "isOverThanVersion version is empty");
            return false;
        }
        try {
            String[] strArrSplit = str.split("_");
            if (strArrSplit.length >= 4 && strArrSplit[2].length() > 2) {
                int i2 = Integer.parseInt(strArrSplit[2].substring(2));
                f2b.c("WatchVersionUtil", "isSupportAutoSportRecognize:" + str + ",int:" + i2);
                if (i2 >= i) {
                    return true;
                }
            }
        } catch (Exception e) {
            f2b.g("WatchVersionUtil", "isOverThanVersion error=" + e);
        }
        return false;
    }
}
