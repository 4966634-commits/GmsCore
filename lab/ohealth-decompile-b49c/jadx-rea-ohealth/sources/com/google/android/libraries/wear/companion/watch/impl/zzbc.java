package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.gms.internal.wear_companion.zzbgz;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.internal.wear_companion.zzbyy;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.watch.RePairResult;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.common.base.Optional;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzbc extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ Watch zza;
    final /* synthetic */ zzbr zzb;
    final /* synthetic */ zzbpe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbc(Watch watch, zzbr zzbrVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zza = watch;
        this.zzb = zzbrVar;
        this.zzc = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbc(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.google.android.libraries.wear.companion.watch.RePairResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, com.google.android.libraries.wear.companion.watch.RePairResult, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Watch watch = this.zza;
        if (watch.isEmulator()) {
            this.zzb.zzO.zze(zzbb.zza);
            ?? rePairResult = new RePairResult(false);
            objectRef.element = rePairResult;
            this.zzc.zzb(rePairResult);
            return Unit.INSTANCE;
        }
        Optional<String> macAddress = watch.getMacAddress();
        if (!macAddress.isPresent()) {
            this.zzb.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzay
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    Watch watch2 = watch;
                    StringBuilder sb = new StringBuilder(String.valueOf(watch2).length() + 57);
                    sb.append("Cannot RePair watch ");
                    sb.append(watch2);
                    sb.append(" as it is missing a bluetooth address");
                    return sb.toString();
                }
            });
            ?? rePairResult2 = new RePairResult(false);
            objectRef.element = rePairResult2;
            this.zzc.zzb(rePairResult2);
            return Unit.INSTANCE;
        }
        final zzbr zzbrVar = this.zzb;
        zzbgz zzbgzVarZze = zzbgz.zze(zzbrVar.zzy.getRemoteDevice(macAddress.get()));
        zzbrVar.zzO.zzg(zzav.zza);
        zzbrVar.zzD.zzb();
        zzbyy zzbyyVar = zzbrVar.zzE;
        Intrinsics.checkNotNull(zzbgzVarZze);
        zzbyyVar.zzb(zzbgzVarZze);
        zzbrVar.zzO.zzg(zzaw.zza);
        ValueStream valueStreamZza = zzbrVar.zzD.zza(zzbgzVarZze, zzbr.zzU);
        final zzbpe zzbpeVar = this.zzc;
        valueStreamZza.subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzax
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                T rePairResult3;
                final SuccessOrFailure successOrFailure = (SuccessOrFailure) obj2;
                boolean zIsSuccess = successOrFailure.isSuccess();
                zzbr zzbrVar2 = zzbrVar;
                if (zIsSuccess) {
                    zzbrVar2.zzO.zzg(zzba.zza);
                    rePairResult3 = new RePairResult(true);
                } else {
                    zzbrVar2.zzO.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.watch.impl.zzaz
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            SuccessOrFailure successOrFailure2 = successOrFailure;
                            new StringBuilder(String.valueOf(successOrFailure2).length() + 33);
                            Objects.toString(successOrFailure2);
                            return "Bond NOT re-paired successfully: ".concat(String.valueOf(successOrFailure2));
                        }
                    });
                    rePairResult3 = new RePairResult(false);
                }
                zzbpe zzbpeVar2 = zzbpeVar;
                objectRef.element = rePairResult3;
                zzbpeVar2.zzb(rePairResult3);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }
}
