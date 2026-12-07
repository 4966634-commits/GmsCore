package com.oplus.aiunit.vision;

import com.google.android.gms.common.internal.a;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class ucq implements a.e {
    public final /* synthetic */ vcq a;

    public ucq(vcq vcqVar) {
        Objects.requireNonNull(vcqVar);
        this.a = vcqVar;
    }

    @Override // com.google.android.gms.common.internal.a.e
    public final void a() {
        this.a.u.g().post(new tcq(this));
    }
}
