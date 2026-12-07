package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class weq extends heq {
    public final rdq c;

    public weq(rdq rdqVar, nlm nlmVar) {
        super(3, nlmVar);
        this.c = rdqVar;
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final /* bridge */ /* synthetic */ void c(@NonNull ybq ybqVar, boolean z) {
    }

    @Override // com.oplus.aiunit.vision.gdq
    @Nullable
    public final Feature[] f(vcq vcqVar) {
        return this.c.a.getRequiredFeatures();
    }

    @Override // com.oplus.aiunit.vision.gdq
    public final boolean g(vcq vcqVar) {
        return this.c.a.zaa();
    }

    @Override // com.oplus.aiunit.vision.heq
    public final void h(vcq vcqVar) throws RemoteException {
        rdq rdqVar = this.c;
        lrg lrgVar = rdqVar.a;
        lrgVar.registerListener(vcqVar.t(), this.b);
        twa.a listenerKey = lrgVar.getListenerKey();
        if (listenerKey != null) {
            vcqVar.u().put(listenerKey, rdqVar);
        }
    }
}
