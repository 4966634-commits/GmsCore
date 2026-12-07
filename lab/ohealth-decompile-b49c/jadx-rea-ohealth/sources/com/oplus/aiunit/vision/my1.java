package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.controller.BTDevice;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class my1 {

    public class a extends yb1<List<UserDeviceInfo>> {
        public final /* synthetic */ b i;
        public final /* synthetic */ List j;

        public a(b bVar, List list) {
            this.i = bVar;
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            gp4.a("BondNodeFilter", "[matchDeviceInBondList] onFailure " + str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<UserDeviceInfo> list) {
            gp4.a("BondNodeFilter", "onSuccess() called with: result = [" + list + "]");
            if (list == null || list.isEmpty()) {
                gp4.d("BondNodeFilter", "matchDeviceInBondList is empty");
                this.i.a(this.j);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (BTDevice bTDevice : this.j) {
                gp4.a("BondNodeFilter", "for() device id=" + d7b.a(bTDevice.getMac()));
                boolean z = false;
                for (UserDeviceInfo userDeviceInfo : list) {
                    boolean zEquals = TextUtils.equals(bTDevice.getMac(), userDeviceInfo.getMac());
                    gp4.d("BondNodeFilter", "for() UserDeviceInfo called with: equalsMac = [" + zEquals + "] device.getMac=" + d7b.a(bTDevice.getMac()) + " info.getMac=" + d7b.a(userDeviceInfo.getMac()));
                    if (zEquals) {
                        z = true;
                    }
                }
                if (!z) {
                    arrayList.add(bTDevice);
                    gp4.a("BondNodeFilter", "onSuccess: add device=" + bTDevice);
                }
            }
            gp4.a("BondNodeFilter", "[filter] matchDeviceInBondList :" + arrayList.toString());
            this.i.a(arrayList);
        }
    }

    public interface b {
        void a(List<BTDevice> list);
    }

    public static void a(List<BTDevice> list, BaseActivity baseActivity, b bVar) {
        gp4.a("BondNodeFilter", "filter() called with: list = [" + list + "], context = [" + baseActivity + "], listener = [" + bVar + "]");
        if (bVar == null) {
            gp4.a("BondNodeFilter", "filter: listener null");
        } else if (list == null || list.isEmpty()) {
            bVar.a(new ArrayList());
        } else {
            tp5.a().k(baseActivity, new a(bVar, list));
        }
    }
}
