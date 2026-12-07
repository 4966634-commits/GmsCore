package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zziy;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzn extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzr zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzr zzrVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzn(this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzr zzrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            zzrVar = (zzr) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzr zzrVar2 = this.zzc;
            zzbib zzbibVar = zzrVar2.zzc;
            String strZza = zziy.zzd.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zza = zzrVar2;
            this.zzb = 1;
            Object objZzc = zzbibVar.zzc(strZza, true, this);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzrVar = zzrVar2;
            obj = objZzc;
        }
        zzrVar.zzb((Set) obj);
        zzr zzrVar3 = this.zzc;
        String str = zzr.zzg;
        if (Log.isLoggable(str, 4)) {
            Set setZza = zzrVar3.zza();
            new StringBuilder(String.valueOf(setZza).length() + 33);
            Objects.toString(setZza);
            Iterator<String> it = StringsKt.chunked("Refreshed supported watch nodes: ".concat(String.valueOf(setZza)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }
}
