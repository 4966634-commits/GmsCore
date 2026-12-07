package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.CarrierOperationSetupStep;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzdmr extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdms zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdmr(zzdms zzdmsVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdmsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdmr(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdmr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0169, code lost:
    
        if (r15 != r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0199, code lost:
    
        if (r15 == r0) goto L83;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzdmr zzdmrVar;
        zzdkr zzdkrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzdms zzdmsVar = this.zzb;
            zzdmsVar.zzl.zzb(CarrierOperationSetupStep.Status.NOT_STARTED);
            zzdnn zzdnnVar = zzdmsVar.zzf;
            this.zza = 1;
            if (zzdnnVar.zza(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        if (i != 1) {
            zzdmrVar = this;
            zzdkrVar = i != 2 ? (zzdkr) obj : (zzdkr) obj;
        }
        if (zzdkrVar instanceof zzdko) {
            zzdmrVar.zzb.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzm.zza);
        } else if (zzdkrVar instanceof zzdkp) {
            zzdmrVar.zzb.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzn.zza);
        } else if (zzdkrVar instanceof zzdkn) {
            zzdms zzdmsVar2 = zzdmrVar.zzb;
            zzdmsVar2.zze.zzg(((zzdkn) zzdkrVar).zza());
            zzdmsVar2.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh.zza);
        } else if (zzdkrVar instanceof zzdkq) {
            zzdms zzdmsVar3 = zzdmrVar.zzb;
            zzdmsVar3.zze.zzg(((zzdkq) zzdkrVar).zza());
            zzdmsVar3.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh.zza);
        } else if (zzdkrVar instanceof zzdkk) {
            zzdkk zzdkkVar = (zzdkk) zzdkrVar;
            if (zzdkkVar.zza() == null) {
                zzdmrVar.zzb.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzi.zza);
            } else {
                zzdms zzdmsVar4 = zzdmrVar.zzb;
                zzdmsVar4.zze.zzg(zzdkkVar.zza());
                zzdmsVar4.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh.zza);
            }
        } else if (zzdkrVar instanceof zzdkc) {
            zzdkc zzdkcVar = (zzdkc) zzdkrVar;
            if (zzdkcVar.zza() == null) {
                zzdmrVar.zzb.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zze.zza);
            } else {
                zzdms zzdmsVar5 = zzdmrVar.zzb;
                zzdmsVar5.zze.zzg(zzdkcVar.zza());
                zzdmsVar5.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh.zza);
            }
        } else if (zzdkrVar instanceof zzdkm) {
            zzdmrVar.zzb.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzk.zza);
        } else if (zzdkrVar instanceof zzdkj) {
            zzdmrVar.zzb.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzg.zza);
        } else if (zzdkrVar instanceof zzdkd) {
            zzdmrVar.zzb.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzf.zza);
        } else if (zzdkrVar instanceof zzdki) {
            zzdmrVar.zzb.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzl.zza);
        }
        zzdmrVar.zzb.zzl.zzb(CarrierOperationSetupStep.Status.FINISHED);
        return Unit.INSTANCE;
        zzdms zzdmsVar6 = this.zzb;
        if (!zzdmsVar6.zzf.zzc()) {
            String[] strArr = zzdms.zzp;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Odsa operation is locked!", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzdmsVar6.zze.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzl.zza);
            zzdmrVar = this;
            zzdmrVar.zzb.zzl.zzb(CarrierOperationSetupStep.Status.FINISHED);
            return Unit.INSTANCE;
        }
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzd zzdVarZzb = zzdmsVar6.zze.zzb();
        String[] strArr2 = zzdms.zzp;
        String str4 = strArr2[0];
        if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            new StringBuilder(String.valueOf(zzdVarZzb).length() + 28);
            Objects.toString(zzdVarZzb);
            for (String str5 : StringsKt.chunked("Starting carrier operation: ".concat(String.valueOf(zzdVarZzb)), length)) {
                String str6 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb2.append(str6);
                sb2.append(" ");
                sb2.append(str5);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        if (zzdVarZzb instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzc) {
            zzdks zzdksVar = zzdmsVar6.zzd;
            String str7 = zzdmsVar6.zzc;
            Channel channelZza = zzdmsVar6.zzq.zza();
            String strZzd = zzdmsVar6.zze.zzd();
            zzdly zzdlyVarZzd = zzdmsVar6.zzf.zzd();
            this.zza = 2;
            obj = zzdksVar.zzf(str7, channelZza, strZzd, zzdlyVarZzd, this);
            zzdmrVar = this;
        } else {
            zzdmrVar = this;
            if (!(zzdVarZzb instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzb)) {
                throw new IllegalStateException("Download profile operation not expected");
            }
            zzdks zzdksVar2 = zzdmsVar6.zzd;
            String str8 = zzdmsVar6.zzc;
            String strZza = ((com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzb) zzdVarZzb).zza();
            String strZzd2 = zzdmsVar6.zze.zzd();
            zzdly zzdlyVarZzd2 = zzdmsVar6.zzf.zzd();
            zzdmrVar.zza = 3;
            obj = zzdksVar2.zzg(str8, strZza, strZzd2, zzdlyVarZzd2, zzdmrVar);
        }
        return coroutine_suspended;
    }
}
