package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.common.api.a;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class tdq extends x1o {
    public final /* synthetic */ prg.a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdq(prg.a aVar, twa.a aVar2) {
        super(aVar2);
        Objects.requireNonNull(aVar);
        this.a = aVar;
    }

    @Override // com.oplus.aiunit.vision.x1o
    public final void unregisterListener(a.b bVar, nlm<Boolean> nlmVar) throws RemoteException {
        this.a.i().accept(bVar, nlmVar);
    }
}
