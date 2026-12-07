package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.band.reciver.OOBEReceiver;
import com.heytap.health.band.reciver.TimeChangedReceiver;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watchpair.controller.BTDevice;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class m21 {
    public static final lz0 a = new a();

    public class a implements lz0 {
        @Override // com.oplus.aiunit.vision.lz0
        public void a(BTDevice bTDevice) {
            if (((Boolean) ur5.e(bTDevice.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.l21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((DeviceModel) obj).F7());
                }
            })).booleanValue()) {
                lx5.z(bTDevice.getMac()).v();
                u11.p().M();
            }
        }

        @Override // com.oplus.aiunit.vision.lz0
        public void b(BTDevice bTDevice) {
        }
    }

    public static void a(Context context) {
        c(context);
        b(context);
    }

    public static void b(Context context) {
        k11.a().l(a);
    }

    public static void c(Context context) {
        OOBEReceiver.a(context);
        TimeChangedReceiver.b(context);
    }
}
