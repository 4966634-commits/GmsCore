package com.oplus.aiunit.vision;

import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.n56;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/lz5;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/n56;", "c", "()Lcom/oplus/aiunit/vision/n56;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "list", "", "f", "(Ljava/util/List;)V", "deviceType", "e", "(Lcom/oplus/aiunit/vision/n56;)V", "", "d", "()I", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class lz5 {

    @NotNull
    public static final lz5 a = new lz5();

    @JvmStatic
    @NotNull
    public static final n56 c() {
        int iD = a.d();
        gp4.d("DeviceManagerHelper", "getBoundDeviceType:" + iD);
        return n56.INSTANCE.a(iD);
    }

    public static final void g(List list) {
        n56 n56Var;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            n56Var = n56.c.c;
        } else {
            n56Var = n56.f.c;
            Iterator it = list.iterator();
            if (it.hasNext()) {
                UserDeviceInfo userDeviceInfo = (UserDeviceInfo) it.next();
                n56 n56Var2 = (n56) ur5.e(userDeviceInfo.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.kz5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return lz5.h((DeviceModel) obj);
                    }
                });
                gp4.d("DeviceManagerHelper", "updateDeviceListType type:" + n56Var2 + " model:" + userDeviceInfo.getModel() + " mac:" + d7b.a(userDeviceInfo.getMac()));
                n56Var = n56Var2;
            }
        }
        gp4.d("DeviceManagerHelper", "updateDeviceListType size:" + (list != null ? Integer.valueOf(list.size()) : null) + " type:" + n56Var);
        a.e(n56Var);
    }

    public static final n56 h(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.M() ? n56.a.c : applyMode.j4() ? n56.e.c : n56.f.c;
    }

    public final int d() {
        return ifi.b(jf8.a(), "device_list_type");
    }

    public final void e(n56 deviceType) {
        ifi.f(jf8.a(), "device_list_type", deviceType.getType());
    }

    public final void f(@Nullable final List<? extends UserDeviceInfo> list) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.jz5
            @Override // java.lang.Runnable
            public final void run() {
                lz5.g(list);
            }
        });
    }
}
