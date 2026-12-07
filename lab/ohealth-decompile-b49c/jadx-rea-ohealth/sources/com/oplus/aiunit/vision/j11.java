package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;

/* loaded from: classes8.dex */
public interface j11 {
    List<BTDevice> a();

    boolean b(MessageEvent messageEvent);

    void c(int i, agd agdVar);

    boolean cancelFile(String str);

    gt2 d(MessageEvent messageEvent, jjc jjcVar);

    String f(String str, String str2, int i, c0i c0iVar);

    boolean g(boolean z);

    boolean h(MessageEvent messageEvent);

    void i(int i, agd agdVar);

    String j();

    void k(String str);

    void l(lz0 lz0Var);

    List<String> m(Context context);
}
