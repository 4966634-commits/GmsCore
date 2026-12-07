package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class up7 implements mo4 {
    public WeakReference<f22> a;

    public up7(f22 f22Var) {
        this.a = new WeakReference<>(f22Var);
    }

    public final void b(String str) {
        f22 f22Var = this.a.get();
        if (f22Var == null) {
            f2b.c("FindConnectedNodeTask", "[onSuccess] callback is miss");
        } else {
            f2b.c("FindConnectedNodeTask", " [getConnectedNodes] onFailure");
            f22Var.a();
        }
    }

    public final void c(Bundle bundle) {
        f22 f22Var = this.a.get();
        if (f22Var == null) {
            f2b.c("FindConnectedNodeTask", "[onSuccess] callback is miss");
            return;
        }
        bundle.setClassLoader(jf8.a().getClassLoader());
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("extra_connected_nodes");
        if (parcelableArrayList == null || parcelableArrayList.size() == 0) {
            f2b.o("FindConnectedNodeTask", "[onSuccess] nodes size is 0");
            f22Var.a();
            return;
        }
        f2b.o("FindConnectedNodeTask", "[getConnectedDeviceOfWearOS] Thread:" + Thread.currentThread().toString());
        ArrayList arrayList = new ArrayList();
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            Node node = (Node) it.next();
            f2b.o("FindConnectedNodeTask", "[getConnectedDeviceOfWearOS] node:" + node.toString());
            Module mainModule = node.getMainModule();
            if (mainModule != null) {
                BTDevice bTDevice = new BTDevice();
                bTDevice.setMac(mainModule.getMacAddress());
                bTDevice.setName(node.getDisplayName());
                bTDevice.setDeviceModel((String) ur5.a(bTDevice.getName()).a(new Function1() { // from class: com.oplus.aiunit.vision.tp7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ((DeviceModel) obj).p7();
                    }
                }));
                arrayList.add(bTDevice);
            }
        }
        f22Var.onSuccess(arrayList);
    }

    @Override // com.oplus.aiunit.vision.mo4
    public void onResult(boolean z, String str, @Nullable Bundle bundle) {
        if (z) {
            c(bundle);
        } else {
            b(str);
        }
    }
}
