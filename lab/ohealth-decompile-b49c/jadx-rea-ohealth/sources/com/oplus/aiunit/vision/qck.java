package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public class qck {
    public static boolean a(String str) {
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        if (df3.a(boundDeviceInfos)) {
            return false;
        }
        Iterator<UserDeviceInfo> it = boundDeviceInfos.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getDeviceUniqueId(), str)) {
                return true;
            }
        }
        return false;
    }
}
