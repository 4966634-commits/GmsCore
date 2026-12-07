package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzbkp extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzbkq zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ String zze;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbkp(zzbkq zzbkqVar, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbkqVar;
        this.zzd = str;
        this.zze = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbkp zzbkpVar = new zzbkp(this.zzc, this.zzd, this.zze, continuation);
        zzbkpVar.zzg = obj;
        return zzbkpVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbkp) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r5, r6) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        Object zza;
        final zzbko zzbkoVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope2 = (ProducerScope) this.zzg;
            zzbkq zzbkqVar = this.zzc;
            String str = this.zzd;
            String str2 = this.zze;
            zzbko zzbkoVar2 = new zzbko(producerScope2, zzbkqVar, str, str2);
            nkm nkmVarZzc = zzbkqVar.zzc(str, str2, zzbkoVar2);
            this.zzg = producerScope2;
            this.zza = zzbkoVar2;
            this.zzb = 1;
            Object objZzb = zzbiy.zzb(nkmVarZzc, this);
            if (objZzb != coroutine_suspended) {
                producerScope = producerScope2;
                zza = objZzb;
                zzbkoVar = zzbkoVar2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        zzbkoVar = (zzbko) this.zza;
        producerScope = (ProducerScope) this.zzg;
        ResultKt.throwOnFailure(obj);
        zza = ((Result) obj).getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            producerScope.close((Exception) objM4798errorOrNullimpl);
        }
        final zzbkq zzbkqVar2 = this.zzc;
        final String str3 = this.zzd;
        final String str4 = this.zze;
        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbkn
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzbkqVar2.zzf(str3, str4, zzbkoVar);
                return Unit.INSTANCE;
            }
        };
        this.zzg = null;
        this.zza = null;
        this.zzb = 2;
    }
}
