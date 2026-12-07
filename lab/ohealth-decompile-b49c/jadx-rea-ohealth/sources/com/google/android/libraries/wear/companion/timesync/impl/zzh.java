package com.google.android.libraries.wear.companion.timesync.impl;

import com.google.android.gms.internal.wear_companion.zzhwh;
import com.google.android.gms.wearable.Node;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzh extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzi zzb;
    final /* synthetic */ Node zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(zzi zziVar, Node node, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziVar;
        this.zzc = node;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzh(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x003e, code lost:
    
        if (r5.zze(r1, r4) == r0) goto L13;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zzi zziVar = this.zzb;
        Node node = this.zzc;
        zzhwh zzhwhVar = zziVar.zza;
        String id = node.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        this.zza = 1;
        if (zzhwhVar.zzd(id, this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzi zziVar2 = this.zzb;
        Node node2 = this.zzc;
        zzhwh zzhwhVar2 = zziVar2.zza;
        String id2 = node2.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        this.zza = 2;
    }
}
