package com.heytap.sports.export;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.sport.sportrecord.SportRecordService;
import com.oplus.aiunit.vision.fpk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Route(path = "/sports/SportRecordService")
/* loaded from: classes7.dex */
public class SportRecordServiceImpl implements SportRecordService {
    @Override // com.heytap.health.sport.sportrecord.SportRecordService
    public void U2(String str, SportShareDataBean sportShareDataBean, Function1<SportShareDataBean, Unit> function1) {
        new fpk().e(str, sportShareDataBean, function1);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
