package com.google.android.gms.internal.smartdevice;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.oplus.aiunit.vision.tfd;

/* loaded from: classes3.dex */
final class zzz implements tfd {
    final /* synthetic */ zzad zza;

    public zzz(zzad zzadVar) {
        this.zza = zzadVar;
    }

    @Override // com.oplus.aiunit.vision.tfd
    public final void onFailure(@NonNull Exception exc) {
        if ((exc instanceof ApiException) && ((ApiException) exc).getStatusCode() == 10561) {
            return;
        }
        this.zza.zze("source_direct_transfer");
    }
}
