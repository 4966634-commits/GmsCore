package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzgdr extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbib zzd;
    final /* synthetic */ String zze;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgdr(zzbib zzbibVar, String str, boolean z, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzbibVar;
        this.zze = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzgdr zzgdrVar = new zzgdr(this.zzd, this.zze, true, continuation);
        zzgdrVar.zzg = obj;
        return zzgdrVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgdr) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007f, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r4, r11) != r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgdq zzgdqVar;
        ProducerScope producerScope;
        ProducerScope producerScope2;
        final zzgdq zzgdqVar2;
        ProducerScope producerScope3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope4 = (ProducerScope) this.zzg;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            zzbib zzbibVar = this.zzd;
            String str = this.zze;
            zzgdq zzgdqVar3 = new zzgdq(objectRef, producerScope4, true, zzbibVar, str);
            this.zzg = producerScope4;
            this.zza = zzgdqVar3;
            this.zzb = producerScope4;
            this.zzc = 1;
            obj = zzbibVar.zzc(str, true, this);
            if (obj != coroutine_suspended) {
                zzgdqVar = zzgdqVar3;
                producerScope = producerScope4;
                producerScope2 = producerScope;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            producerScope = (ProducerScope) this.zzb;
            zzgdqVar = (zzgdq) this.zza;
            producerScope2 = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zzgdqVar2 = (zzgdq) this.zza;
            producerScope3 = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
            final zzbib zzbibVar2 = this.zzd;
            zzbibVar2.zze(this.zze, zzgdqVar2);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgdo
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbibVar2.zzf(zzgdqVar2);
                    return Unit.INSTANCE;
                }
            };
            this.zzg = null;
            this.zza = null;
            this.zzc = 3;
        }
        this.zzg = producerScope2;
        this.zza = zzgdqVar;
        this.zzb = null;
        this.zzc = 2;
        if (producerScope.send(obj, this) != coroutine_suspended) {
            zzgdqVar2 = zzgdqVar;
            producerScope3 = producerScope2;
            final zzbib zzbibVar22 = this.zzd;
            zzbibVar22.zze(this.zze, zzgdqVar2);
            Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgdo
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbibVar22.zzf(zzgdqVar2);
                    return Unit.INSTANCE;
                }
            };
            this.zzg = null;
            this.zza = null;
            this.zzc = 3;
        }
        return coroutine_suspended;
    }
}
