package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.oplus.aiunit.vision.prg;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class sdq extends lrg {
    public final /* synthetic */ prg.a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdq(prg.a aVar, twa twaVar, Feature[] featureArr, boolean z, int i) {
        super(twaVar, featureArr, z, i);
        Objects.requireNonNull(aVar);
        this.a = aVar;
    }

    @Override // com.oplus.aiunit.vision.lrg
    public final void registerListener(a.b bVar, nlm<Void> nlmVar) throws RemoteException {
        this.a.h().accept(bVar, nlmVar);
    }
}
