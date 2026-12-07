package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import android.util.Log;
import androidx.work.WorkManager;
import com.google.android.gms.internal.wear_companion.zzbkz;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbmq;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbnj;
import com.google.android.gms.internal.wear_companion.zzbnk;
import com.google.android.gms.internal.wear_companion.zzbsu;
import com.google.android.gms.internal.wear_companion.zzbsv;
import com.google.android.gms.internal.wear_companion.zzbsz;
import com.google.android.gms.internal.wear_companion.zzbta;
import com.google.android.gms.internal.wear_companion.zzbtb;
import com.google.android.gms.internal.wear_companion.zzbtc;
import com.google.android.gms.internal.wear_companion.zzbun;
import com.google.android.gms.internal.wear_companion.zzcyr;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzdsk;
import com.google.android.gms.internal.wear_companion.zzdsl;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzflu;
import com.google.android.gms.internal.wear_companion.zzfrq;
import com.google.android.gms.internal.wear_companion.zzjss;
import com.google.android.libraries.wear.companion.apiprovider.CompanionApiProvider;
import com.google.android.libraries.wear.companion.process.SdkProcess;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes4.dex */
public final class zzf implements zzji {
    private final SdkProcess zza;
    private final String[] zzb;
    private boolean zzc;
    private CompanionApiProvider zzd;

