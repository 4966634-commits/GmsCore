package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.oplus.aiunit.vision.c5f;
import com.oplus.aiunit.vision.cm3;
import com.oplus.aiunit.vision.cun;
import com.oplus.aiunit.vision.fun;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.kta;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.run;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.v52;
import com.oplus.aiunit.vision.zsa;
import java.util.Arrays;
import java.util.List;

@Keep
/* loaded from: classes4.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ fun a(cm3 cm3Var) {
        run.f((Context) cm3Var.a(Context.class));
        return run.c().g(v52.g);
    }

    public static /* synthetic */ fun b(cm3 cm3Var) {
        run.f((Context) cm3Var.a(Context.class));
        return run.c().g(v52.h);
    }

    public static /* synthetic */ fun c(cm3 cm3Var) {
        run.f((Context) cm3Var.a(Context.class));
        return run.c().g(v52.h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<tl3<?>> getComponents() {
        return Arrays.asList(tl3.e(fun.class).h(LIBRARY_NAME).b(nj5.l(Context.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.oun
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return TransportRegistrar.c(cm3Var);
            }
        }).d(), tl3.c(c5f.a(zsa.class, fun.class)).b(nj5.l(Context.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.pun
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return TransportRegistrar.b(cm3Var);
            }
        }).d(), tl3.c(c5f.a(cun.class, fun.class)).b(nj5.l(Context.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.qun
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return TransportRegistrar.a(cm3Var);
            }
        }).d(), kta.b(LIBRARY_NAME, "18.2.0"));
    }
}
