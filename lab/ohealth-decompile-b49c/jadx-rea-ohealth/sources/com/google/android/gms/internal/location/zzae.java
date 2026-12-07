package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.oplus.aiunit.vision.klq;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzae extends IStatusCallback.Stub {
    final /* synthetic */ nlm zza;

    public zzae(klq klqVar, nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) {
        kmm.a(status, this.zza);
    }
}
