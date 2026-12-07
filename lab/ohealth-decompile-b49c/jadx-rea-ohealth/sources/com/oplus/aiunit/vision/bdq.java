package com.oplus.aiunit.vision;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;

/* loaded from: classes3.dex */
public final class bdq extends ccq {
    public final com.google.android.gms.common.api.b c;

    public bdq(com.google.android.gms.common.api.b bVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.c = bVar;
    }

    @Override // com.google.android.gms.common.api.c
    public final <A extends a.b, R extends p2h, T extends com.google.android.gms.common.api.internal.a<R, A>> T a(@NonNull T t) {
        return (T) this.c.doRead((com.google.android.gms.common.api.b) t);
    }

    @Override // com.google.android.gms.common.api.c
    public final <A extends a.b, T extends com.google.android.gms.common.api.internal.a<? extends p2h, A>> T b(@NonNull T t) {
        return (T) this.c.doWrite((com.google.android.gms.common.api.b) t);
    }

    @Override // com.google.android.gms.common.api.c
    public final Looper d() {
        return this.c.getLooper();
    }

    @Override // com.google.android.gms.common.api.c
    public final void h(ceq ceqVar) {
    }

    @Override // com.google.android.gms.common.api.c
    public final void i(ceq ceqVar) {
    }
}
