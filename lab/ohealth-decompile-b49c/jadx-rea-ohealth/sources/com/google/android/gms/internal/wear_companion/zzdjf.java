package com.google.android.gms.internal.wear_companion;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.android.libraries.wear.companion.esim.provisioning.ProvisioningMethod;
import com.google.android.libraries.wear.companion.watch.version.VersionInfo;
import com.oplus.aiunit.vision.axa;
import java.time.Instant;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdjf implements zzdix {
    public static final zzdjd zza = new zzdjd(null);
    private static final String[] zzp = zzbni.zza(zzdgx.zza(), "[ProvisioningFlowFactory]");
    private final zzdpa zzb;
    private final zzdey zzc;
    private final zzbmi zzd;
    private final zzbmh zze;
    private final zzdks zzf;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzg;
    private final TelephonyManager zzh;
    private final PackageManager zzi;
    private final axa zzj;
    private final zzdcx zzk;
    private final Context zzl;
    private final zzdjm zzm;
    private final zzbpj zzn;
    private final zzhab zzo;
    private final zzdmg zzq;
    private final zzbhg zzr;

    public zzdjf(zzdpa qrCamera, zzdey esimCommunicator, zzbmi mainCoroutineDispatcher, zzbmh ioCoroutineDispatcher, zzdks odsaManager, zzdmg activationEventChannelProvider, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfig, TelephonyManager telephonyManager, PackageManager packageManager, axa executor, zzdcx esimProfileCacheManager, Context application, zzdjm setupHelper, zzbhg clock, zzbpj zzbpjVar, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(qrCamera, "qrCamera");
        Intrinsics.checkNotNullParameter(esimCommunicator, "esimCommunicator");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(odsaManager, "odsaManager");
        Intrinsics.checkNotNullParameter(activationEventChannelProvider, "activationEventChannelProvider");
        Intrinsics.checkNotNullParameter(carrierConfig, "carrierConfig");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(esimProfileCacheManager, "esimProfileCacheManager");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(setupHelper, "setupHelper");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = qrCamera;
        this.zzc = esimCommunicator;
        this.zzd = mainCoroutineDispatcher;
        this.zze = ioCoroutineDispatcher;
        this.zzf = odsaManager;
        this.zzq = activationEventChannelProvider;
        this.zzg = carrierConfig;
        this.zzh = telephonyManager;
        this.zzi = packageManager;
        this.zzj = executor;
        this.zzk = esimProfileCacheManager;
        this.zzl = application;
        this.zzm = setupHelper;
        this.zzr = clock;
        this.zzn = zzbpjVar;
        this.zzo = stepCounterFactory;
    }

    private final zzdiw zzc(String str, Configuration configuration, VersionInfo versionInfo, long j, zzivl zzivlVar) {
        zzdjb zzdjbVar = new zzdjb(null, false, null, 7, null);
        int i = zzivd.zzc;
        zzius zziusVarZzh = zzh(i, zzivg.zzb, versionInfo, configuration, j, zzivlVar);
        zzhab zzhabVar = this.zzo;
        zzbmi zzbmiVar = this.zzd;
        zzbpj zzbpjVar = this.zzn;
        zzdpa zzdpaVar = this.zzb;
        zzdjm zzdjmVar = this.zzm;
        zzgnl zzgnlVar = new zzgnl(CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new zzgnv[]{new zzgnv(new zzdpz(zzdpaVar, zzdjmVar, zzdjbVar, zzbmiVar, zzbpjVar, zziusVarZzh, zzhabVar), false), new zzgnv(new zzdpt(zzdjmVar, zzdjbVar, zzbpjVar, zzh(i, zzivg.zzc, versionInfo, configuration, j, zzivlVar), zzhabVar), true), new zzgnv(new zzdip(zzdjbVar, zzbpjVar, zzh(i, zzivg.zzd, versionInfo, configuration, j, zzivlVar), zzhabVar), false)}), (Iterable) zzf(str, zzdjbVar, configuration, versionInfo, j, zzivlVar)), null, null, null, null, null, null, null, false, false, false, false, null, null, false, this.zzr, null, null, null, null, null, false, 0L, 0L, 16744446, null);
        zzgnlVar.zzc();
        return new zzdiw(zzgnlVar, zzdjbVar);
    }

    private final zzdiw zzd(String str, Configuration configuration, VersionInfo versionInfo, long j, zzivl zzivlVar) {
        zzdja zzdjaVar = new zzdja(null, null, null, false, null, null, 63, null);
        zzius zziusVarZzh = zzh(zzivd.zzd, zzivg.zzi, versionInfo, configuration, j, zzivlVar);
        zzhab zzhabVar = this.zzo;
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzg;
        zzgnv zzgnvVar = new zzgnv(new zzdmp(zzdjaVar, zzfVar, this.zzi, this.zzn, zziusVarZzh, zzhabVar), true);
        String strZzm = zzfVar.zzm();
        if (strZzm != null && strZzm.length() > 0) {
            zzdjaVar.zzc(new com.google.android.libraries.wear.companion.esim.provisioning.odsa.zza(strZzm));
        }
        zzgnl zzgnlVar = new zzgnl(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(zzgnvVar), (Iterable) zzf(str, zzdjaVar, configuration, versionInfo, j, zzivlVar)), (Iterable) zzg(str, zzdjaVar, configuration, versionInfo, j, zzivlVar)), null, null, null, null, null, null, null, false, false, false, false, null, null, false, this.zzr, null, null, null, null, null, false, 0L, 0L, 16744446, null);
        zzgnlVar.zzc();
        return new zzdiw(zzgnlVar, zzdjaVar);
    }

    private final zzdiw zze(String str, EsimDeviceInfo esimDeviceInfo, Configuration configuration, VersionInfo versionInfo, long j, zzivl zzivlVar) {
        zzdiz zzdizVar = new zzdiz(null, null, 3, null);
        Context context = this.zzl;
        axa axaVar = this.zzj;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) context;
        zzdjl zzdjlVar = new zzdjl();
        int i = zzivd.zzb;
        zzius zziusVarZzh = zzh(i, zzivg.zzg, versionInfo, configuration, j, zzivlVar);
        zzhab zzhabVar = this.zzo;
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzg;
        zzbpj zzbpjVar = this.zzn;
        zzgnv zzgnvVar = new zzgnv(new zzdjk(this.zzh, this.zzi, axaVar, application, esimDeviceInfo, zzdizVar, zzdjlVar, zzfVar, zzbpjVar, zziusVarZzh, zzhabVar), false);
        zzius zziusVarZzh2 = zzh(i, zzivg.zzf, versionInfo, configuration, j, zzivlVar);
        zzgnl zzgnlVar = new zzgnl(CollectionsKt.listOf((Object[]) new zzgnv[]{zzgnvVar, new zzgnv(new zzdiu(str, this.zzc, zzdizVar, this.zzd, zzfVar, zzbpjVar, zziusVarZzh2, zzhabVar), false)}), null, null, null, null, null, null, null, false, false, false, false, null, null, false, this.zzr, null, null, null, null, null, false, 0L, 0L, 16744446, null);
        zzgnlVar.zzc();
        return new zzdiw(zzgnlVar, zzdizVar);
    }

    private final List zzf(String str, zzdjc zzdjcVar, Configuration configuration, VersionInfo versionInfo, long j, zzivl zzivlVar) {
        zzius zziusVarZzh = zzh(zzi(zzdjcVar), zzivg.zzd, versionInfo, configuration, j, zzivlVar);
        zzhab zzhabVar = this.zzo;
        zzbpj zzbpjVar = this.zzn;
        zzgnv zzgnvVar = new zzgnv(new zzdip(zzdjcVar, zzbpjVar, zziusVarZzh, zzhabVar), false);
        zzius zziusVarZzh2 = zzh(zzi(zzdjcVar), zzivg.zze, versionInfo, configuration, j, zzivlVar);
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzg;
        zzbmi zzbmiVar = this.zzd;
        zzdey zzdeyVar = this.zzc;
        return CollectionsKt.listOf((Object[]) new zzgnv[]{new zzgnv(new zzdim(str, zzdeyVar, zzdjcVar, zzfVar, zzbmiVar, zzbpjVar, zziusVarZzh2, zzhabVar), true), zzgnvVar, new zzgnv(new zzdiu(str, zzdeyVar, zzdjcVar, zzbmiVar, zzfVar, zzbpjVar, zzh(zzi(zzdjcVar), zzivg.zzf, versionInfo, configuration, j, zzivlVar), zzhabVar), false)});
    }

    private final List zzg(String str, zzdja zzdjaVar, Configuration configuration, VersionInfo versionInfo, long j, zzivl zzivlVar) {
        zzdks zzdksVar = this.zzf;
        zzdksVar.zzb();
        zzdnn zzdnnVar = new zzdnn(str, zzdksVar);
        int i = zzivd.zzd;
        zzius zziusVarZzh = zzh(i, zzivg.zzi, versionInfo, configuration, j, zzivlVar);
        zzhab zzhabVar = this.zzo;
        zzbpj zzbpjVar = this.zzn;
        zzdmg zzdmgVar = this.zzq;
        zzbmi zzbmiVar = this.zzd;
        zzgnv zzgnvVar = new zzgnv(new zzdms(str, zzdksVar, zzdjaVar, zzdmgVar, zzbmiVar, zzdnnVar, zzbpjVar, zziusVarZzh, zzhabVar), false);
        zzius zziusVarZzh2 = zzh(i, zzivg.zzj, versionInfo, configuration, j, zzivlVar);
        com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = this.zzg;
        Context context = this.zzl;
        zzbmh zzbmhVar = this.zze;
        return CollectionsKt.listOf((Object[]) new zzgnv[]{zzgnvVar, new zzgnv(new zzdnl(str, zzdksVar, zzdjaVar, zzdmgVar, this.zzm, zzbmiVar, zzbmhVar, zzdnnVar, zzfVar, context, zzbpjVar, zziusVarZzh2, zzhabVar), true), new zzgnv(new zzdmx(zzdksVar, zzdjaVar, zzbmhVar, zzdnnVar, zzbpjVar, zzh(i, zzivg.zzk, versionInfo, configuration, j, zzivlVar), zzhabVar), true), new zzgnv(new zzdmu(str, zzdjaVar, zzfVar, configuration, zzdnnVar, this.zzk, zzbpjVar, zzh(i, zzivg.zzl, versionInfo, configuration, j, zzivlVar), zzhabVar), false)});
    }

    private final zzius zzh(int i, int i2, VersionInfo versionInfo, Configuration configuration, long j, zzivl zzivlVar) {
        String buildFingerprint;
        zzius zziusVarZza = zzivh.zza();
        zziusVarZza.zza(configuration != null ? configuration.getCarrierId() : 0);
        zziusVarZza.zzg(i);
        zziusVarZza.zze(i2);
        if (versionInfo == null || (buildFingerprint = versionInfo.getBuildFingerprint()) == null) {
            buildFingerprint = "";
        }
        zziusVarZza.zzb(buildFingerprint);
        zzivi zziviVarZza = zzivm.zza();
        zziviVarZza.zza(j);
        zziviVarZza.zzb(zzivlVar);
        zzjjo zzjjoVarZzR = zziviVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zziusVarZza.zzc((zzivm) zzjjoVarZzR);
        Intrinsics.checkNotNullExpressionValue(zziusVarZza, "setSession(...)");
        return zziusVarZza;
    }

    private final int zzi(zzdjc zzdjcVar) {
        if (zzdjcVar instanceof zzdja) {
            return zzivd.zzd;
        }
        if (zzdjcVar instanceof zzdiz) {
            return zzivd.zzb;
        }
        if (zzdjcVar instanceof zzdjb) {
            return zzivd.zzc;
        }
        if (zzdjcVar instanceof zzdiy) {
            return zzivd.zze;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdix
    public final zzdiw zza(ProvisioningMethod method, String peerId, EsimDeviceInfo deviceInfo, VersionInfo versionInfo, zzivl entryPoint) {
        Configuration.Builder builder;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Configuration configurationZzb = this.zzg.zzb();
        Configuration configurationBuild = (configurationZzb == null || (builder = configurationZzb.toBuilder()) == null) ? null : builder.build();
        boolean z = false;
        if (configurationBuild == null) {
            String[] strArr = zzp;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("immutableConfig is null", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[z2 ? 1 : 0], sb.toString());
                    z = z2 ? 1 : 0;
                }
            }
        } else {
            String[] strArr2 = zzp;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                for (String str5 : StringsKt.chunked("Set immutableConfig as ".concat(String.valueOf(configurationBuild.getDisplayName())), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.d(strArr2[0], sb2.toString());
                }
            }
        }
        zzbhg zzbhgVar = this.zzr;
        long epochMilli = Instant.now().toEpochMilli();
        int i = zzdje.zza[method.ordinal()];
        if (i == 1) {
            return zzc(peerId, configurationBuild, versionInfo, epochMilli, entryPoint);
        }
        if (i == 2) {
            return zze(peerId, deviceInfo, configurationBuild, versionInfo, epochMilli, entryPoint);
        }
        if (i == 3) {
            return zzd(peerId, configurationBuild, versionInfo, epochMilli, entryPoint);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        zzdiy zzdiyVar = new zzdiy(null, 1, null);
        zzgnl zzgnlVar = new zzgnl(zzf(peerId, zzdiyVar, configurationBuild, versionInfo, epochMilli, entryPoint), null, null, null, null, null, null, null, false, false, false, false, null, null, false, zzbhgVar, null, null, null, null, null, false, 0L, 0L, 16744446, null);
        zzgnlVar.zzc();
        return new zzdiw(zzgnlVar, zzdiyVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdix
    public final zzdiw zzb(String peerId, String iccid, zzivl entryPoint) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        zzdja zzdjaVar = new zzdja(new com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzb(iccid), null, null, false, null, null, 62, null);
        zzgnl zzgnlVar = new zzgnl(zzg(peerId, zzdjaVar, null, null, Instant.now().toEpochMilli(), entryPoint), null, null, null, null, null, null, null, false, false, false, false, null, null, false, this.zzr, null, null, null, null, null, false, 0L, 0L, 16744446, null);
        zzgnlVar.zzc();
        return new zzdiw(zzgnlVar, zzdjaVar);
    }
}
