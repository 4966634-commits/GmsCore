package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.main.bean.ResourceRequestBean;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class uzg {
    public List<ResourceRequestBean> a = new ArrayList();
    public final Proto.DeviceInfo b;
    public final String c;
    public final String d;
    public final List<BaseWatchFaceBean> e;
    public final ufl f;
    public final czg g;
    public final u51 h;

    public uzg(u51 u51Var) {
        this.h = u51Var;
        Proto.DeviceInfo deviceInfoH = u51Var.h();
        this.b = deviceInfoH;
        this.e = u51Var.k();
        ufl uflVarN = u51Var.n();
        this.c = uflVarN.B();
        this.d = uflVarN.C();
        this.f = uflVarN;
        this.g = new czg(deviceInfoH, u51Var.e(), uflVarN);
    }

    public czg a() {
        return this.g;
    }
}
