package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.a;
import com.oplus.aiunit.vision.kx3;

/* loaded from: classes3.dex */
public final class c implements a.InterfaceC0201a {
    public final /* synthetic */ kx3 i;

    public c(kx3 kx3Var) {
        this.i = kx3Var;
    }

    @Override // com.google.android.gms.common.internal.a.InterfaceC0201a
    public final void onConnected(@Nullable Bundle bundle) {
        this.i.onConnected(bundle);
    }

    @Override // com.google.android.gms.common.internal.a.InterfaceC0201a
    public final void onConnectionSuspended(int i) {
        this.i.onConnectionSuspended(i);
    }
}
