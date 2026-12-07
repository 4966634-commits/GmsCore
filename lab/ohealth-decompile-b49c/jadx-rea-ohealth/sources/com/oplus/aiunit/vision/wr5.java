package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;

/* loaded from: classes2.dex */
public interface wr5 {
    List<BTDevice> a();

    boolean b(MessageEvent messageEvent);

    List<String> c();

    void d(t1 t1Var);

    void e(ykd ykdVar);

    void f(@NonNull f22 f22Var);

    void g(f22 f22Var);

    void h(String str, String str2, String str3);

    String i(String str);

    void init(Context context);

    void j(ykd ykdVar);
}
