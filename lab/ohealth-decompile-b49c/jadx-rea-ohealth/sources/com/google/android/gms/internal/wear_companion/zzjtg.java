package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public abstract class zzjtg implements zzjti {
    @Override // com.google.android.gms.internal.wear_companion.zzjti
    public final void zzd(zzjth zzjthVar) {
        zzjwz.zzc(this, zzjthVar);
        try {
            zze(zzjthVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            zzjtp.zza(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void zze(zzjth zzjthVar);
}
