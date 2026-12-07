package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gi5;

/* loaded from: classes4.dex */
public class hvg {
    public final gi5<jt7> a;

    public hvg(gi5<jt7> gi5Var) {
        this.a = gi5Var;
    }

    public static /* synthetic */ void a(ea4 ea4Var, w2f w2fVar) {
        ((jt7) w2fVar.get()).a("firebase", ea4Var);
        m2b.f().b("Registering RemoteConfig Rollouts subscriber");
    }

    public void b(r7o r7oVar) {
        if (r7oVar == null) {
            m2b.f().k("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final ea4 ea4Var = new ea4(r7oVar);
            this.a.a(new gi5.a() { // from class: com.oplus.aiunit.vision.gvg
                @Override // com.oplus.aiunit.vision.gi5.a
                public final void a(w2f w2fVar) {
                    hvg.a(ea4Var, w2fVar);
                }
            });
        }
    }
}
