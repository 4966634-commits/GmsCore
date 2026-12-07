package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.steps.gmscheckin.GmsCheckInSetupStep;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzhcr extends zzbld {
    final /* synthetic */ String zza;
    final /* synthetic */ Function1 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhcr(String str, Function1 function1, CoroutineDispatcher coroutineDispatcher) {
        super(coroutineDispatcher);
        this.zza = str;
        this.zzb = function1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbld
    public final Object zzb(final String str, String str2, byte[] bArr, Continuation continuation) {
        if (!Intrinsics.areEqual(this.zza, str)) {
            final String str3 = this.zza;
            zzhcx.zzs.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhck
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
        try {
            final zzali zzaliVarZzb = zzali.zzb(bArr);
            Intrinsics.checkNotNullExpressionValue(zzaliVarZzb, "parseFrom(...)");
            zzhcx.zzs.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhco
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzalh zzalhVarZza = zzaliVarZzb.zza();
                    new StringBuilder(String.valueOf(zzalhVarZza).length() + 64);
                    Objects.toString(zzalhVarZza);
                    return "createGMsCheckinUpdateService(): GMS Checkin response received: ".concat(String.valueOf(zzalhVarZza));
                }
            });
            zzhcx.zzs.zzg(zzhcp.zza);
            int i = zzhcq.zza[zzaliVarZzb.zza().ordinal()];
            if (i == 1) {
                zzhcx.zzs.zzg(zzhcm.zza);
                this.zzb.invoke(GmsCheckInSetupStep.Status.Success.INSTANCE);
            } else if (i != 2) {
                zzhcx.zzs.zze(zzhcl.zza);
                this.zzb.invoke(GmsCheckInSetupStep.Status.Failed.INSTANCE);
            } else {
                zzhcx.zzs.zze(zzhcn.zza);
                this.zzb.invoke(GmsCheckInSetupStep.Status.Failed.INSTANCE);
            }
            zzall zzallVarZza = zzall.zza();
            Intrinsics.checkNotNullExpressionValue(zzallVarZza, "getDefaultInstance(...)");
            return zzallVarZza.zzah();
        } catch (zzjkj e) {
            zzhcx.zzs.zzf(e, zzhcj.zza);
            this.zzb.invoke(GmsCheckInSetupStep.Status.Failed.INSTANCE);
            return Result.INSTANCE.createFailure(Unit.INSTANCE);
        }
    }
}
