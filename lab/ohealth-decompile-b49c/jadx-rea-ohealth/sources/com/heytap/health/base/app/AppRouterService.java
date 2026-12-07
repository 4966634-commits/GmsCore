package com.heytap.health.base.app;

import android.app.Activity;
import android.content.DialogInterface;
import com.alibaba.android.arouter.facade.template.IProvider;

/* loaded from: classes8.dex */
public interface AppRouterService extends IProvider {
    void A(Activity activity);

    void E0(Activity activity, DialogInterface.OnClickListener onClickListener);

    void X0(Activity activity, String str);

    int d3(Activity activity, String str);

    String u0();
}
