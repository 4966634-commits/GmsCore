package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes3.dex */
public final class hjs implements phs {

    @Nullable
    public w2f a;
    public final w2f b;
    public final vhs c;

    public hjs(Context context, vhs vhsVar) {
        this.c = vhsVar;
        v52 v52Var = v52.g;
        run.f(context);
        final fun funVarG = run.c().g(v52Var);
        if (v52Var.a().contains(hx6.b("json"))) {
            this.a = new qsa(new w2f() { // from class: com.oplus.aiunit.vision.yis
                @Override // com.oplus.aiunit.vision.w2f
                public final Object get() {
                    return funVarG.a("FIREBASE_ML_SDK", byte[].class, hx6.b("json"), new ltn() { // from class: com.oplus.aiunit.vision.ejs
                        @Override // com.oplus.aiunit.vision.ltn
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.b = new qsa(new w2f() { // from class: com.oplus.aiunit.vision.bjs
            @Override // com.oplus.aiunit.vision.w2f
            public final Object get() {
                return funVarG.a("FIREBASE_ML_SDK", byte[].class, hx6.b("proto"), new ltn() { // from class: com.oplus.aiunit.vision.vis
                    @Override // com.oplus.aiunit.vision.ltn
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    @VisibleForTesting
    public static b07 b(vhs vhsVar, lhs lhsVar) {
        return b07.g(lhsVar.a(vhsVar.a(), false));
    }

    @Override // com.oplus.aiunit.vision.phs
    public final void a(lhs lhsVar) {
        if (this.c.a() != 0) {
            ((bun) this.b.get()).a(b(this.c, lhsVar));
            return;
        }
        w2f w2fVar = this.a;
        if (w2fVar != null) {
            ((bun) w2fVar.get()).a(b(this.c, lhsVar));
        }
    }
}
