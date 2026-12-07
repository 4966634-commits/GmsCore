package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes4.dex */
public final class exr extends usa {
    public final hac b;

    public exr(hac hacVar) {
        this.b = hacVar;
    }

    @Override // com.oplus.aiunit.vision.usa
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        b31 b31Var = (b31) obj;
        Context contextB = this.b.b();
        s4t s4tVarB = t5t.b(asq.d());
        return new dcs(this.b, b31Var, (ios.b(contextB) || com.google.android.gms.common.b.f().a(contextB) >= 204500000) ? new ios(contextB, b31Var, s4tVarB) : new vts(contextB, b31Var, s4tVarB), s4tVarB);
    }
}
