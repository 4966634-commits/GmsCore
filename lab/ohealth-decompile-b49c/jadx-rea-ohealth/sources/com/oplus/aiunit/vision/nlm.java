package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class nlm<TResult> {
    public final p3t a = new p3t();

    public nlm() {
    }

    @NonNull
    public nkm<TResult> a() {
        return this.a;
    }

    public void b(@NonNull Exception exc) {
        this.a.u(exc);
    }

    public void c(@Nullable TResult tresult) {
        this.a.s(tresult);
    }

    public boolean d(@NonNull Exception exc) {
        return this.a.v(exc);
    }

    public boolean e(@Nullable TResult tresult) {
        return this.a.t(tresult);
    }

    public final /* synthetic */ p3t f() {
        return this.a;
    }

    public nlm(@NonNull kt2 kt2Var) {
        kt2Var.b(new xws(this));
    }
}
