package com.google.android.gms.internal.pay;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzo extends zzq {
    final /* synthetic */ nlm zza;

    public zzo(nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.internal.pay.zzq, com.google.android.gms.internal.pay.zzf
    public final void zzh(Status status, int i) {
        if (status.isSuccess() && i == 3) {
            kmm.c(Status.RESULT_INTERNAL_ERROR, null, this.zza);
        } else if (i == 1) {
            kmm.c(status, 2, this.zza);
        } else {
            kmm.c(status, Integer.valueOf(i), this.zza);
        }
    }
}
