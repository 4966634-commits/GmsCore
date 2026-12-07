package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.p2h;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzlo extends zzag {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlo(zzlr zzlrVar, c cVar) {
        super(cVar);
        Objects.requireNonNull(zzlrVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p2h createFailedResult(Status status) {
        return new zzlp(status, new ArrayList());
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzki) ((zzpx) bVar).getService()).zzz(new zzpd(this));
    }
}
