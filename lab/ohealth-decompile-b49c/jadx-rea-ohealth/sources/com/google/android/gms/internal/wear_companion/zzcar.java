package com.google.android.gms.internal.wear_companion;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzcar extends zzbld {
    final /* synthetic */ zzcas zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcar(zzcas zzcasVar, CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
        this.zza = zzcasVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbld
    public final Object zzb(String str, String str2, byte[] bArr, Continuation continuation) {
        return this.zza.zzI(str, str2);
    }
}
