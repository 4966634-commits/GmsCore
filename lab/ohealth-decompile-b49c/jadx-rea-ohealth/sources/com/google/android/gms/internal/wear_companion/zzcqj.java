package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzcqj implements zzcpx {
    private final ConnectionClient zza;

    public zzcqj(ConnectionClient connectionClient) {
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        this.zza = connectionClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzcqd zzcqdVar;
        Object objZzc;
        if (continuation instanceof zzcqd) {
            zzcqdVar = (zzcqd) continuation;
            int i = zzcqdVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcqdVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcqdVar = new zzcqd(this, continuation);
            }
        }
        Object obj = zzcqdVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcqdVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<ConnectionConfiguration[]> configs = this.zza.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzcqdVar.zzc = 1;
            objZzc = zzbiy.zzc(configs, zzcqdVar);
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
        return objZzc == null ? Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required.")) : objZzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, Continuation continuation) {
        zzcqg zzcqgVar;
        if (continuation instanceof zzcqg) {
            zzcqgVar = (zzcqg) continuation;
            int i = zzcqgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcqgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcqgVar = new zzcqg(this, continuation);
            }
        }
        Object obj = zzcqgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcqgVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        nkm<Void> nkmVarRemoveConfig = this.zza.removeConfig(str);
        Intrinsics.checkNotNullExpressionValue(nkmVarRemoveConfig, "removeConfig(...)");
        zzcqgVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarRemoveConfig, zzcqgVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(ConnectionConfiguration connectionConfiguration, Continuation continuation) {
        zzcqf zzcqfVar;
        if (continuation instanceof zzcqf) {
            zzcqfVar = (zzcqf) continuation;
            int i = zzcqfVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcqfVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcqfVar = new zzcqf(this, continuation);
            }
        }
        Object obj = zzcqfVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcqfVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        nkm<Void> nkmVarPutConfig = this.zza.putConfig(connectionConfiguration);
        Intrinsics.checkNotNullExpressionValue(nkmVarPutConfig, "putConfig(...)");
        zzcqfVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarPutConfig, zzcqfVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(ConnectionConfiguration connectionConfiguration, Continuation continuation) {
        zzcqi zzcqiVar;
        if (continuation instanceof zzcqi) {
            zzcqiVar = (zzcqi) continuation;
            int i = zzcqiVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcqiVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcqiVar = new zzcqi(this, continuation);
            }
        }
        Object obj = zzcqiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcqiVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        nkm<Void> nkmVarUpdateConfig = this.zza.updateConfig(connectionConfiguration);
        Intrinsics.checkNotNullExpressionValue(nkmVarUpdateConfig, "updateConfig(...)");
        zzcqiVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarUpdateConfig, zzcqiVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, Continuation continuation) {
        zzcqc zzcqcVar;
        if (continuation instanceof zzcqc) {
            zzcqcVar = (zzcqc) continuation;
            int i = zzcqcVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcqcVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcqcVar = new zzcqc(this, continuation);
            }
        }
        Object obj = zzcqcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcqcVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        nkm<Void> nkmVarEnableConnection = this.zza.enableConnection(str);
        Intrinsics.checkNotNullExpressionValue(nkmVarEnableConnection, "enableConnection(...)");
        zzcqcVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarEnableConnection, zzcqcVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcpx
    public final Flow zzf(String address) {
        Intrinsics.checkNotNullParameter(address, "address");
        return FlowKt.callbackFlow(new zzcqb(this, address, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(Continuation continuation) {
        zzcqe zzcqeVar;
        Object objZzc;
        if (continuation instanceof zzcqe) {
            zzcqeVar = (zzcqe) continuation;
            int i = zzcqeVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcqeVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcqeVar = new zzcqe(this, continuation);
            }
        }
        Object obj = zzcqeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcqeVar.zzc;
        boolean zBooleanValue = false;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                nkm<Boolean> phoneSwitchingEnabled = this.zza.getPhoneSwitchingEnabled();
                Intrinsics.checkNotNullExpressionValue(phoneSwitchingEnabled, "getPhoneSwitchingEnabled(...)");
                zzcqeVar.zzc = 1;
                objZzc = zzbiy.zzc(phoneSwitchingEnabled, zzcqeVar);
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
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                String str = zzcqk.zza;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it = StringsKt.chunked("Phone Switching feature check call failed!", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next(), exc);
                    }
                }
                objZzc = Boxing.boxBoolean(false);
            }
            zBooleanValue = ((Boolean) objZzc).booleanValue();
        } catch (ExecutionException e) {
            if (e.getCause() instanceof UnsupportedApiCallException) {
                String str2 = zzcqk.zza;
                if (Log.isLoggable(str2, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("GMS too old. Assuming feature is enabled", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str2, it2.next(), e);
                    }
                }
                zBooleanValue = true;
            } else {
                String str3 = zzcqk.zza;
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it3 = StringsKt.chunked("Couldn't check flag. Assuming disabled", 4064 - str3.length()).iterator();
                    while (it3.hasNext()) {
                        Log.w(str3, it3.next(), e);
                    }
                }
            }
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(String str, boolean z, Continuation continuation) {
        zzcqh zzcqhVar;
        Object objZza;
        ConnectionConfiguration connectionConfiguration;
        Object objZzd;
        boolean z2;
        Object objM4798errorOrNullimpl;
        if (continuation instanceof zzcqh) {
            zzcqhVar = (zzcqh) continuation;
            int i = zzcqhVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcqhVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcqhVar = new zzcqh(this, continuation);
            }
        }
        Object obj = zzcqhVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcqhVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzcqhVar.zze = str;
            zzcqhVar.zza = z;
            zzcqhVar.zzd = 1;
            objZza = zza(zzcqhVar);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = zzcqhVar.zza;
            ResultKt.throwOnFailure(obj);
            objZzd = ((Result) obj).getZza();
            if (Result.m4803isSuccessimpl(objZzd)) {
                String str2 = zzcqk.zza;
                if (Log.isLoggable(str2, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 20);
                    sb.append("Data item sync set: ");
                    sb.append(z2);
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str2, it.next());
                    }
                }
            }
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzd);
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                String str3 = zzcqk.zza;
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("Failed to update configs", 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str3, it2.next(), exc);
                    }
                }
            }
            return objZzd;
        }
        z = zzcqhVar.zza;
        str = zzcqhVar.zze;
        ResultKt.throwOnFailure(obj);
        objZza = ((Result) obj).getZza();
        Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl2 != null) {
            Exception exc2 = (Exception) objM4798errorOrNullimpl2;
            String str4 = zzcqk.zza;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Failed to get configs", 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str4, it3.next(), exc2);
                }
            }
        }
        if (!Result.m4803isSuccessimpl(objZza)) {
            return objZza;
        }
        ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZza;
        int length = connectionConfigurationArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                connectionConfiguration = null;
                break;
            }
            connectionConfiguration = connectionConfigurationArr[i3];
            if (Intrinsics.areEqual(connectionConfiguration.getAddress(), str)) {
                break;
            }
            i3++;
        }
        if (connectionConfiguration == null) {
            String str5 = zzcqk.zza;
            if (Log.isLoggable(str5, 5)) {
                Iterator<String> it4 = StringsKt.chunked("config not found when resuming data item sync", 4064 - str5.length()).iterator();
                while (it4.hasNext()) {
                    Log.w(str5, it4.next());
                }
            }
            return Result.INSTANCE.createFailure(new IllegalStateException("Config not found"));
        }
        if (connectionConfiguration.isDataItemSyncEnabled() == z) {
            String str6 = zzcqk.zza;
            if (Log.isLoggable(str6, 4)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(z).length() + 61);
                sb2.append("Not changing data item sync because enabled state is already ");
                sb2.append(z);
                Iterator<String> it5 = StringsKt.chunked(sb2.toString(), 4064 - str6.length()).iterator();
                while (it5.hasNext()) {
                    Log.i(str6, it5.next());
                }
            }
            return Unit.INSTANCE;
        }
        ConnectionConfiguration connectionConfigurationBuild = ConnectionConfiguration.builder(connectionConfiguration).setDataItemSyncEnabled(z).build();
        Intrinsics.checkNotNull(connectionConfigurationBuild);
        zzcqhVar.zze = null;
        zzcqhVar.zza = z;
        zzcqhVar.zzd = 2;
        objZzd = zzd(connectionConfigurationBuild, zzcqhVar);
        if (objZzd != coroutine_suspended) {
            z2 = z;
            if (Result.m4803isSuccessimpl(objZzd)) {
            }
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzd);
            if (objM4798errorOrNullimpl != null) {
            }
            return objZzd;
        }
        return coroutine_suspended;
    }
}
