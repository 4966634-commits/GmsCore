package com.google.android.libraries.wear.companion.update;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcpw;
import com.google.android.gms.internal.wear_companion.zzcpx;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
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

/* loaded from: classes4.dex */
public final class zzd implements zzdsr {
    public static final zza zza = new zza(null);
    private static final String zzf;
    private final Context zzb;
    private final PackageManager zzc;
    private final zzcpx zzd;
    private final CoroutineDispatcher zze;

    static {
        String strZzb = zzbne.zzb("OtaStartupListener");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzd(Context context, PackageManager packageManager, zzcpx connectionManager, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = context;
        this.zzc = packageManager;
        this.zzd = connectionManager;
        this.zze = backgroundDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c0, code lost:
    
        if (r15 != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01cf, code lost:
    
        if (r15 == r1) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x024e, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01cf -> B:68:0x01d3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(Continuation continuation) {
        zzc zzcVar;
        Object objZza;
        Object obj;
        Iterable iterable;
        Iterator it;
        if (continuation instanceof zzc) {
            zzcVar = (zzc) continuation;
            int i = zzcVar.zzg;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcVar.zzg = i - Integer.MIN_VALUE;
            } else {
                zzcVar = new zzc(this, continuation);
            }
        }
        Object obj2 = zzcVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcVar.zzg;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (!zzcpw.zza(this.zzc, 242600000L)) {
                String str = zzf;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Skipping unsupported gmscore version.", 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str, it2.next());
                    }
                }
                return Unit.INSTANCE;
            }
            String str2 = zzf;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Update max supported watch version to 35 if stale.", 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str2, it3.next());
                }
            }
            zzcpx zzcpxVar = this.zzd;
            zzcVar.zzg = 1;
            objZza = zzcpxVar.zza(zzcVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) zzcVar.zzd;
                it = (Iterator) zzcVar.zzc;
                iterable = (Iterable) zzcVar.zzb;
                obj = zzcVar.zza;
                ResultKt.throwOnFailure(obj2);
                Object objZzd = ((Result) obj2).getZza();
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzd);
                if (objM4798errorOrNullimpl != null) {
                    Exception exc = (Exception) objM4798errorOrNullimpl;
                    String str3 = zzf;
                    if (Log.isLoggable(str3, 5)) {
                        Iterator<String> it4 = StringsKt.chunked("Unable to update config ".concat(String.valueOf(connectionConfiguration.getName())), 4064 - str3.length()).iterator();
                        while (it4.hasNext()) {
                            Log.w(str3, it4.next(), exc);
                        }
                    }
                }
                if (Result.m4803isSuccessimpl(objZzd)) {
                    String str4 = zzf;
                    if (Log.isLoggable(str4, 4)) {
                        Iterator<String> it5 = StringsKt.chunked("Successfully updated config ".concat(String.valueOf(connectionConfiguration.getName())), 4064 - str4.length()).iterator();
                        while (it5.hasNext()) {
                            Log.i(str4, it5.next());
                        }
                    }
                }
                if (it.hasNext()) {
                    connectionConfiguration = (ConnectionConfiguration) it.next();
                    String str5 = zzf;
                    if (Log.isLoggable(str5, 4)) {
                        String name = connectionConfiguration.getName();
                        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 86);
                        sb.append("Updating configuration ");
                        sb.append(name);
                        sb.append(" remote sdk version to reflect declaration of the Companion 35.");
                        Iterator<String> it6 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
                        while (it6.hasNext()) {
                            Log.i(str5, it6.next());
                        }
                    }
                    ConnectionConfiguration connectionConfigurationBuild = ConnectionConfiguration.builder(connectionConfiguration).setMaxSupportedRemoteAndroidSdkVersion(35).build();
                    zzcpx zzcpxVar2 = this.zzd;
                    Intrinsics.checkNotNull(connectionConfigurationBuild);
                    zzcVar.zza = obj;
                    zzcVar.zzb = iterable;
                    zzcVar.zzc = it;
                    zzcVar.zzd = connectionConfiguration;
                    zzcVar.zzg = 2;
                    objZzd = zzcpxVar2.zzd(connectionConfigurationBuild, zzcVar);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj2);
            objZza = ((Result) obj2).getZza();
        }
        Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl2 != null) {
            String str6 = zzf;
            if (Log.isLoggable(str6, 5)) {
                Iterator<String> it7 = StringsKt.chunked("Failed to retrieve connectionConfigs", 4064 - str6.length()).iterator();
                while (it7.hasNext()) {
                    Log.w(str6, it7.next());
                }
            }
        }
        if (Result.m4803isSuccessimpl(objZza)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objZza;
            String str7 = zzf;
            if (Log.isLoggable(str7, 3)) {
                new StringBuilder(String.valueOf(connectionConfigurationArr).length() + 19);
                Iterator<String> it8 = StringsKt.chunked("Retrieved configs: ".concat(String.valueOf(connectionConfigurationArr)), 4064 - str7.length()).iterator();
                while (it8.hasNext()) {
                    Log.d(str7, it8.next());
                }
            }
            ArrayList arrayList = new ArrayList();
            for (ConnectionConfiguration connectionConfiguration2 : connectionConfigurationArr) {
                if (connectionConfiguration2.getMaxSupportedRemoteAndroidSdkVersion() != 35) {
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
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzb(this, null), 3, null);
    }
}
