package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class nys implements uws {

    @Nullable
    public w2f a;
    public final w2f b;
    public final qxs c;

    public nys(Context context, qxs qxsVar) {
        this.c = qxsVar;
        v52 v52Var = v52.g;
        run.f(context);
        final fun funVarG = run.c().g(v52Var);
        if (v52Var.a().contains(hx6.b("json"))) {
            this.a = new qsa(new w2f() { // from class: com.oplus.aiunit.vision.hys
                @Override // com.oplus.aiunit.vision.w2f
                public final Object get() {
                    return funVarG.a("FIREBASE_ML_SDK", byte[].class, hx6.b("json"), new ltn() { // from class: com.oplus.aiunit.vision.lys
                        @Override // com.oplus.aiunit.vision.ltn
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.b = new qsa(new w2f() { // from class: com.oplus.aiunit.vision.jys
            @Override // com.oplus.aiunit.vision.w2f
            public final Object get() {
                return funVarG.a("FIREBASE_ML_SDK", byte[].class, hx6.b("proto"), new ltn() { // from class: com.oplus.aiunit.vision.fys
                    @Override // com.oplus.aiunit.vision.ltn
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
