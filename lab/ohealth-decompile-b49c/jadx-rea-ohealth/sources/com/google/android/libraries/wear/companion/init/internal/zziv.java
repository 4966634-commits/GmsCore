package com.google.android.libraries.wear.companion.init.internal;

import android.util.Log;
import androidx.work.WorkManager;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbnj;
import com.google.android.gms.internal.wear_companion.zzbnk;
import com.google.android.gms.internal.wear_companion.zzdsk;
import com.google.android.gms.internal.wear_companion.zzdsl;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.libraries.wear.companion.apiprovider.CompanionApiProvider;
import com.google.android.libraries.wear.companion.process.SdkProcess;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zziv implements zzji {
    private final SdkProcess zza;
    private final String[] zzb;
    private boolean zzc;

    public zziv() {
        SdkProcess sdkProcess = SdkProcess.PERSISTENT;
        this.zza = sdkProcess;
        this.zzb = zzbni.zza(zzdsl.zza(), "[ProcessInit]:".concat(com.google.android.libraries.wear.companion.process.zzb.zza(sdkProcess)));
    }

    @Override // com.google.android.libraries.wear.companion.init.internal.zzji
    public final SdkProcess zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.init.internal.zzji
    public final boolean zzb() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.init.internal.zzji
    public final void zzc(zzdsk configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        String[] strArr = this.zzb;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            SdkProcess sdkProcess = this.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(sdkProcess).length() + 51);
            sb.append("Initializing Companion SDK process: ");
            sb.append(sdkProcess);
            sb.append(" (v6.1.9-eap01)");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        super.zzc(configuration);
        int i = zzis.zza;
        zzet zzetVar = new zzet(null);
        SdkProcess process = this.zza;
        Intrinsics.checkNotNullParameter(process, "process");
        zzetVar.zza(new zza(configuration.getApplication()));
        zzetVar.zzb(new zziw(configuration));
        zzit zzitVarZzc = zzetVar.zzc();
        zzdsu zzdsuVar = zzdsu.zza;
        Intrinsics.checkNotNull(zzitVarZzc);
        zzdsuVar.zzb(zzitVarZzc);
        String str3 = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
            for (String str4 : StringsKt.chunked("Initializing WorkManager", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str5 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb3.append(str5);
                sb3.append(" ");
                sb3.append(str4);
                Log.d(strArr[0], sb3.toString());
            }
        }
        WorkManager.INSTANCE.initialize(configuration.getApplication(), configuration.getWorkManagerConfiguration());
        String str6 = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
            for (String str7 : StringsKt.chunked("Triggering startup listeners", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str8 = strArr[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                sb4.append(str8);
                sb4.append(" ");
                sb4.append(str7);
                Log.d(strArr[0], sb4.toString());
            }
        }
        Set<zzdsr> setZzy = zzitVarZzc.zzy();
        zzbnk zzbnkVarZza = zzbnj.zza("PersistentProcessSdkInitializer::startup");
        try {
            for (zzdsr zzdsrVar : setZzy) {
                if (Log.isLoggable(strArr[0], 2)) {
                    int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(zzdsrVar).length() + 21);
                    sb5.append("Triggering listener: ");
                    sb5.append(zzdsrVar);
                    for (String str9 : StringsKt.chunked(sb5.toString(), length2)) {
                        String str10 = strArr[1];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                        sb6.append(str10);
                        sb6.append(" ");
                        sb6.append(str9);
                        Log.v(strArr[0], sb6.toString());
                    }
                }
                zzdsrVar.zza();
            }
            Unit unit = Unit.INSTANCE;
            zzbnkVarZza.zza();
            this.zzc = true;
            String[] strArr2 = this.zzb;
            if (Log.isLoggable(strArr2[0], 4)) {
                int length3 = (4063 - strArr2[1].length()) - strArr2[0].length();
                SdkProcess sdkProcess2 = this.zza;
                new StringBuilder(String.valueOf(sdkProcess2).length() + 35);
                Objects.toString(sdkProcess2);
                for (String str11 : StringsKt.chunked("Companion SDK process initialized: ".concat(String.valueOf(sdkProcess2)), length3)) {
                    String str12 = strArr2[1];
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                    sb7.append(str12);
                    sb7.append(" ");
                    sb7.append(str11);
                    Log.i(strArr2[0], sb7.toString());
                }
            }
        } catch (Throwable th) {
            zzbnkVarZza.zza();
            throw th;
        }
    }

    @Override // com.google.android.libraries.wear.companion.init.internal.zzji
    public final CompanionApiProvider zzd() {
        throw new UnsupportedOperationException("API Provider not accessible from persistent process");
    }
}
