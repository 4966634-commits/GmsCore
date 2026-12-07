package com.heytap.sports.export;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.step.StepService;
import com.heytap.sports.R$string;
import com.heytap.sports.service.helper.NotificationHelper;
import com.oplus.aiunit.vision.bdl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.pc7;
import com.oplus.aiunit.vision.v9k;

@Route(path = "/sports/step")
/* loaded from: classes7.dex */
public class StepServiceImpl implements StepService {
    @Override // com.heytap.health.base.step.StepService
    public void L0(int i) {
        if (i > 0) {
            bdl.i().j().b().Z(i);
        } else {
            NotificationHelper.k().w();
        }
    }

    @Override // com.heytap.health.base.step.StepService
    public String M(Context context) {
        return context.getString(R$string.sports_dialog_message_need_locate_permission_i);
    }

    @Override // com.heytap.health.base.step.StepService
    public void O3() {
        f2b.c("StepServiceImpl", "syncCloudData enter");
        bdl.i().j().b().S();
        bdl.i().j().i(hnh.l().h("open_phone_step_counter", true));
    }

    @Override // com.heytap.health.base.step.StepService
    public int getStep() {
        return 100;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        f2b.o("StepServiceImpl", "init enter");
        bdl.i().l(context);
    }

    @Override // com.heytap.health.base.step.StepService
    public void j2(Context context) {
        if (bdl.i().n()) {
            pc7.d(v9k.a());
            pc7.e();
        } else {
            bdl.i().j().b().B(false);
        }
        bdl.i().g(context);
    }
}
