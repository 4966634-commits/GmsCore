package com.heytap.health.core.router.providers;

import android.content.Intent;
import android.view.View;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.databaseengine.model.ECGRecord;

/* loaded from: classes10.dex */
public interface IECGService extends IProvider {
    boolean M1(String str);

    boolean e2();

    Intent m(boolean z, View view);

    boolean r2(String str);

    void u1();

    String x1(ECGRecord eCGRecord);

    void y0(View view, boolean z);
}
