package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdbg implements zzdbi {
    private static final zzdbc zza = new zzdbc(null);
    private static final String zze;
    private final zzbla zzb;
    private final zzbjd zzc;
    private final zzbji zzd;

    static {
        String strZzb = zzbne.zzb("DevUsageMetSyncReq");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzdbg(zzbla messageClientSender, zzbjd dataClientReader, zzbji dataClientWriter) {
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        this.zzb = messageClientSender;
        this.zzc = dataClientReader;
        this.zzd = dataClientWriter;
    }

    private final SuccessOrFailure zzc(byte[] bArr, zzapr zzaprVar) throws zzjkj {
        zzapn zzapnVarZzb;
        if (bArr == null) {
            zzapm zzapmVarZzc = zzapn.zzc();
            zzapmVarZzc.zza(zzapp.RESULT_FAILURE_REASON_UNKNOWN);
            zzapnVarZzb = (zzapn) zzapmVarZzc.zzR();
        } else {
            zzapnVarZzb = zzapn.zzb(bArr);
        }
        Intrinsics.checkNotNull(zzapnVarZzb);
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            int iZza = zzaprVar.zza();
            int iZzau = zzapnVarZzb.zzau();
            zzapp zzappVarZza = zzapnVarZzb.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 24 + String.valueOf(iZzau).length() + 10 + String.valueOf(zzappVarZza).length());
            sb.append("Syncing ");
            sb.append(iZza);
            sb.append(" metrics, size: ");
            sb.append(iZzau);
            sb.append(", status: ");
            sb.append(zzappVarZza);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (zzdbd.zza[zzapnVarZzb.zza().ordinal()] == 1) {
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Device Usage Metrics Sync Success", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
            return SuccessOrFailure.SUCCESS;
        }
        if (Log.isLoggable(str, 6)) {
            int iZza2 = zzapnVarZzb.zza().zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZza2).length() + 49);
            sb2.append("Device Usage Metrics Sync Failed. Failure reason=");
            sb2.append(iZza2);
            Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str.length()).iterator();
            while (it3.hasNext()) {
                Log.e(str, it3.next());
            }
        }
        return SuccessOrFailure.FAILURE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzdbi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, zzapr zzaprVar, Continuation continuation) {
        zzdbf zzdbfVar;
        if (continuation instanceof zzdbf) {
            zzdbfVar = (zzdbf) continuation;
            int i = zzdbfVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdbfVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdbfVar = new zzdbf(this, continuation);
            }
        }
        zzdbf zzdbfVar2 = zzdbfVar;
        Object objZzd = zzdbfVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdbfVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            String str2 = zze;
            if (Log.isLoggable(str2, 4)) {
                String strName = zzaprVar.name();
                StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 27);
                sb.append("Requesting to sync ");
                sb.append(strName);
                sb.append(" metrics");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            zzapj zzapjVarZza = zzapk.zza();
            zzapjVarZza.zza(zzaprVar);
            Intrinsics.checkNotNullExpressionValue(zzapjVarZza, "setUsageDataType(...)");
            zzbla zzblaVar = this.zzb;
            String strZza = zzaqc.zzf.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = ((zzapk) zzapjVarZza.zzR()).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdbfVar2.zzd = zzaprVar;
            zzdbfVar2.zzc = 1;
            objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzdbfVar2, 8, null);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzaprVar = zzdbfVar2.zzd;
            ResultKt.throwOnFailure(objZzd);
        }
        return zzc((byte[]) objZzd, zzaprVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzdbi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzdbe zzdbeVar;
        if (continuation instanceof zzdbe) {
            zzdbeVar = (zzdbe) continuation;
            int i = zzdbeVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdbeVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdbeVar = new zzdbe(this, continuation);
            }
        }
        zzdbe zzdbeVar2 = zzdbeVar;
        Object objZzb = zzdbeVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdbeVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            String str = zze;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Enabling data type: DISK_USAGE and ON_OFF_BODY", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzapg zzapgVarZza = zzaph.zza();
            zzapgVarZza.zza(zzapr.TYPE_DISK);
            zzapgVarZza.zza(zzapr.TYPE_ON_OFF_BODY);
            zzjjo zzjjoVarZzR = zzapgVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzbji zzbjiVar = this.zzd;
            String strZza = zzaqc.zze.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = ((zzaph) zzjjoVarZzR).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzdbeVar2.zzc = 1;
            objZzb = zzbji.zzb(zzbjiVar, strZza, bArrZzah, null, false, zzdbeVar2, 12, null);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzb);
        }
        SuccessOrFailure successOrFailure = (SuccessOrFailure) objZzb;
        String str2 = zze;
        if (Log.isLoggable(str2, 4)) {
            boolean zIsSuccess = successOrFailure.isSuccess();
            StringBuilder sb = new StringBuilder(String.valueOf(zIsSuccess).length() + 33);
            sb.append("Devices Usage Metrics isEnabled: ");
            sb.append(zIsSuccess);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        return successOrFailure;
    }
}
