package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.SessionSubscriber;
import com.oplus.aiunit.vision.cm3;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.jt7;
import com.oplus.aiunit.vision.kta;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.tr7;
import com.oplus.aiunit.vision.v90;
import com.oplus.aiunit.vision.y94;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    static {
        FirebaseSessionsDependencies.a(SessionSubscriber.Name.CRASHLYTICS);
    }

    public final tr7 b(cm3 cm3Var) {
        return tr7.b((nr7) cm3Var.a(nr7.class), (ds7) cm3Var.a(ds7.class), cm3Var.i(y94.class), cm3Var.i(v90.class), cm3Var.i(jt7.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<tl3<?>> getComponents() {
        return Arrays.asList(tl3.e(tr7.class).h("fire-cls").b(nj5.l(nr7.class)).b(nj5.l(ds7.class)).b(nj5.a(y94.class)).b(nj5.a(v90.class)).b(nj5.a(jt7.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.da4
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return this.a.b(cm3Var);
            }
        }).e().d(), kta.b("fire-cls", "19.0.1"));
    }
}
