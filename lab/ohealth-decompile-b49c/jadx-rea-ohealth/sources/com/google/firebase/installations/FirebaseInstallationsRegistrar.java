package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.oplus.aiunit.vision.c5f;
import com.oplus.aiunit.vision.cm3;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.kta;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.r19;
import com.oplus.aiunit.vision.rz0;
import com.oplus.aiunit.vision.s19;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.vo1;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

@Keep
/* loaded from: classes4.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ ds7 a(cm3 cm3Var) {
        return new a((nr7) cm3Var.a(nr7.class), cm3Var.e(s19.class), (ExecutorService) cm3Var.g(c5f.a(rz0.class, ExecutorService.class)), FirebaseExecutors.a((Executor) cm3Var.g(c5f.a(vo1.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<tl3<?>> getComponents() {
        return Arrays.asList(tl3.e(ds7.class).h(LIBRARY_NAME).b(nj5.l(nr7.class)).b(nj5.j(s19.class)).b(nj5.k(c5f.a(rz0.class, ExecutorService.class))).b(nj5.k(c5f.a(vo1.class, Executor.class))).f(new hm3() { // from class: com.oplus.aiunit.vision.es7
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return FirebaseInstallationsRegistrar.a(cm3Var);
            }
        }).d(), r19.a(), kta.b(LIBRARY_NAME, "18.0.0"));
    }
}
