package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzhel extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    int zza;
    int zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ zzhep zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhel(zzhep zzhepVar, Continuation continuation) {
        super(2, continuation);
        this.zze = zzhepVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhel(this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhel) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0041 -> B:10:0x0044). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        zzhep zzhepVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzd != 0) {
            i = this.zzb;
            i2 = this.zza;
            zzhepVar = (zzhep) this.zzc;
            ResultKt.throwOnFailure(obj);
            byte[] bArr = (byte[]) obj;
            if (bArr == null) {
                zzhep.zze(zzhepVar, bArr);
                return Unit.INSTANCE;
            }
            zzhep.zzu.zzi(zzhej.zza);
            i++;
            if (i < i2) {
                zzhep.zzu.zze(zzhei.zza);
                zzhep zzhepVar2 = this.zze;
                zzhepVar2.zzm.zzb(new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.UNKNOWN));
                zzhepVar2.zzg.zze(zzhepVar2, zzbpm.zzx, false);
                return Unit.INSTANCE;
            }
            long j = zzhep.zzs;
            zzheh zzhehVar = new zzheh(zzhepVar, null);
            this.zzc = zzhepVar;
            this.zza = i2;
            this.zzb = i;
            this.zzd = 1;
            obj = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzhehVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            byte[] bArr2 = (byte[]) obj;
            if (bArr2 == null) {
            }
        } else {
            ResultKt.throwOnFailure(obj);
            final zzhep zzhepVar3 = this.zze;
            zzhep.zzu.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhek
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    DayZeroOtaSetupStep.Status currentValue = zzhepVar3.getStatus().getCurrentValue();
                    StringBuilder sb = new StringBuilder(String.valueOf(currentValue).length() + 47);
                    sb.append("Sending OTA status request. Current status is ");
                    sb.append(currentValue);
                    sb.append(".");
                    return sb.toString();
                }
            });
            i = 0;
            i2 = 2;
            zzhepVar = zzhepVar3;
            if (i < i2) {
            }
        }
    }
}
