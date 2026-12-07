package com.heytap.health.sport.sportrecord;

import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.health.base.share.SportShareDataBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public interface SportRecordService extends IProvider {
    void U2(String str, SportShareDataBean sportShareDataBean, Function1<SportShareDataBean, Unit> function1);
}
