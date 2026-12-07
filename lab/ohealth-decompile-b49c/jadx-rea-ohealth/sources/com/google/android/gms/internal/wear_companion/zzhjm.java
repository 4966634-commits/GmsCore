package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzhjm implements FlowCollector {
    public static final /* synthetic */ int zzb = 0;
    final /* synthetic */ zzhju zza;

    public zzhjm(zzhju zzhjuVar) {
        this.zza = zzhjuVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return zza(((Number) obj).intValue(), continuation);
    }

    public final Object zza(final int i, Continuation continuation) throws Throwable {
        if (i == -9) {
            zzhjv.zza.zzi(zzhje.zza);
            zzhju zzhjuVar = this.zza;
            zzgnx zzgnxVar = zzhjuVar.zzi;
            if (zzgnxVar != null) {
                zzgnxVar.zze(zzhjuVar, zzbpm.zzZ, false);
            }
            zzhjuVar.zzu.zzb(new PhoneSwitchingSetupStep.Status.Failed(PhoneSwitchingSetupStep.Error.CANCELLED));
        } else {
            if (i == 0) {
                zzhjv.zza.zzi(zzhji.zza);
                zzhju zzhjuVar2 = this.zza;
                zzgnx zzgnxVar2 = zzhjuVar2.zzi;
                if (zzgnxVar2 != null) {
                    zzgnxVar2.zzd(zzcol.zzh);
                }
                zzhjuVar2.zzu.zzb(new PhoneSwitchingSetupStep.Status.InProgress(PhoneSwitchingSetupStep.Task.CREATE_CONNECTION_CONFIG));
                Object objZzs = zzhjuVar2.zzs(continuation);
                return objZzs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzs : Unit.INSTANCE;
            }
            if (i == -4) {
                zzhjv.zza.zzi(zzhjf.zza);
                zzhju zzhjuVar3 = this.zza;
                zzgnx zzgnxVar3 = zzhjuVar3.zzi;
                if (zzgnxVar3 != null) {
                    zzgnxVar3.zze(zzhjuVar3, zzbpm.zzY, false);
                }
                zzhjuVar3.zzu.zzb(new PhoneSwitchingSetupStep.Status.Failed(PhoneSwitchingSetupStep.Error.CONNECTION_ERROR));
            } else if (i == -3) {
                zzhjv.zza.zzi(zzhjg.zza);
                zzhju zzhjuVar4 = this.zza;
                zzgnx zzgnxVar4 = zzhjuVar4.zzi;
                if (zzgnxVar4 != null) {
                    zzgnxVar4.zze(zzhjuVar4, zzbpm.zzX, false);
                }
                zzhjuVar4.zzu.zzb(new PhoneSwitchingSetupStep.Status.Failed(PhoneSwitchingSetupStep.Error.CONNECTION_ERROR));
            } else if (i == -2) {
                zzhjv.zza.zzi(zzhjh.zza);
                zzhju zzhjuVar5 = this.zza;
                zzgnx zzgnxVar5 = zzhjuVar5.zzi;
                if (zzgnxVar5 != null) {
                    zzgnxVar5.zzd(zzcol.zzf);
                }
                zzgnx zzgnxVar6 = zzhjuVar5.zzi;
                if (zzgnxVar6 != null) {
                    zzgnxVar6.zze(zzhjuVar5, zzbpm.zzW, false);
                }
                zzhjuVar5.zzu.zzb(new PhoneSwitchingSetupStep.Status.Failed(PhoneSwitchingSetupStep.Error.ACCOUNTS_MISMATCH));
            } else if (i == 4) {
                zzhjv.zza.zzi(zzhjj.zza);
                this.zza.zzu.zzb(new PhoneSwitchingSetupStep.Status.InProgress(PhoneSwitchingSetupStep.Task.CONNECTION_ESTABLISHED));
            } else if (i != 5) {
                zzhjv.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhjl
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        int i2 = i;
                        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 35);
                        sb.append("Received unknown Connection State: ");
                        sb.append(i2);
                        return sb.toString();
                    }
                });
            } else {
                zzhjv.zza.zzi(zzhjk.zza);
                zzhju zzhjuVar6 = this.zza;
                zzgnx zzgnxVar7 = zzhjuVar6.zzi;
                if (zzgnxVar7 != null) {
                    zzgnxVar7.zzd(zzcol.zzg);
                }
                zzhjuVar6.zzu.zzb(new PhoneSwitchingSetupStep.Status.InProgress(PhoneSwitchingSetupStep.Task.ACCOUNTS_MATCHED));
            }
        }
        return Unit.INSTANCE;
    }
}
