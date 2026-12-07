package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.camera.video.AudioStats;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzczj implements zzdsr {
    private static final zzczc zza = new zzczc(null);
    private static final String zzi;
    private static final String zzj;
    private static final String zzk;
    private final CoroutineDispatcher zzb;
    private final zzbkz zzc;
    private final zzbla zzd;
    private final ConnectionClient zze;
    private final com.google.android.libraries.wear.companion.setup.model.zza zzf;
    private final zzcyr zzg;
    private final zzcza zzh;

    static {
        String strZzb = zzbne.zzb("TriggerDetach");
        zzbni.zzb(strZzb);
        zzi = strZzb;
        zzj = zzaoo.zza.zza();
        zzk = zzaoo.zzb.zza();
    }

    public zzczj(CoroutineDispatcher mainDispatcher, zzbkz messageClientReceiver, zzbla messageClientSender, ConnectionClient connectionClient, com.google.android.libraries.wear.companion.setup.model.zza connectionTypeModel, zzcyr dataSyncCompletionManager, zzcza detachManager) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(connectionTypeModel, "connectionTypeModel");
        Intrinsics.checkNotNullParameter(dataSyncCompletionManager, "dataSyncCompletionManager");
        Intrinsics.checkNotNullParameter(detachManager, "detachManager");
        this.zzb = mainDispatcher;
        this.zzc = messageClientReceiver;
        this.zzd = messageClientSender;
        this.zze = connectionClient;
        this.zzf = connectionTypeModel;
        this.zzg = dataSyncCompletionManager;
        this.zzh = detachManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, Continuation continuation) {
        zzczd zzczdVar;
        if (continuation instanceof zzczd) {
            zzczdVar = (zzczd) continuation;
            int i = zzczdVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzczdVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzczdVar = new zzczd(this, continuation);
            }
        }
        zzczd zzczdVar2 = zzczdVar;
        Object obj = zzczdVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzczdVar2.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        zzcza zzczaVar = this.zzh;
        zzcze zzczeVar = new zzcze(this, str, null);
        zzczdVar2.zzc = 1;
        int i3 = zzcza.zza;
        Duration.Companion companion = Duration.INSTANCE;
        Object objZza = zzczaVar.zza(str, DurationKt.toDuration(1, DurationUnit.MINUTES), zzczeVar, zzczdVar2);
        return objZza == coroutine_suspended ? coroutine_suspended : objZza;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(String str, Continuation continuation) {
        zzczi zzcziVar;
        Object objZzc;
        ConnectionConfiguration connectionConfiguration;
        if (continuation instanceof zzczi) {
            zzcziVar = (zzczi) continuation;
            int i = zzcziVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcziVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcziVar = new zzczi(this, continuation);
            }
        }
        Object obj = zzcziVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcziVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<ConnectionConfiguration[]> configs = this.zze.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzcziVar.zze = str;
            zzcziVar.zzd = 1;
            objZzc = zzbiy.zzc(configs, zzcziVar);
            if (objZzc != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            connectionConfiguration = (ConnectionConfiguration) zzcziVar.zza;
            str = zzcziVar.zze;
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
            if (Result.m4803isSuccessimpl(objZzc)) {
                objZzc = connectionConfiguration.getAddress();
            }
            return objZzc != null ? Result.INSTANCE.createFailure(new IllegalStateException("No Bluetooth address found for ".concat(String.valueOf(str)))) : objZzc;
        }
        str = zzcziVar.zze;
        ResultKt.throwOnFailure(obj);
        objZzc = ((Result) obj).getZza();
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Failed to load ConnectionConfigurations"));
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZzc;
            int length = connectionConfigurationArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    objZzc = null;
                    break;
                }
                ConnectionConfiguration connectionConfiguration2 = connectionConfigurationArr[i3];
                if (Intrinsics.areEqual(connectionConfiguration2.getNodeId(), str)) {
                    objZzc = connectionConfiguration2;
                    break;
                }
                i3++;
            }
        }
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("No ConnectionConfig found for ".concat(String.valueOf(str))));
        }
        if (Result.m4803isSuccessimpl(objZzc)) {
            ConnectionConfiguration connectionConfiguration3 = (ConnectionConfiguration) objZzc;
            String str2 = zzi;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(connectionConfiguration3.toString().length() + 24);
                sb.append("Found ConnectionConfig[");
                sb.append(connectionConfiguration3);
                sb.append("]");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
            }
            ConnectionConfiguration connectionConfigurationBuild = ConnectionConfiguration.builder(connectionConfiguration3).setRestrictions(zzcuy.zzd(zzcuy.zza(ConnectionType.UNTETHERED, false))).build();
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(connectionConfigurationBuild).length() + 26);
                sb2.append("Updated ConnectionConfig[");
                sb2.append(connectionConfigurationBuild);
                sb2.append("]");
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            nkm<Void> nkmVarPutConfig = this.zze.putConfig(connectionConfigurationBuild);
            Intrinsics.checkNotNullExpressionValue(nkmVarPutConfig, "putConfig(...)");
            zzcziVar.zze = str;
            zzcziVar.zza = connectionConfiguration3;
            zzcziVar.zzd = 2;
            Object objZzb = zzbiy.zzb(nkmVarPutConfig, zzcziVar);
            if (objZzb != coroutine_suspended) {
                objZzc = objZzb;
                connectionConfiguration = connectionConfiguration3;
                if (Result.m4803isSuccessimpl(objZzc)) {
                }
            }
            return coroutine_suspended;
        }
        if (objZzc != null) {
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzi;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering request listener for trigger_detach_prepare at: ".concat(String.valueOf(zzj)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbkz zzbkzVar = this.zzc;
        String TRIGGER_DETACH_PREPARE = zzj;
        Intrinsics.checkNotNullExpressionValue(TRIGGER_DETACH_PREPARE, "TRIGGER_DETACH_PREPARE");
        zzbkzVar.zzc(TRIGGER_DETACH_PREPARE, new zzczg(this, this.zzb), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, Continuation continuation) {
        zzczh zzczhVar;
        Object objZza;
        String str2;
        int i;
        int i2;
        String str3 = str;
        if (continuation instanceof zzczh) {
            zzczhVar = (zzczh) continuation;
            int i3 = zzczhVar.zzc;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzczhVar.zzc = i3 - Integer.MIN_VALUE;
            } else {
                zzczhVar = new zzczh(this, continuation);
            }
        }
        zzczh zzczhVar2 = zzczhVar;
        Object obj = zzczhVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzczhVar2.zzc;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            String str4 = zzi;
            if (Log.isLoggable(str4, 4)) {
                Iterator<String> it = StringsKt.chunked("Waiting for the DataItems to sync on ".concat(String.valueOf(str3)), 4064 - str4.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str4, it.next());
                }
            }
            zzcyr zzcyrVar = this.zzg;
            zzczhVar2.zzd = str3;
            zzczhVar2.zzc = 1;
            objZza = zzcyrVar.zza(str3, zzczhVar2);
            if (objZza != coroutine_suspended) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return ((Result) obj).getZza();
            }
            str3 = zzczhVar2.zzd;
            ResultKt.throwOnFailure(obj);
            objZza = ((Result) obj).getZza();
            str2 = str3;
            i = 3;
            i2 = 4;
            if (Result.m4803isSuccessimpl(objZza)) {
                return objZza;
            }
            String str5 = zzi;
            if (Log.isLoggable(str5, i2)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 65);
                sb.append("Received acknowledgement from the watch[");
                sb.append(str2);
                sb.append("], proceeding with detach");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str5, it2.next());
                }
            }
            zzczhVar2.zzd = null;
            zzczhVar2.zzc = i;
            Object objZzi = zzi(str2, zzczhVar2);
            return objZzi == coroutine_suspended ? coroutine_suspended : objZzi;
        }
        str3 = zzczhVar2.zzd;
        ResultKt.throwOnFailure(obj);
        objZza = ((Result) obj).getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Result.Companion companion = Result.INSTANCE;
            zzcyq zzcyqVar = (zzcyq) objM4798errorOrNullimpl;
            new StringBuilder(zzcyqVar.toString().length() + 35);
            zzcyqVar.toString();
            objZza = companion.createFailure(new IllegalStateException("Awaiting for DataItem sync failed: ".concat(zzcyqVar.toString())));
        }
        if (Result.m4803isSuccessimpl(objZza)) {
            String str6 = zzi;
            if (Log.isLoggable(str6, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Successfully synced all pending DataItems, sending trigger_detach_ready message", 4064 - str6.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str6, it3.next());
                }
            }
            zzbla zzblaVar = this.zzd;
            String TRIGGER_DETACH_READY = zzk;
            Intrinsics.checkNotNullExpressionValue(TRIGGER_DETACH_READY, "TRIGGER_DETACH_READY");
            zzczhVar2.zzd = str3;
            zzczhVar2.zzc = 2;
            str2 = str3;
            i = 3;
            Object objZzb = zzciz.zzb(zzblaVar, str2, TRIGGER_DETACH_READY, null, 0, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, zzczhVar2, 124, null);
            if (objZzb != coroutine_suspended) {
                i2 = 4;
                objZza = objZzb;
            }
        }
        str2 = str3;
        i = 3;
        i2 = 4;
        if (Result.m4803isSuccessimpl(objZza)) {
        }
    }
}
