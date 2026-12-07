package com.heytap.wsport;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.ffd;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.rxk;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

@Route(path = "/wsport/MessageDispatch")
/* loaded from: classes7.dex */
public class DispatchMessage extends DMIMessageHandler {
    public static boolean i;

    static {
        boolean zH = c0f.h(jf8.a());
        i = zH;
        if (zH) {
            ffd.c();
        }
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(Context context) {
        super.J2(context);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public long R() {
        return super.R();
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(String str, MessageEvent messageEvent) {
        super.e4(str, messageEvent);
        if (i) {
            ffd.b().a(messageEvent);
        } else {
            rxk.i().f(messageEvent);
        }
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void f4(String str, yn7 yn7Var) {
        super.f4(str, yn7Var);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void g4(String str, yn7 yn7Var) {
        super.g4(str, yn7Var);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void h4(String str, yn7 yn7Var) {
        super.h4(str, yn7Var);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler, com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        super.init(context);
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void onDestroy() {
        super.onDestroy();
    }
}
