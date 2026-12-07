package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzir;
import com.google.android.gms.internal.wear_companion.zzis;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzcw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzis zzb;
    final /* synthetic */ zzcx zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(zzis zzisVar, zzcx zzcxVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzisVar;
        this.zzc = zzcxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcw(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzis zzisVar = this.zzb;
            if (zzcv.zza[zzisVar.zza().ordinal()] == 1) {
                zzcxc zzcxcVar = this.zzc.zzb;
                long jZzb = zzisVar.zzb();
                this.zza = 1;
                if (zzcxcVar.zze(jZzb, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                String str = zzcy.zza;
                if (Log.isLoggable(str, 5)) {
                    zzir zzirVarZza = zzisVar.zza();
                    StringBuilder sb = new StringBuilder(String.valueOf(zzirVarZza).length() + 32);
                    sb.append("Request type ");
                    sb.append(zzirVarZza);
                    sb.append(" not yet supported.");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
