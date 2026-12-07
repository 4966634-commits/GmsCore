package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.util.Log;
import com.google.android.gms.wearable.CloudSyncOptInStatus;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes3.dex */
public final class zzflb implements zzfld {
    public static final zzfkw zza = new zzfkw(null);
    private static final String zzd;
    private final ConnectionClient zzb;
    private final zzbuo zzc;

    static {
        String strZzb = zzbne.zzb("CloudSyncManager");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzflb(ConnectionClient connectionClient, zzbuo auditRecording) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        this.zzb = connectionClient;
        this.zzc = auditRecording;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzb(zzflb zzflbVar, Continuation continuation) {
        zzfkx zzfkxVar;
        Object objZzc;
        if (continuation instanceof zzfkx) {
            zzfkxVar = (zzfkx) continuation;
            int i = zzfkxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfkxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfkxVar = new zzfkx(zzflbVar, continuation);
            }
        }
        Object obj = zzfkxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfkxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<CloudSyncOptInStatus> cloudSyncOptInStatus = zzflbVar.zzb.getCloudSyncOptInStatus();
            Intrinsics.checkNotNullExpressionValue(cloudSyncOptInStatus, "getCloudSyncOptInStatus(...)");
            zzfkxVar.zzc = 1;
            objZzc = zzbiy.zzc(cloudSyncOptInStatus, zzfkxVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl == null) {
            return Boxing.boxBoolean(((CloudSyncOptInStatus) objZzc).isOptedIn());
        }
        return null;
    }

    public static /* synthetic */ Object zzd(zzflb zzflbVar, Continuation continuation) {
        String str = zzd;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Cloud sync opt in requested.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return zzflbVar.zzj(true, continuation);
    }

    public static /* synthetic */ Object zze(zzflb zzflbVar, Continuation continuation) {
        String str = zzd;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Cloud sync opt out requested.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return zzflbVar.zzj(false, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzf(zzflb zzflbVar, Continuation continuation) {
        zzfky zzfkyVar;
        Object objZzc;
        if (continuation instanceof zzfky) {
            zzfkyVar = (zzfky) continuation;
            int i = zzfkyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfkyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfkyVar = new zzfky(zzflbVar, continuation);
            }
        }
        Object obj = zzfkyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfkyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Boolean> cloudSyncSetting = zzflbVar.zzb.getCloudSyncSetting();
            Intrinsics.checkNotNullExpressionValue(cloudSyncSetting, "getCloudSyncSetting(...)");
            zzfkyVar.zzc = 1;
            objZzc = zzbiy.zzc(cloudSyncSetting, zzfkyVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        if (objZzc == null) {
            objZzc = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl == null) {
            return Boxing.boxBoolean(((Boolean) objZzc).booleanValue());
        }
        String str = zzd;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Unable to retrieve cloud sync setting status", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zzh(zzflb zzflbVar, boolean z, Continuation continuation) {
        zzfkz zzfkzVar;
        Object objZzb;
        if (continuation instanceof zzfkz) {
            zzfkzVar = (zzfkz) continuation;
            int i = zzfkzVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfkzVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzfkzVar = new zzfkz(zzflbVar, continuation);
            }
        }
        Object obj = zzfkzVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfkzVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Void> cloudSyncSetting = zzflbVar.zzb.setCloudSyncSetting(z);
            Intrinsics.checkNotNullExpressionValue(cloudSyncSetting, "setCloudSyncSetting(...)");
            zzfkzVar.zza = z;
            zzfkzVar.zzd = 1;
            objZzb = zzbiy.zzb(cloudSyncSetting, zzfkzVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = zzfkzVar.zza;
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            String str = zzd;
            if (Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 26);
                sb.append("Set cloud sync enabled to ");
                sb.append(z);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            return Boxing.boxBoolean(true);
        }
        Exception exc = (Exception) objM4798errorOrNullimpl;
        String str2 = zzd;
        if (Log.isLoggable(str2, 5)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(z).length() + 34);
            sb2.append("Failed to set cloud sync enabled: ");
            sb2.append(z);
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str2, it2.next(), exc);
            }
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (zzk(r6, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(boolean z, Continuation continuation) {
        zzfla zzflaVar;
        Object objZzb;
        if (continuation instanceof zzfla) {
            zzflaVar = (zzfla) continuation;
            int i = zzflaVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzflaVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzflaVar = new zzfla(this, continuation);
            }
        }
        Object obj = zzflaVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzflaVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Void> nkmVarOptInCloudSync = this.zzb.optInCloudSync(z);
            Intrinsics.checkNotNullExpressionValue(nkmVarOptInCloudSync, "optInCloudSync(...)");
            zzflaVar.zza = z;
            zzflaVar.zzd = 1;
            objZzb = zzbiy.zzb(nkmVarOptInCloudSync, zzflaVar);
            if (objZzb != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(true);
        }
        z = zzflaVar.zza;
        ResultKt.throwOnFailure(obj);
        objZzb = ((Result) obj).getZza();
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str = zzd;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Failed to opt in to cloud sync.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), exc);
                }
            }
            return Boxing.boxBoolean(false);
        }
        zzflaVar.zzd = 2;
    }

    private final Object zzk(boolean z, Continuation continuation) {
        Object objZzb = this.zzc.zzb(zzco.CLOUD_SYNC, z ? zzck.ADDED : zzck.REMOVED, null, continuation);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfld
    public final Object zza(Continuation continuation) {
        return zzb(this, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfld
    public final Object zzc(Continuation continuation) {
        return zzd(this, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfld
    public final Object zzg(boolean z, Continuation continuation) {
        return zzh(this, true, continuation);
    }
}
