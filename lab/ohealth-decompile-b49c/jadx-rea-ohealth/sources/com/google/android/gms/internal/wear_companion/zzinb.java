package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.wearable.WifiClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzinb implements zzimx {
    public static final zzimy zza = new zzimy(null);
    private static final String zzd;
    private final WifiClient zzb;
    private final PackageManager zzc;
    private final zzdrl zze;

    static {
        String strZzb = zzbne.zzb("WifiSyncGmsController");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    public zzinb(WifiClient wifiClient, PackageManager packageManager, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(wifiClient, "wifiClient");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = wifiClient;
        this.zzc = packageManager;
        this.zze = featureFlags;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzimx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(String str, Continuation continuation) {
        zzimz zzimzVar;
        Object objZzb;
        if (continuation instanceof zzimz) {
            zzimzVar = (zzimz) continuation;
            int i = zzimzVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzimzVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzimzVar = new zzimz(this, continuation);
            }
        }
        Object obj = zzimzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzimzVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!zzcpw.zza(this.zzc, 231912000L)) {
                String str2 = zzd;
                if (Log.isLoggable(str2, 5)) {
                    Iterator<String> it = StringsKt.chunked("Cannot sync wifi network - GMS version too old.", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str2, it.next());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            nkm<Void> nkmVarSyncConnectedWifiCredential = this.zzb.syncConnectedWifiCredential(str);
            Intrinsics.checkNotNullExpressionValue(nkmVarSyncConnectedWifiCredential, "syncConnectedWifiCredential(...)");
            zzimzVar.zzc = 1;
            objZzb = zzbiy.zzb(nkmVarSyncConnectedWifiCredential, zzimzVar);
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
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str3 = zzd;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Wifi Syncing failed.", 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str3, it2.next(), exc);
                }
            }
        }
        return Result.m4803isSuccessimpl(objZzb) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzimx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, String str2, Continuation continuation) {
        zzina zzinaVar;
        Object objZzb;
        if (continuation instanceof zzina) {
            zzinaVar = (zzina) continuation;
            int i = zzinaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzinaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzinaVar = new zzina(this, continuation);
            }
        }
        Object obj = zzinaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzinaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!zzcpw.zza(this.zzc, 231912000L)) {
                String str3 = zzd;
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it = StringsKt.chunked("Cannot sync wifi network - GMS version too old.", 4064 - str3.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str3, it.next());
                    }
                }
                return SuccessOrFailure.FAILURE;
            }
            nkm<Void> nkmVarSyncWifiCredential = this.zzb.syncWifiCredential(str, str2);
            Intrinsics.checkNotNullExpressionValue(nkmVarSyncWifiCredential, "syncWifiCredential(...)");
            zzinaVar.zzc = 1;
            objZzb = zzbiy.zzb(nkmVarSyncWifiCredential, zzinaVar);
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
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str4 = zzd;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Wifi Syncing failed.", 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str4, it2.next(), exc);
                }
            }
        }
        return Result.m4803isSuccessimpl(objZzb) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
    }
}
