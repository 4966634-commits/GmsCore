package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.init.configuration.ConnectConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzbzs implements zzdsr {
    public static final zzbzo zza = new zzbzo(null);
    private static final String zzh;
    private final Context zzb;
    private final com.google.android.libraries.wear.companion.bondloss.receiver.zzf zzc;
    private final ConnectConfiguration zzd;
    private final PackageManager zze;
    private final zzcpx zzf;
    private final CoroutineDispatcher zzg;

    static {
        String strZzb = zzbne.zzb("BondLossStartupListener");
        zzbni.zzb(strZzb);
        zzh = strZzb;
    }

    public zzbzs(Context context, com.google.android.libraries.wear.companion.bondloss.receiver.zzf bondStateChangedReceiver, ConnectConfiguration connectConfiguration, PackageManager packageManager, zzcpx connectionManager, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bondStateChangedReceiver, "bondStateChangedReceiver");
        Intrinsics.checkNotNullParameter(connectConfiguration, "connectConfiguration");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = context;
        this.zzc = bondStateChangedReceiver;
        this.zzd = connectConfiguration;
        this.zze = packageManager;
        this.zzf = connectionManager;
        this.zzg = backgroundDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (r15 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0195, code lost:
    
        if (r15 == r1) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0214, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0195 -> B:56:0x0199). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(Continuation continuation) {
        zzbzq zzbzqVar;
        Object objZza;
        Object obj;
        Iterable iterable;
        Iterator it;
        if (continuation instanceof zzbzq) {
            zzbzqVar = (zzbzq) continuation;
            int i = zzbzqVar.zzg;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbzqVar.zzg = i - Integer.MIN_VALUE;
            } else {
                zzbzqVar = new zzbzq(this, continuation);
            }
        }
        Object obj2 = zzbzqVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbzqVar.zzg;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (!zzcpw.zza(this.zze, 252300000L)) {
                return Unit.INSTANCE;
            }
            zzcpx zzcpxVar = this.zzf;
            zzbzqVar.zzg = 1;
            objZza = zzcpxVar.zza(zzbzqVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) zzbzqVar.zzd;
                it = (Iterator) zzbzqVar.zzc;
                iterable = (Iterable) zzbzqVar.zzb;
                obj = zzbzqVar.zza;
                ResultKt.throwOnFailure(obj2);
                Object objZzd = ((Result) obj2).getZza();
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzd);
                if (objM4798errorOrNullimpl != null) {
                    Exception exc = (Exception) objM4798errorOrNullimpl;
                    String str = zzh;
                    if (Log.isLoggable(str, 5)) {
                        Iterator<String> it2 = StringsKt.chunked("Unable to update config ".concat(String.valueOf(connectionConfiguration.getName())), 4064 - str.length()).iterator();
                        while (it2.hasNext()) {
                            Log.w(str, it2.next(), exc);
                        }
                    }
                }
                if (Result.m4803isSuccessimpl(objZzd)) {
                    String str2 = zzh;
                    if (Log.isLoggable(str2, 4)) {
                        Iterator<String> it3 = StringsKt.chunked("Successfully updated config ".concat(String.valueOf(connectionConfiguration.getName())), 4064 - str2.length()).iterator();
                        while (it3.hasNext()) {
                            Log.i(str2, it3.next());
                        }
                    }
                }
                if (it.hasNext()) {
                    connectionConfiguration = (ConnectionConfiguration) it.next();
                    String str3 = zzh;
                    if (Log.isLoggable(str3, 4)) {
                        String name = connectionConfiguration.getName();
                        boolean skipConnectIfNotBonded = this.zzd.getSkipConnectIfNotBonded();
                        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 99 + String.valueOf(skipConnectIfNotBonded).length() + 1);
                        sb.append("Updating configuration ");
                        sb.append(name);
                        sb.append(" connection removal conditions to reflect SDK flag: doNotConnectIfNotBonded=");
                        sb.append(skipConnectIfNotBonded);
                        sb.append(".");
                        Iterator<String> it4 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                        while (it4.hasNext()) {
                            Log.i(str3, it4.next());
                        }
                    }
                    connectionConfiguration.setSkipConnectingIfDeviceNotBonded(this.zzd.getSkipConnectIfNotBonded());
                    zzcpx zzcpxVar2 = this.zzf;
                    zzbzqVar.zza = obj;
                    zzbzqVar.zzb = iterable;
                    zzbzqVar.zzc = it;
                    zzbzqVar.zzd = connectionConfiguration;
                    zzbzqVar.zzg = 2;
                    objZzd = zzcpxVar2.zzd(connectionConfiguration, zzbzqVar);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj2);
            objZza = ((Result) obj2).getZza();
        }
        Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl2 != null) {
            String str4 = zzh;
            if (Log.isLoggable(str4, 5)) {
                Iterator<String> it5 = StringsKt.chunked("Failed to retrieve connectionConfigs", 4064 - str4.length()).iterator();
                while (it5.hasNext()) {
                    Log.w(str4, it5.next());
                }
            }
        }
        if (Result.m4803isSuccessimpl(objZza)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZza;
            String str5 = zzh;
            if (Log.isLoggable(str5, 3)) {
                new StringBuilder(String.valueOf(connectionConfigurationArr).length() + 19);
                Iterator<String> it6 = StringsKt.chunked("Retrieved configs: ".concat(String.valueOf(connectionConfigurationArr)), 4064 - str5.length()).iterator();
                while (it6.hasNext()) {
                    Log.d(str5, it6.next());
                }
            }
            ArrayList arrayList = new ArrayList();
            for (ConnectionConfiguration connectionConfiguration2 : connectionConfigurationArr) {
                if (connectionConfiguration2.getSkipConnectingIfDeviceNotBonded() != this.zzd.getSkipConnectIfNotBonded()) {
                    arrayList.add(connectionConfiguration2);
                }
            }
            obj = objZza;
            iterable = arrayList;
            it = arrayList.iterator();
            if (it.hasNext()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f3, code lost:
    
        if (r15 != r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x021a, code lost:
    
        if (r15 == r1) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0299, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x021a -> B:78:0x021e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(Continuation continuation) {
        zzbzp zzbzpVar;
        Object objZza;
        Object obj;
        Iterable iterable;
        Iterator it;
        if (continuation instanceof zzbzp) {
            zzbzpVar = (zzbzp) continuation;
            int i = zzbzpVar.zzg;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbzpVar.zzg = i - Integer.MIN_VALUE;
            } else {
                zzbzpVar = new zzbzp(this, continuation);
            }
        }
        Object obj2 = zzbzpVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbzpVar.zzg;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            PackageManager packageManager = this.zze;
            if (!zzcpw.zza(packageManager, 241900000L)) {
                String str = zzh;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Disabling removing connection configuration if bond removed by user requested, but not supported by GMSCore.", 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str, it2.next());
                    }
                }
                return Unit.INSTANCE;
            }
            if (zzcpw.zza(packageManager, 251500000L)) {
                String str2 = zzh;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it3 = StringsKt.chunked("Skipping changing BLD settings as GMSCore version enables it by default", 4064 - str2.length()).iterator();
                    while (it3.hasNext()) {
                        Log.i(str2, it3.next());
                    }
                }
                return Unit.INSTANCE;
            }
            String str3 = zzh;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it4 = StringsKt.chunked("Enabling bond loss delegation for paired devices.", 4064 - str3.length()).iterator();
                while (it4.hasNext()) {
                    Log.i(str3, it4.next());
                }
            }
            zzcpx zzcpxVar = this.zzf;
            zzbzpVar.zzg = 1;
            objZza = zzcpxVar.zza(zzbzpVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) zzbzpVar.zzd;
                it = (Iterator) zzbzpVar.zzc;
                iterable = (Iterable) zzbzpVar.zzb;
                obj = zzbzpVar.zza;
                ResultKt.throwOnFailure(obj2);
                Object objZzd = ((Result) obj2).getZza();
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzd);
                if (objM4798errorOrNullimpl != null) {
                    Exception exc = (Exception) objM4798errorOrNullimpl;
                    String str4 = zzh;
                    if (Log.isLoggable(str4, 5)) {
                        Iterator<String> it5 = StringsKt.chunked("Unable to update config ".concat(String.valueOf(connectionConfiguration.getName())), 4064 - str4.length()).iterator();
                        while (it5.hasNext()) {
                            Log.w(str4, it5.next(), exc);
                        }
                    }
                }
                if (Result.m4803isSuccessimpl(objZzd)) {
                    String str5 = zzh;
                    if (Log.isLoggable(str5, 4)) {
                        Iterator<String> it6 = StringsKt.chunked("Successfully updated config ".concat(String.valueOf(connectionConfiguration.getName())), 4064 - str5.length()).iterator();
                        while (it6.hasNext()) {
                            Log.i(str5, it6.next());
                        }
                    }
                }
                if (it.hasNext()) {
                    connectionConfiguration = (ConnectionConfiguration) it.next();
                    String str6 = zzh;
                    if (Log.isLoggable(str6, 4)) {
                        String name = connectionConfiguration.getName();
                        boolean removeConnectionConfigurationIfBondRemovedByUser = this.zzd.getRemoveConnectionConfigurationIfBondRemovedByUser();
                        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 124 + String.valueOf(removeConnectionConfigurationIfBondRemovedByUser).length() + 1);
                        sb.append("Updating configuration ");
                        sb.append(name);
                        sb.append(" connection removal conditions to reflect SDK flag: removeConnectionConfigurationIfBondRemovedByUser=");
                        sb.append(removeConnectionConfigurationIfBondRemovedByUser);
                        sb.append(".");
                        Iterator<String> it7 = StringsKt.chunked(sb.toString(), 4064 - str6.length()).iterator();
                        while (it7.hasNext()) {
                            Log.i(str6, it7.next());
                        }
                    }
                    connectionConfiguration.setRemoveConnectionWhenBondRemovedByUser(this.zzd.getRemoveConnectionConfigurationIfBondRemovedByUser());
                    zzcpx zzcpxVar2 = this.zzf;
                    zzbzpVar.zza = obj;
                    zzbzpVar.zzb = iterable;
                    zzbzpVar.zzc = it;
                    zzbzpVar.zzd = connectionConfiguration;
                    zzbzpVar.zzg = 2;
                    objZzd = zzcpxVar2.zzd(connectionConfiguration, zzbzpVar);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj2);
            objZza = ((Result) obj2).getZza();
        }
        Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl2 != null) {
            String str7 = zzh;
            if (Log.isLoggable(str7, 5)) {
                Iterator<String> it8 = StringsKt.chunked("Failed to retrieve connectionConfigs", 4064 - str7.length()).iterator();
                while (it8.hasNext()) {
                    Log.w(str7, it8.next());
                }
            }
        }
        if (Result.m4803isSuccessimpl(objZza)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZza;
            String str8 = zzh;
            if (Log.isLoggable(str8, 3)) {
                new StringBuilder(String.valueOf(connectionConfigurationArr).length() + 19);
                Iterator<String> it9 = StringsKt.chunked("Retrieved configs: ".concat(String.valueOf(connectionConfigurationArr)), 4064 - str8.length()).iterator();
                while (it9.hasNext()) {
                    Log.d(str8, it9.next());
                }
            }
            ArrayList arrayList = new ArrayList();
            for (ConnectionConfiguration connectionConfiguration2 : connectionConfigurationArr) {
                if (connectionConfiguration2.isRemoveConnectionWhenBondRemovedByUser() != this.zzd.getRemoveConnectionConfigurationIfBondRemovedByUser()) {
                    arrayList.add(connectionConfiguration2);
                }
            }
            obj = objZza;
            iterable = arrayList;
            it = arrayList.iterator();
            if (it.hasNext()) {
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzg), null, null, new zzbzr(this, null), 3, null);
        if (this.zzd.getEnableBondLossDetection()) {
            String str = zzh;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Startup listener running", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            this.zzb.registerReceiver(this.zzc, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"), "android.permission.BLUETOOTH_ADMIN", null);
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it2 = StringsKt.chunked("BondStateChangedReceiver registered", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str, it2.next());
                }
            }
        }
    }
}
