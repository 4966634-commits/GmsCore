package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.a;
import com.oplus.aiunit.vision.okm;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class aeq extends okm {
    public final /* synthetic */ okm.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aeq(okm.a aVar, Feature[] featureArr, boolean z, int i) {
        super(featureArr, z, i);
        Objects.requireNonNull(aVar);
        this.d = aVar;
    }

    @Override // com.oplus.aiunit.vision.okm
    public final void b(a.b bVar, nlm nlmVar) throws RemoteException {
        this.d.f().accept(bVar, nlmVar);
    }
}
