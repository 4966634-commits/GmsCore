package com.google.android.gms.wearable.internal;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
final class zzox extends zzor {
    private final zzcu zza;

    public zzox(ea1 ea1Var, zzcu zzcuVar) {
        super(ea1Var);
        this.zza = (zzcu) ise.l(zzcuVar);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzu(zzil zzilVar) {
        zzcn zzcnVar;
        ParcelFileDescriptor parcelFileDescriptor = zzilVar.zzb;
        if (parcelFileDescriptor != null) {
            zzcnVar = new zzcn(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
            this.zza.zzb(new zzcm(zzcnVar));
        } else {
            zzcnVar = null;
        }
        zzR(new zzci(new Status(zzilVar.zza), zzcnVar));
    }
}
