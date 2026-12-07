package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.jtl;
import com.oplus.aiunit.vision.kta;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.v90;
import java.util.Arrays;
import java.util.List;

@Keep
/* loaded from: classes4.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<tl3<?>> getComponents() {
        return Arrays.asList(tl3.e(v90.class).b(nj5.l(nr7.class)).b(nj5.l(Context.class)).b(nj5.l(jtl.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.qyq
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return w90.d((nr7) cm3Var.a(nr7.class), (Context) cm3Var.a(Context.class), (jtl) cm3Var.a(jtl.class));
            }
        }).e().d(), kta.b("fire-analytics", "22.0.1"));
    }
}
