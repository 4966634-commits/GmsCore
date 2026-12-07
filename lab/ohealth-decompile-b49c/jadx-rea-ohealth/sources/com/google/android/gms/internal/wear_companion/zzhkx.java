package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhkx {
    public static final zzhkt zza = new zzhkt(null);
    private static final zzdbp zzc = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[RestoreStatusMessageClient]");
    private final zzbla zzb;

    public zzhkx(zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zzb = messageClientSender;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzb(zzhkx zzhkxVar, String str, final zzang value, Continuation continuation) {
        zzhkw zzhkwVar;
        Object objZzb;
        if (continuation instanceof zzhkw) {
            zzhkwVar = (zzhkw) continuation;
            int i = zzhkwVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhkwVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhkwVar = new zzhkw(zzhkxVar, continuation);
            }
        }
        zzhkw zzhkwVar2 = zzhkwVar;
        Object obj = zzhkwVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhkwVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzc.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhkv
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzhkt zzhktVar = zzhkx.zza;
                    zzang zzangVar = value;
                    StringBuilder sb = new StringBuilder(String.valueOf(zzangVar).length() + 18);
                    sb.append("Sending ");
                    sb.append(zzangVar);
                    sb.append(" to watch.");
                    return sb.toString();
                }
            });
            zzbla zzblaVar = zzhkxVar.zzb;
            String strZza = zzanb.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzand builder = zzanh.zza();
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zza(value);
            Unit unit = Unit.INSTANCE;
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            byte[] bArrZzah = ((zzanh) zzjjoVarZzR).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzhkwVar2.zzc = 1;
            objZzb = zzciz.zzb(zzblaVar, str, strZza, bArrZzah, 0, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, zzhkwVar2, 120, null);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            return SuccessOrFailure.SUCCESS;
        }
        zzc.zzd((zzcja) objM4798errorOrNullimpl, zzhku.zza);
        return SuccessOrFailure.FAILURE;
    }

    public final Object zza(String str, zzang zzangVar, Continuation continuation) {
        return zzb(this, str, zzangVar, continuation);
    }
}
