package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import com.oplus.aiunit.vision.c5f;
import com.oplus.aiunit.vision.cm3;
import com.oplus.aiunit.vision.cun;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.e5o;
import com.oplus.aiunit.vision.fun;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.jtl;
import com.oplus.aiunit.vision.kta;
import com.oplus.aiunit.vision.ms7;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.tl3;
import java.util.Arrays;
import java.util.List;

@Keep
/* loaded from: classes4.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(c5f c5fVar, cm3 cm3Var) {
        return new FirebaseMessaging((nr7) cm3Var.a(nr7.class), (ms7) cm3Var.a(ms7.class), cm3Var.e(e5o.class), cm3Var.e(HeartBeatInfo.class), (ds7) cm3Var.a(ds7.class), cm3Var.c(c5fVar), (jtl) cm3Var.a(jtl.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<tl3<?>> getComponents() {
        final c5f c5fVarA = c5f.a(cun.class, fun.class);
        return Arrays.asList(tl3.e(FirebaseMessaging.class).h(LIBRARY_NAME).b(nj5.l(nr7.class)).b(nj5.h(ms7.class)).b(nj5.j(e5o.class)).b(nj5.j(HeartBeatInfo.class)).b(nj5.l(ds7.class)).b(nj5.i(c5fVarA)).b(nj5.l(jtl.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.it7
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return FirebaseMessagingRegistrar.a(c5fVarA, cm3Var);
            }
        }).c().d(), kta.b(LIBRARY_NAME, "24.0.0"));
    }
}
