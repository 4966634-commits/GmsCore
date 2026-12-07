package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class meq implements cfq {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ LayoutInflater b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ ii5 e;

    public meq(ii5 ii5Var, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.a = frameLayout;
        this.b = layoutInflater;
        this.c = viewGroup;
        this.d = bundle;
        Objects.requireNonNull(ii5Var);
        this.e = ii5Var;
    }

    @Override // com.oplus.aiunit.vision.cfq
    public final void a(uta utaVar) {
        FrameLayout frameLayout = this.a;
        frameLayout.removeAllViews();
        frameLayout.addView(this.e.o().b(this.b, this.c, this.d));
    }

    @Override // com.oplus.aiunit.vision.cfq
    public final int zaa() {
        return 2;
    }
}
