package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.DeviceInfo;
import com.heytap.databaseengine.model.UserBoundDevice;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class rm4 {
    public static /* synthetic */ udd b(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((UserBoundDevice) it.next()).getDeviceUniqueId());
        }
        return i(context, arrayList);
    }

    public static /* synthetic */ List c(CommonBackBean commonBackBean) {
        ArrayList arrayList = new ArrayList();
        if (commonBackBean.getErrorCode() != 0) {
            gp4.b("DBAccountDeviceProcessor", "convertToDeviceInfo faile,errorcode:" + commonBackBean.getErrorCode());
            return arrayList;
        }
        Object obj = commonBackBean.getObj();
        if (obj != null && (obj instanceof List)) {
            return (List) obj;
        }
        gp4.b("DBAccountDeviceProcessor", "convertToDeviceInfo success,but obj not instanceof list");
        return arrayList;
    }

    public static /* synthetic */ List d(CommonBackBean commonBackBean) {
        ArrayList arrayList = new ArrayList();
        if (commonBackBean.getErrorCode() != 0) {
            gp4.b("DBAccountDeviceProcessor", "convertToUserBoundDevices faile,errorcode:" + commonBackBean.getErrorCode());
            return arrayList;
        }
        Object obj = commonBackBean.getObj();
        if (obj != null && (obj instanceof List)) {
            return (List) obj;
        }
        gp4.b("DBAccountDeviceProcessor", "convertToUserBoundDevices success, but obj not instanceof list");
        return arrayList;
    }

    public static /* synthetic */ Boolean e(String str, CommonBackBean commonBackBean) {
        gp4.d("DBAccountDeviceProcessor", "deleteUserBoundDevice errorcode:" + commonBackBean.getErrorCode() + ",mac:" + d7b.a(str));
        return commonBackBean.getErrorCode() == 0 ? Boolean.TRUE : Boolean.FALSE;
    }

    @NotNull
    public static g98<CommonBackBean, List<DeviceInfo>> f() {
        return new g98() { // from class: com.oplus.aiunit.vision.qm4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return rm4.c((CommonBackBean) obj);
            }
        };
    }

    @NotNull
    public static g98<CommonBackBean, List<UserBoundDevice>> g() {
        return new g98() { // from class: com.oplus.aiunit.vision.pm4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return rm4.d((CommonBackBean) obj);
            }
        };
    }

    public static ocd<Boolean> h(Context context, final String str) {
        boolean z = context instanceof LifecycleOwner;
        return SportHealthDataAPI.getInstance().deleteUserBoundDevice(bm.a().n(), str).e0(new g98() { // from class: com.oplus.aiunit.vision.mm4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return rm4.e(str, (CommonBackBean) obj);
            }
        });
    }

    public static ocd<List<DeviceInfo>> i(Context context, List<String> list) {
        return SportHealthDataAPI.getInstance().getDeviceInfo(list).e0(f()).D0(mqh.d());
    }

    public static String j() {
        return bm.a().n();
    }

    public static ocd<List<UserBoundDevice>> k(Context context) {
        return SportHealthDataAPI.getInstance().getUserBoundDevices(j()).e0(g());
    }

    public static ocd<List<DeviceInfo>> l(final Context context) {
        return k(context).N(new g98() { // from class: com.oplus.aiunit.vision.om4
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return rm4.b(context, (List) obj);
            }
        }).D0(mqh.d());
    }

    public static ocd<List<UserDeviceInfo>> m(Context context) {
        return ocd.W0(l(context), k(context), new mk1() { // from class: com.oplus.aiunit.vision.nm4
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return u35.b((List) obj2, (List) obj);
            }
        }).D0(mqh.d());
    }
}
