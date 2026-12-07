package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzln extends zzag {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzln(zzlr zzlrVar, c cVar) {
        super(cVar);
        Objects.requireNonNull(zzlrVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p2h createFailedResult(Status status) {
        return new zzlq(status, null);
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzki) ((zzpx) bVar).getService()).zzy(new zzpi(this));
    }
}
