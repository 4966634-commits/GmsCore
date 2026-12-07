package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzctz implements zzctu {
    private static final zzctv zza = new zzctv(null);
    private static final String[] zze = zzbni.zza(zzctd.zza(), "[Presence]");
    private final ConnectionClient zzb;
    private final PackageManager zzc;
    private final zzbmy zzd;

    public zzctz(ConnectionClient connectionClient, PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        this.zzb = connectionClient;
        this.zzc = packageManager;
        this.zzd = new zzbmy("Device Presence History", 32, false, zzctw.zza);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzf(zzbnl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String[] strArr = zze;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked(event.zzb(), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("PresenceController:");
        writer.zzb(writer.zza() + 1);
        try {
            this.zzd.zzb(writer);
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzctu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(zzbyb zzbybVar, Continuation continuation) {
        zzctx zzctxVar;
        Object objZzc;
        if (continuation instanceof zzctx) {
            zzctxVar = (zzctx) continuation;
            int i = zzctxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzctxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzctxVar = new zzctx(this, continuation);
            }
        }
        Object obj = zzctxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzctxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbmy zzbmyVar = this.zzd;
            new StringBuilder(String.valueOf(zzbybVar).length() + 18);
            Objects.toString(zzbybVar);
            zzbmz.zza(zzbmyVar, "onDeviceAppeared: ".concat(String.valueOf(zzbybVar)));
            nkm<ConnectionConfiguration[]> configs = this.zzb.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzctxVar.zzd = zzbybVar;
            zzctxVar.zzc = 1;
            objZzc = zzbiy.zzc(configs, zzctxVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbybVar = zzctxVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZzc;
            ConnectionConfiguration connectionConfiguration = null;
            if (connectionConfigurationArr != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= connectionConfigurationArr.length) {
                        break;
                    }
                    ConnectionConfiguration connectionConfiguration2 = connectionConfigurationArr[i3];
                    if (Intrinsics.areEqual(connectionConfiguration2.getAddress(), zzbybVar.zza())) {
                        connectionConfiguration = connectionConfiguration2;
                        break;
                    }
                    i3++;
                }
            }
            if (connectionConfiguration == null) {
                String[] strArr = zze;
                if (Log.isLoggable(strArr[0], 6)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(String.valueOf(zzbybVar).length() + 37);
                    Objects.toString(zzbybVar);
                    for (String str : StringsKt.chunked("CDM associated device was not found: ".concat(String.valueOf(zzbybVar)), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            String name = connectionConfiguration.getName();
            if (name == null) {
                new StringBuilder(connectionConfiguration.toString().length() + 27);
                connectionConfiguration.toString();
                throw new IllegalStateException("Name should not be null in ".concat(connectionConfiguration.toString()));
            }
            if (zzcpw.zza(this.zzc, 222412000L)) {
                String[] strArr2 = zze;
                if (Log.isLoggable(strArr2[0], 4)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(zzbybVar).length() + 54);
                    sb2.append("Updating connection retry strategy for ");
                    sb2.append(zzbybVar);
                    sb2.append(" to LOW_LATENCY");
                    for (String str3 : StringsKt.chunked(sb2.toString(), length2)) {
                        String str4 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb3.append(str4);
                        sb3.append(" ");
                        sb3.append(str3);
                        Log.i(strArr2[0], sb3.toString());
                    }
                }
                this.zzb.updateConnectionRetryStrategy(name, 1);
            } else {
                String[] strArr3 = zze;
                if (Log.isLoggable(strArr3[0], 4)) {
                    int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                    new StringBuilder(String.valueOf(zzbybVar).length() + 24);
                    Objects.toString(zzbybVar);
                    for (String str5 : StringsKt.chunked("Retrying connection for ".concat(String.valueOf(zzbybVar)), length3)) {
                        String str6 = strArr3[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb4.append(str6);
                        sb4.append(" ");
                        sb4.append(str5);
                        Log.i(strArr3[0], sb4.toString());
                    }
                }
                this.zzb.retryConnection(name, false);
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String[] strArr4 = zze;
            if (Log.isLoggable(strArr4[0], 6)) {
                for (String str7 : StringsKt.chunked("Failed to retrieve configs", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                    String str8 = strArr4[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb5.append(str8);
                    sb5.append(" ");
                    sb5.append(str7);
                    Log.e(strArr4[0], sb5.toString(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzctu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(zzbyb zzbybVar, Continuation continuation) {
        zzcty zzctyVar;
        Object objZzc;
        if (continuation instanceof zzcty) {
            zzctyVar = (zzcty) continuation;
            int i = zzctyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzctyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzctyVar = new zzcty(this, continuation);
            }
        }
        Object obj = zzctyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzctyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbmy zzbmyVar = this.zzd;
            new StringBuilder(String.valueOf(zzbybVar).length() + 21);
            Objects.toString(zzbybVar);
            zzbmz.zza(zzbmyVar, "onDeviceDisappeared: ".concat(String.valueOf(zzbybVar)));
            nkm<ConnectionConfiguration[]> configs = this.zzb.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzctyVar.zzd = zzbybVar;
            zzctyVar.zzc = 1;
            objZzc = zzbiy.zzc(configs, zzctyVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbybVar = zzctyVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZzc;
            ConnectionConfiguration connectionConfiguration = null;
            if (connectionConfigurationArr != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= connectionConfigurationArr.length) {
                        break;
                    }
                    ConnectionConfiguration connectionConfiguration2 = connectionConfigurationArr[i3];
                    if (Intrinsics.areEqual(connectionConfiguration2.getAddress(), zzbybVar.zza())) {
                        connectionConfiguration = connectionConfiguration2;
                        break;
                    }
                    i3++;
                }
            }
            if (connectionConfiguration == null) {
                String[] strArr = zze;
                if (Log.isLoggable(strArr[0], 6)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(String.valueOf(zzbybVar).length() + 37);
                    Objects.toString(zzbybVar);
                    for (String str : StringsKt.chunked("CDM associated device was not found: ".concat(String.valueOf(zzbybVar)), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            if (zzcpw.zza(this.zzc, 222412000L)) {
                String[] strArr2 = zze;
                if (Log.isLoggable(strArr2[0], 4)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(zzbybVar).length() + 46);
                    sb2.append("Updating connection retry strategy for ");
                    sb2.append(zzbybVar);
                    sb2.append(" to OFF");
                    for (String str3 : StringsKt.chunked(sb2.toString(), length2)) {
                        String str4 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb3.append(str4);
                        sb3.append(" ");
                        sb3.append(str3);
                        Log.i(strArr2[0], sb3.toString());
                    }
                }
                String name = connectionConfiguration.getName();
                if (name == null) {
                    new StringBuilder(connectionConfiguration.toString().length() + 27);
                    connectionConfiguration.toString();
                    throw new IllegalStateException("Name should not be null in ".concat(connectionConfiguration.toString()));
                }
                this.zzb.updateConnectionRetryStrategy(name, 3);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzctu
    public final void zzd(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        zzbmz.zza(this.zzd, event);
    }
}
