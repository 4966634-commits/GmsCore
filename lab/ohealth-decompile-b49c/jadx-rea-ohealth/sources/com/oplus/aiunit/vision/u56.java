package com.oplus.aiunit.vision;

import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.processor.bean.DeviceTypeChoiceBean;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class u56 implements t56 {
    public final fr9 a = tp5.a();
    public final BaseActivity b;
    public final s56 c;

    public class a extends vv4<DeviceTypeChoiceBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.vv4
        public void a() {
            gp4.b("DeviceTypeChoiceOverseaPresenter", "[requestListData] get error");
            u56.this.c.k6();
        }

        @Override // com.oplus.aiunit.vision.vv4
        public void b(List<DeviceTypeChoiceBean> list) {
            u56.this.d(list);
        }
    }

    public u56(@NotNull s56 s56Var) {
        this.b = s56Var.getContext();
        this.c = s56Var;
    }

    @Override // com.oplus.aiunit.vision.t56
    public void a() {
        this.a.j(new a());
    }

    public final void d(List<DeviceTypeChoiceBean> list) {
        if (list == null || list.isEmpty()) {
            gp4.a("DeviceTypeChoiceOverseaPresenter", "[requestListData] list is empty");
        } else {
            this.c.J6(list);
        }
    }
}
