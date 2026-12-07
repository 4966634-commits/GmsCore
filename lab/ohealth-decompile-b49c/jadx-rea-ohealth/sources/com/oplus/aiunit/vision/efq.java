package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class efq extends heq {
    public final twa.a c;

    public efq(twa.a aVar, nlm nlmVar) {
        super(4, nlmVar);
        this.c = aVar;
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final /* bridge */ /* synthetic */ void c(@NonNull ybq ybqVar, boolean z) {
    }

    @Override // com.oplus.aiunit.vision.gdq
    @Nullable
    public final Feature[] f(vcq vcqVar) {
        rdq rdqVar = (rdq) vcqVar.u().get(this.c);
        if (rdqVar == null) {
            return null;
        }
        return rdqVar.a.getRequiredFeatures();
    }

    @Override // com.oplus.aiunit.vision.gdq
    public final boolean g(vcq vcqVar) {
        rdq rdqVar = (rdq) vcqVar.u().get(this.c);
        return rdqVar != null && rdqVar.a.zaa();
    }

    @Override // com.oplus.aiunit.vision.heq
    public final void h(vcq vcqVar) throws RemoteException {
        rdq rdqVar = (rdq) vcqVar.u().remove(this.c);
        if (rdqVar == null) {
            this.b.e(Boolean.FALSE);
            return;
        }
        rdqVar.b.unregisterListener(vcqVar.t(), this.b);
        rdqVar.a.clearListener();
    }
}
