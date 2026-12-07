package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzhef extends zzbld {
    final /* synthetic */ String zza;
    final /* synthetic */ zzhep zzb;
    final /* synthetic */ Function1 zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhef(String str, zzhep zzhepVar, Function1 function1, CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
        this.zza = str;
        this.zzb = zzhepVar;
        this.zzc = function1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbld
    public final Object zzb(final String str, String str2, byte[] bArr, Continuation continuation) {
        Object updateInProgress;
        final String str3 = this.zza;
        if (!Intrinsics.areEqual(str3, str)) {
            zzhep.zzu.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzheb
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    String str4 = str;
                    int length = String.valueOf(str4).length();
                    String str5 = str3;
                    StringBuilder sb = new StringBuilder(length + 42 + String.valueOf(str5).length());
                    sb.append("Received update from a different node ");
                    sb.append(str4);
                    sb.append(" != ");
                    sb.append(str5);
                    return sb.toString();
                }
            });
            return Result.INSTANCE.createFailure(Unit.INSTANCE);
        }
        zzhep.zzu.zzi(zzhea.zza);
        try {
            final zzamu zzamuVarZzb = zzamu.zzb(bArr);
            Intrinsics.checkNotNullExpressionValue(zzamuVarZzb, "parseFrom(...)");
            zzhep.zzu.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhec
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int iZze = zzamuVarZzb.zza().zze();
                    StringBuilder sb = new StringBuilder(zzamg.zza(iZze).length() + 28);
                    sb.append("Received OTA status update ");
                    sb.append((Object) zzamg.zza(iZze));
                    sb.append(".");
                    return sb.toString();
                }
            });
            int iZze = zzamuVarZzb.zza().zze();
            int[] iArr = zzhee.zza;
            int i = iZze - 1;
            if (iZze == 0) {
                throw null;
            }
            switch (iArr[i]) {
                case 1:
                    updateInProgress = DayZeroOtaSetupStep.Status.VerifyingUpdate.INSTANCE;
                    break;
                case 2:
                    updateInProgress = DayZeroOtaSetupStep.Status.NoUpdateAvailable.INSTANCE;
                    break;
                case 3:
                    String strZza = zzamuVarZzb.zza().zza().zza();
                    Intrinsics.checkNotNullExpressionValue(strZza, "getTargetBuildNumber(...)");
                    updateInProgress = new DayZeroOtaSetupStep.Status.UpdateInProgress(strZza);
                    break;
                case 4:
                    updateInProgress = DayZeroOtaSetupStep.Status.WaitingInstall.INSTANCE;
                    break;
                case 5:
                    updateInProgress = DayZeroOtaSetupStep.Status.WaitingReboot.INSTANCE;
                    break;
                case 6:
                    updateInProgress = DayZeroOtaSetupStep.Status.Success.INSTANCE;
                    break;
                case 7:
                    if (!zzamuVarZzb.zza().zzb().zza()) {
                        zzhep zzhepVar = this.zzb;
                        zzhepVar.zzg.zze(zzhepVar, zzbpm.zzU, true);
                        updateInProgress = new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.RECOVERABLE);
                        break;
                    } else {
                        zzhep zzhepVar2 = this.zzb;
                        zzhepVar2.zzg.zze(zzhepVar2, zzbpm.zzV, true);
                        updateInProgress = new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.UNRECOVERABLE);
                        break;
                    }
                default:
                    zzhep zzhepVar3 = this.zzb;
                    zzhepVar3.zzg.zze(zzhepVar3, zzbpm.zzx, false);
                    updateInProgress = new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.UNKNOWN);
                    break;
            }
            this.zzc.invoke(updateInProgress);
            zzamr zzamrVarZza = zzamr.zza();
            Intrinsics.checkNotNullExpressionValue(zzamrVarZza, "getDefaultInstance(...)");
            return zzamrVarZza.zzah();
        } catch (zzjkj e) {
            zzhep.zzu.zzd(e, zzhed.zza);
            this.zzc.invoke(new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.UNKNOWN));
            return Result.INSTANCE.createFailure(Unit.INSTANCE);
        }
    }
}
