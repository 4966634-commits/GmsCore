package com.google.android.gms.internal.pay;

import android.app.PendingIntent;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.hrs;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzn extends zzq {
    final /* synthetic */ nlm zza;

    public zzn(hrs hrsVar, nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.google.android.gms.internal.pay.zzq, com.google.android.gms.internal.pay.zzf
    public final void zzo(Status status, @Nullable PendingIntent pendingIntent) {
        kmm.c(status, pendingIntent, this.zza);
    }
}
