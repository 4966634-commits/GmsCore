package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.ArraySet;
import com.google.android.gms.internal.wear_companion.zzbjb;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final class zzaf extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ ArraySet zzb;
    final /* synthetic */ zzak zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaf(ArraySet arraySet, zzak zzakVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = arraySet;
        this.zzc = zzakVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, continuation);
        zzafVar.zza = obj;
        return zzafVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String strZzd = ((zzbjb) this.zza).zzd();
        Intrinsics.checkNotNull(strZzd);
        this.zzb.add(Boxing.boxLong(Long.parseLong(this.zzc.zzt(strZzd))));
        return Unit.INSTANCE;
    }
}
