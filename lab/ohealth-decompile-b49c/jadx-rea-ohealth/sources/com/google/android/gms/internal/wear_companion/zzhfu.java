package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzhfu extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zzhfv zzb;
    final /* synthetic */ Intent zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhfu(zzhfv zzhfvVar, Intent intent, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhfvVar;
        this.zzc = intent;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhfu(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhfu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza != 0) {
                ResultKt.throwOnFailure(obj);
                this = this;
            } else {
                ResultKt.throwOnFailure(obj);
                long j = zzhfw.zzb;
                zzhfs zzhfsVar = new zzhfs(this.zzb, this.zzc, this.zzd, null);
                this.zza = 1;
                Object objM6362withTimeoutKLykuaI = TimeoutKt.m6362withTimeoutKLykuaI(j, zzhfsVar, this);
                this = objM6362withTimeoutKLykuaI;
                if (objM6362withTimeoutKLykuaI == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Exception e) {
            zzhfw.zza.zzf(e, zzhft.zza);
            zzhfv zzhfvVar = this.zzb;
            Intent intent = this.zzc;
            zzhfvVar.zzd(intent, null);
            this.zzd.zzb(intent);
        }
        return Unit.INSTANCE;
    }
}
