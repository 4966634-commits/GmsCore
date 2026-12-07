package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes3.dex */
public final class a5t implements i4t {

    @Nullable
    public w2f a;
    public final w2f b;
    public final k4t c;

    public a5t(Context context, k4t k4tVar) {
        this.c = k4tVar;
        v52 v52Var = v52.g;
        run.f(context);
        final fun funVarG = run.c().g(v52Var);
        if (v52Var.a().contains(hx6.b("json"))) {
            this.a = new qsa(new w2f() { // from class: com.oplus.aiunit.vision.x4t
                @Override // com.oplus.aiunit.vision.w2f
                public final Object get() {
                    return funVarG.a("FIREBASE_ML_SDK", byte[].class, hx6.b("json"), new ltn() { // from class: com.oplus.aiunit.vision.z4t
                        @Override // com.oplus.aiunit.vision.ltn
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.b = new qsa(new w2f() { // from class: com.oplus.aiunit.vision.y4t
            @Override // com.oplus.aiunit.vision.w2f
            public final Object get() {
                return funVarG.a("FIREBASE_ML_SDK", byte[].class, hx6.b("proto"), new ltn() { // from class: com.oplus.aiunit.vision.w4t
                    @Override // com.oplus.aiunit.vision.ltn
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    @VisibleForTesting
    public static b07 b(k4t k4tVar, h4t h4tVar) {
        int iA = k4tVar.a();
        return h4tVar.zza() != 0 ? b07.e(h4tVar.a(iA, false)) : b07.g(h4tVar.a(iA, false));
    }

    @Override // com.oplus.aiunit.vision.i4t
    public final void a(h4t h4tVar) {
        if (this.c.a() != 0) {
            ((bun) this.b.get()).a(b(this.c, h4tVar));
            return;
        }
        w2f w2fVar = this.a;
        if (w2fVar != null) {
            ((bun) w2fVar.get()).a(b(this.c, h4tVar));
        }
    }
}
