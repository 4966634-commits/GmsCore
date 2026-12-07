package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class yl implements so9 {

    public class a extends yv0<List<UserDeviceInfo>> {
        public final /* synthetic */ yb1 i;

        public a(yb1 yb1Var) {
            this.i = yb1Var;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<UserDeviceInfo> list) {
            if (list.isEmpty()) {
                this.i.b(new Throwable("database error"), "device item is empty");
            } else {
                this.i.d(list);
            }
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            gp4.b("AccountDeviceRequestManagerNoCImpl", "queryUserDeviceListByApp " + th.getMessage());
            this.i.b(th, th.getMessage());
        }
    }

    public static /* synthetic */ List b(z2h z2hVar) {
        return (List) z2hVar.a(new ArrayList());
    }

    @Override // com.oplus.aiunit.vision.so9
    public void a(yb1<List<UserDeviceInfo>> yb1Var) {
        c(jf8.a(), yb1Var);
    }

    public void c(Context context, yb1<List<UserDeviceInfo>> yb1Var) {
        f2b.c("AccountDeviceRequestManagerNoCImpl", "queryUserDeviceListByApp: ");
        DMLocalDeviceManager.a.H().n().e0(new g98() { // from class: com.oplus.aiunit.vision.xl
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return yl.b((z2h) obj);
            }
        }).D0(mqh.d()).h0(oc0.b()).subscribe(new a(yb1Var));
    }
}
