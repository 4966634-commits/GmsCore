package com.google.android.gms.internal.wear_companion;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.provisioning.fi.FetchActivationCodeStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.common.util.concurrent.f;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.il1;
import com.oplus.aiunit.vision.mpc;
import com.oplus.aiunit.vision.n8b;
import io.grpc.stub.ClientCalls;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@TargetApi(28)
/* loaded from: classes3.dex */
public final class zzdjk extends FetchActivationCodeStep {
    public static final zzdjh zza = new zzdjh(null);
    private static final String[] zzt = zzbni.zza(zzdgx.zzd(), "[FiFetchActivationStep]");
    private final /* synthetic */ zzdgw zzb;
    private final TelephonyManager zzc;
    private final PackageManager zzd;
    private final Executor zze;
    private final Application zzf;
    private final EsimDeviceInfo zzg;
    private final zzdiz zzh;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzi;
    private final zzbpj zzj;
    private final zzius zzk;
    private final zzhab zzl;
    private StepCompletionProvider zzm;
    private final Object zzn;
    private n8b zzo;
    private zzbpi zzp;

    @GuardedBy("statusLock")
    private final zzbpg zzq;
    private final ValueStream zzr;
    private final zzdjj zzs;
    private final zzdjl zzu;

    public zzdjk(TelephonyManager telephonyManager, PackageManager packageManager, Executor executor, Application application, EsimDeviceInfo esimDeviceInfo, zzdiz provisioningState, zzdjl fiEsimServiceProvider, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfigurationProvider, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(esimDeviceInfo, "esimDeviceInfo");
        Intrinsics.checkNotNullParameter(provisioningState, "provisioningState");
        Intrinsics.checkNotNullParameter(fiEsimServiceProvider, "fiEsimServiceProvider");
        Intrinsics.checkNotNullParameter(carrierConfigurationProvider, "carrierConfigurationProvider");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = telephonyManager;
        this.zzd = packageManager;
        this.zze = executor;
        this.zzf = application;
        this.zzg = esimDeviceInfo;
        this.zzh = provisioningState;
        this.zzu = fiEsimServiceProvider;
        this.zzi = carrierConfigurationProvider;
        this.zzj = zzbpjVar;
        this.zzk = cwEsimBuilder;
        this.zzl = stepCounterFactory;
        this.zzn = new Object();
        zzbpg zzbpgVar = new zzbpg(FetchActivationCodeStep.Status.NOT_STARTED);
        this.zzq = zzbpgVar;
        this.zzr = zzbpgVar.zzc();
        this.zzs = new zzdjj(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf(FetchActivationCodeStep.Status status) {
        synchronized (this.zzn) {
            this.zzq.zzb(status);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.fi.FetchActivationCodeStep
    public final void abort() {
        StepCompletionProvider stepCompletionProvider = this.zzm;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.abortSetup();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.fi.FetchActivationCodeStep
    public final void finish() {
        StepCompletionProvider stepCompletionProvider = this.zzm;
        StepCompletionProvider stepCompletionProvider2 = null;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (stepCompletionProvider.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzm;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider2 = stepCompletionProvider3;
            }
            stepCompletionProvider2.finish();
            return;
        }
        String[] strArr = zzt;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("StepCompletionProvider is already invalidated", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.fi.FetchActivationCodeStep
    public final ValueStream<FetchActivationCodeStep.Status> getStatus() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzbpj zzbpjVar = this.zzj;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, zzb(), 0L, 4, null);
        }
        this.zzp = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzh, zzb()) : null;
        this.zzm = stepCompletionProvider;
        Application application = this.zzf;
        mpc.b().h(new zzizw(application, this.zze));
        String strZzA = this.zzi.zzA();
        Intent intent = new Intent("com.google.android.libraries.wear.companion.esim.action.BIND_WEAR_ESIM_PROVISIONING_SERVICE");
        intent.setPackage(strZzA);
        n8b n8bVarA = il1.f(intent.toUri(2), application).h(zzizy.zza(application)).a();
        Intrinsics.checkNotNullExpressionValue(n8bVarA, "build(...)");
        this.zzo = n8bVarA;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzbpj zzbpjVar = this.zzj;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, zzb(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzp;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
        n8b n8bVar = this.zzo;
        if (n8bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("managedChannel");
            n8bVar = null;
        }
        n8bVar.h();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.fi.FetchActivationCodeStep
    public final void startFetchingActivationCode() {
        String[] strArr = zzt;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Start fetching activation code from Fi service", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzf(FetchActivationCodeStep.Status.IN_PROGRESS);
        n8b channel = this.zzo;
        if (channel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("managedChannel");
            channel = null;
        }
        zzddm zzddmVarZza = zzddn.zza();
        zzddmVarZza.zza("RVC");
        zzddmVarZza.zzb(28);
        zzjjo zzjjoVarZzR = zzddmVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        zzddn zzddnVar = (zzddn) zzjjoVarZzR;
        EsimDeviceInfo esimDeviceInfo = this.zzg;
        String manufacturer = esimDeviceInfo.getManufacturer().length() == 0 ? "Android" : esimDeviceInfo.getManufacturer();
        String model = esimDeviceInfo.getModel().length() == 0 ? "wear3" : esimDeviceInfo.getModel();
        zzddp zzddpVarZza = zzddq.zza();
        zzddpVarZza.zzb("wear3");
        zzddpVarZza.zze("Android");
        zzddpVarZza.zzc("wear3");
        zzddpVarZza.zza(manufacturer);
        zzddpVarZza.zzd(model);
        zzjjo zzjjoVarZzR2 = zzddpVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
        String imei = esimDeviceInfo.getImei();
        zzdds zzddsVarZza = zzddt.zza();
        zzddsVarZza.zzc(zzddnVar);
        PackageManager packageManager = this.zzd;
        Application application = this.zzf;
        zzdeb zzdebVarZza = zzdec.zza();
        zzdebVarZza.zza(packageManager.getPackageInfo(application.getPackageName(), 0).versionCode);
        zzddsVarZza.zzd(zzdebVarZza);
        zzddsVarZza.zzb((zzddq) zzjjoVarZzR2);
        zzddsVarZza.zza(imei);
        zzjjo zzjjoVarZzR3 = zzddsVarZza.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR3, "build(...)");
        zzddt provisionDeviceRequest = (zzddt) zzjjoVarZzR3;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(provisionDeviceRequest, "provisionDeviceRequest");
        zzdee zzdeeVarZzb = zzdef.zzb(channel);
        Intrinsics.checkNotNullExpressionValue(zzdeeVarZzb, "newFutureStub(...)");
        dwa dwaVarC = ClientCalls.c(zzdeeVarZzb.getChannel().c(zzdef.zza(), zzdeeVarZzb.getCallOptions()), provisionDeviceRequest);
        Intrinsics.checkNotNullExpressionValue(dwaVarC, "provisionDevice(...)");
        f.a(dwaVarC, this.zzs, this.zze);
    }

    public final String toString() {
        return "FetchActivationCodeStep";
    }

    public final zzdiz zza() {
        return this.zzh;
    }

    public final zziys zzb() {
        zzius zziusVar = this.zzk;
        zziun zziunVarZzc = zziys.zzc();
        zziunVarZzc.zzg((zzivh) zziusVar.zzR());
        zzjjo zzjjoVarZzR = zziunVarZzc.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (zziys) zzjjoVarZzR;
    }
}