    public zzf() {
        SdkProcess sdkProcess = SdkProcess.APPLICATION;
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
        char c = 0;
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
        int i = zzei.zza;
        zzbj zzbjVar = new zzbj(null);
        SdkProcess process = this.zza;
        Intrinsics.checkNotNullParameter(process, "process");
        zzbjVar.zza(new zza(configuration.getApplication()));
        zzbjVar.zzb(new zziw(configuration));
        zze zzeVarZzc = zzbjVar.zzc();
        Intrinsics.checkNotNull(zzeVarZzc);
        this.zzd = zzeVarZzc;
        zzdsu.zza.zzb(zzeVarZzc);
        try {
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
        } catch (IllegalStateException e) {
            String[] strArr2 = this.zzb;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str6 : StringsKt.chunked("Attempted to reinitialize WorkManager. WorkManager should only be initialized via the SDK. See public docs for WorkManager#initialize to disable other initialization paths. (This error may be unavoidable in unit tests, where it can be ignored).", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str7 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb4.append(str7);
                    sb4.append(" ");
                    sb4.append(str6);
                    Log.e(strArr2[0], sb4.toString(), e);
                }
            }
        }
        String[] strArr3 = this.zzb;
        String str8 = strArr3[0];
        if (zzbne.zza() ? Log.isLoggable(str8, 3) : Log.isLoggable(str8, 4)) {
            for (String str9 : StringsKt.chunked("Triggering startup listeners", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                String str10 = strArr3[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                sb5.append(str10);
                sb5.append(" ");
                sb5.append(str9);
                Log.d(strArr3[0], sb5.toString());
            }
        }
        Set<zzdsr> setZzI = zzeVarZzc.zzI();
        zzbnk zzbnkVarZza = zzbnj.zza("ApplicationProcessSdkInitializer::startup");
        try {
            for (zzdsr zzdsrVar : setZzI) {
                if (Log.isLoggable(strArr3[c], 2)) {
                    int length2 = (4063 - strArr3[1].length()) - strArr3[c].length();
                    StringBuilder sb6 = new StringBuilder(String.valueOf(zzdsrVar).length() + 21);
                    sb6.append("Triggering listener: ");
                    sb6.append(zzdsrVar);
                    for (String str11 : StringsKt.chunked(sb6.toString(), length2)) {
                        String str12 = strArr3[1];
                        char c2 = c;
                        StringBuilder sb7 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                        sb7.append(str12);
                        sb7.append(" ");
                        sb7.append(str11);
                        Log.v(strArr3[c2], sb7.toString());
                        c = c2;
                    }
                }
                zzdsrVar.zza();
                c = c;
            }
            char c3 = c;
            Unit unit = Unit.INSTANCE;
            zzbnkVarZza.zza();
            String[] strArr4 = this.zzb;
            String str13 = strArr4[c3];
            if (zzbne.zza() ? Log.isLoggable(str13, 3) : Log.isLoggable(str13, 4)) {
                for (String str14 : StringsKt.chunked("Initializing ExperimentalApiProviderModel", (4063 - strArr4[1].length()) - strArr4[c3].length())) {
                    String str15 = strArr4[1];
                    StringBuilder sb8 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                    sb8.append(str15);
                    sb8.append(" ");
                    sb8.append(str14);
                    Log.d(strArr4[c3], sb8.toString());
                }
            }
            zzbg zzbgVar = (zzbg) zzeVarZzc;
            zzjss zzjssVar = zzbgVar.zzH;
            zzbsu zzbsuVar = zzbsu.zza;
            zzbun zzbunVar = new zzbun((zzbkz) zzjssVar.zzb(), (zzbla) zzbgVar.zzc.zzb());
            zzdrl featureFlags = zzbgVar.zzb();
            Context context = (Context) zzbgVar.zzf.zzb();
            Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
            Intrinsics.checkNotNullParameter(context, "context");
            zzbta playStoreDeeplink = new zzbta();
            zzdrl featureFlags2 = zzbgVar.zzb();
            Context context2 = (Context) zzbgVar.zzf.zzb();
            CoroutineDispatcher backgroundDispatcher = zzbmq.zzc();
            Intrinsics.checkNotNullParameter(featureFlags2, "featureFlags");
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
            zzbtc playStoreTopCharts = new zzbtc();
            zzdrl featureFlags3 = zzbgVar.zzb();
            Context context3 = (Context) zzbgVar.zzf.zzb();
            CoroutineDispatcher backgroundDispatcher2 = zzbmq.zzc();
            Intrinsics.checkNotNullParameter(featureFlags3, "featureFlags");
            Intrinsics.checkNotNullParameter(context3, "context");
            Intrinsics.checkNotNullParameter(backgroundDispatcher2, "backgroundDispatcher");
            zzbtb playStoreSearch = new zzbtb();
            Intrinsics.checkNotNullParameter(playStoreDeeplink, "playStoreDeeplink");
            Intrinsics.checkNotNullParameter(playStoreTopCharts, "playStoreTopCharts");
            Intrinsics.checkNotNullParameter(playStoreSearch, "playStoreSearch");
            zzbsuVar.zza(zzbunVar, new zzbsz(playStoreDeeplink, playStoreTopCharts, playStoreSearch));
            String str16 = strArr4[c3];
            if (zzbne.zza() ? Log.isLoggable(str16, 3) : Log.isLoggable(str16, 4)) {
                for (String str17 : StringsKt.chunked("Initializing CompanionInternalApiModel", (4063 - strArr4[1].length()) - strArr4[c3].length())) {
                    String str18 = strArr4[1];
                    StringBuilder sb9 = new StringBuilder(String.valueOf(str18).length() + 1 + String.valueOf(str17).length());
                    sb9.append(str18);
                    sb9.append(" ");
                    sb9.append(str17);
                    Log.d(strArr4[c3], sb9.toString());
                }
            }
            zzbsv zzbsvVar = zzbsv.zza;
            zzdrl zzdrlVarZzb = zzeVarZzc.zzb();
            zzbg zzbgVar2 = (zzbg) zzeVarZzc;
            zzbsvVar.zza(zzdrlVarZzb, zzbgVar2.zzy(), (zzfrq) zzbgVar2.zzeK.zzb(), (zzflu) zzbgVar2.zzeL.zzb(), (zzcyr) zzbgVar2.zzcy.zzb());
            this.zzc = true;
            if (Log.isLoggable(strArr4[c3], 4)) {
                int length3 = (4063 - strArr4[1].length()) - strArr4[c3].length();
                SdkProcess sdkProcess2 = this.zza;
                new StringBuilder(String.valueOf(sdkProcess2).length() + 35);
                Objects.toString(sdkProcess2);
                for (String str19 : StringsKt.chunked("Companion SDK process initialized: ".concat(String.valueOf(sdkProcess2)), length3)) {
                    String str20 = strArr4[1];
                    StringBuilder sb10 = new StringBuilder(String.valueOf(str20).length() + 1 + String.valueOf(str19).length());
                    sb10.append(str20);
                    sb10.append(" ");
                    sb10.append(str19);
                    Log.i(strArr4[c3], sb10.toString());
                }
            }
        } catch (Throwable th) {
            zzbnkVarZza.zza();
            throw th;
        }
    }

    @Override // com.google.android.libraries.wear.companion.init.internal.zzji
    public final CompanionApiProvider zzd() {
        if (!this.zzc) {
            throw new IllegalStateException("Companion SDK must be initialized before getting APIs");
        }
        CompanionApiProvider companionApiProvider = this.zzd;
        if (companionApiProvider != null) {
            return companionApiProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiProvider");
        return null;
    }
}
