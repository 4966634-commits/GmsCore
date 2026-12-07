package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

@SuppressLint({"CheckResult"})
/* loaded from: classes11.dex */
public class b26 {
    public static int a;
    public static MutableLiveData<String> b = new MutableLiveData<>();

    static {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.y16
            @Override // java.lang.Runnable
            public final void run() {
                b26.b();
            }
        });
    }

    public static /* synthetic */ List a(z2h z2hVar) {
        List list = (List) z2hVar.b();
        return df3.a(list) ? Collections.EMPTY_LIST : list;
    }

    public static /* synthetic */ void b() {
        f2b.o("NotificationHelper", "---------------query userBoundDevices from db------------");
        SportHealthDataAPI.getInstance();
        lo4.managerApi.g().n().D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.z16
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return b26.a((z2h) obj);
            }
        }).d(new a04() { // from class: com.oplus.aiunit.vision.a26
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                b26.c((List) obj);
            }
        });
    }

    public static void c(List<UserDeviceInfo> list) {
        int size;
        if (list != null) {
            try {
                size = list.size();
            } catch (Exception e) {
                f2b.o("NotificationHelper", e.getMessage());
                return;
            }
        } else {
            size = 0;
        }
        f2b.o("NotificationHelper", "afterQueryPairedDevice --> " + size);
        if (a != size) {
            if (size > 0) {
                HashMap map = new HashMap();
                for (UserDeviceInfo userDeviceInfo : list) {
                    map.put(userDeviceInfo.getMac(), userDeviceInfo.getDeviceName());
                    map.put(userDeviceInfo.getBleMac(), userDeviceInfo.getDeviceName());
                }
                b.postValue(nk8.g(map));
                f2b.o("NotificationHelper", "paired device size changed");
            } else {
                b.postValue("");
                f2b.o("NotificationHelper", "have paired device 2 no paired");
            }
        }
        a = size;
    }
}
