package com.heytap.health.connect.rawapi.impl;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes8.dex */
public abstract class IMessageHandler implements IProvider {
    public void B3(String str, MessageEvent messageEvent) {
    }

    public void J2(Context context) {
    }

    public long R() {
        return 15000L;
    }

    public void e4(String str, yn7 yn7Var) {
    }

    public void f4(String str, yn7 yn7Var) {
    }

    public void g4(String str, yn7 yn7Var) {
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        J2(context);
    }

    public void onDestroy() {
    }
}
