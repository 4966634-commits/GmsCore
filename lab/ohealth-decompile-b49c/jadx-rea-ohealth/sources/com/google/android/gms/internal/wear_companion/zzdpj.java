package com.google.android.gms.internal.wear_companion;

import android.hardware.Camera;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzdpj extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zzdpn zzb;
    final /* synthetic */ Ref.LongRef zzc;
    final /* synthetic */ Ref.BooleanRef zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdpj(zzdpn zzdpnVar, Ref.LongRef longRef, Ref.BooleanRef booleanRef, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdpnVar;
        this.zzc = longRef;
        this.zzd = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdpj zzdpjVar = new zzdpj(this.zzb, this.zzc, this.zzd, continuation);
        zzdpjVar.zzf = obj;
        return zzdpjVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdpj) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzf;
            Ref.LongRef longRef = this.zzc;
            Ref.BooleanRef booleanRef = this.zzd;
            zzdpn zzdpnVar = this.zzb;
            zzdpi zzdpiVar = new zzdpi(longRef, booleanRef, zzdpnVar, producerScope);
            synchronized (zzdpnVar.zzf) {
                Camera cameraZzf = zzdpnVar.zzf();
                if (cameraZzf != null) {
                    cameraZzf.setPreviewCallback(zzdpiVar);
                    Unit unit = Unit.INSTANCE;
                }
            }
            final zzdpn zzdpnVar2 = this.zzb;
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzdph
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzdpn zzdpnVar3 = zzdpnVar2;
                    synchronized (zzdpnVar3.zzf) {
                        Camera cameraZzf2 = zzdpnVar3.zzf();
                        if (cameraZzf2 != null) {
                            cameraZzf2.setPreviewCallback(null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.zza = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
