package com.google.android.gms.wearable.internal;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
final class zzoy extends zzor {
    private final zzcu zza;

    public zzoy(ea1 ea1Var, zzcu zzcuVar) {
        super(ea1Var);
        this.zza = (zzcu) ise.l(zzcuVar);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzv(zzin zzinVar) {
        zzcp zzcpVar;
        ParcelFileDescriptor parcelFileDescriptor = zzinVar.zzb;
        if (parcelFileDescriptor != null) {
            zzcpVar = new zzcp(new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor));
            this.zza.zzb(new zzco(zzcpVar));
        } else {
            zzcpVar = null;
        }
        zzR(new zzcj(new Status(zzinVar.zza), zzcpVar));
    }
}
