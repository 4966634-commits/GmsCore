package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzdlk implements zzfdx {
    final /* synthetic */ AtomicBoolean zza;
    final /* synthetic */ zzdlt zzb;
    final /* synthetic */ zzdlx zzc;
    final /* synthetic */ CancellableContinuation zzd;

    public zzdlk(AtomicBoolean atomicBoolean, zzdlt zzdltVar, zzdlx zzdlxVar, CancellableContinuation cancellableContinuation) {
        this.zza = atomicBoolean;
        this.zzb = zzdltVar;
        this.zzc = zzdlxVar;
        this.zzd = cancellableContinuation;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfdx
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void zza(zzfdr zzfdrVar) {
        zzdkr zzdkrVar;
        if (this.zza.get()) {
            if ((zzfdrVar != null ? zzfdrVar.zzf() : null) == zzfeo.SUCCESS) {
                zzdkrVar = zzdko.zza;
            } else {
                String strZzb = zzdgx.zzb();
                if (Log.isLoggable(strZzb, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to initialize ODSA parameters", 4064 - strZzb.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(strZzb, it.next());
                    }
                }
                zzdkrVar = zzdki.zza;
            }
            this.zzb.zzr.zza(this.zzc, zzdkrVar);
        }
        CancellableContinuation cancellableContinuation = this.zzd;
        if (cancellableContinuation.isActive()) {
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(zzfdrVar));
            return;
        }
        String strZzb2 = zzdgx.zzb();
        if (Log.isLoggable(strZzb2, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(zzfdrVar).length() + 38);
            Objects.toString(zzfdrVar);
            Iterator<String> it2 = StringsKt.chunked("Cannot resume continuation, response: ".concat(String.valueOf(zzfdrVar)), 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(strZzb2, it2.next());
            }
        }
    }
}
