package com.google.android.libraries.wear.companion.proxy.service;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbmy;
import com.google.android.gms.internal.wear_companion.zzbmz;
import com.google.android.gms.internal.wear_companion.zzbnc;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbnl;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzbza;
import com.google.android.gms.internal.wear_companion.zzbzb;
import com.google.android.gms.internal.wear_companion.zzcje;
import com.google.android.gms.internal.wear_companion.zzcom;
import com.google.android.gms.internal.wear_companion.zzdbp;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzdtu;
import com.google.android.gms.internal.wear_companion.zzdtv;
import com.google.android.gms.internal.wear_companion.zzfse;
import com.google.android.gms.internal.wear_companion.zzfwj;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.android.libraries.wear.companion.watch.impl.zzbr;
import com.heytap.sporthealth.blib.Consistents;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003z{|B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J)\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001aH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0001¢\u0006\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R$\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u001b0/j\u0002`00.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R(\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b4\u00105\u0012\u0004\b:\u0010\u0003\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010_\u001a\u00020^8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\be\u0010`\u001a\u0004\bf\u0010b\"\u0004\bg\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010x\u001a\u00060wR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006}"}, d2 = {"Lcom/google/android/libraries/wear/companion/proxy/service/WearProxyService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "onDestroy", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "onUnbind", "(Landroid/content/Intent;)Z", "onRebind", "(Landroid/content/Intent;)V", "Ljava/io/FileDescriptor;", "fd", "Ljava/io/PrintWriter;", "writer", "", "", "args", "dump", "(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V", "updateState", "scheduleShutdown", "cancelShutdown", "Lcom/google/android/libraries/wear/companion/common/telemetry/mobile/counters/proxyservice/ProxyServiceCounter;", "startCounter", "logStart", "(Lcom/google/android/libraries/wear/companion/common/telemetry/mobile/counters/proxyservice/ProxyServiceCounter;)V", "Landroid/content/Context;", "context", "attachBaseContextForTest$java_com_google_android_libraries_wear_companion_proxy_service_service", "(Landroid/content/Context;)V", "attachBaseContextForTest", "Lcom/google/android/libraries/wear/companion/dumplogger/LoggerWithDump;", "log", "Lcom/google/android/libraries/wear/companion/dumplogger/LoggerWithDump;", "Lcom/google/android/libraries/wear/common/logging/EventHistory;", "Lcom/google/android/libraries/wear/common/logging/ValueEvent;", "Lcom/google/android/libraries/wear/common/logging/StringEvent;", "eventLog", "Lcom/google/android/libraries/wear/common/logging/EventHistory;", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "getDispatcher$annotations", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "eventLogger", "Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "getEventLogger", "()Lcom/google/android/libraries/wear/common/telemetry/EventLogger;", "setEventLogger", "(Lcom/google/android/libraries/wear/common/telemetry/EventLogger;)V", "Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;", "featureFlags", "Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;", "getFeatureFlags", "()Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;", "setFeatureFlags", "(Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;)V", "Lcom/google/android/libraries/wear/companion/bluetooth/BluetoothStatusMonitor;", "bluetoothStatusMonitor", "Lcom/google/android/libraries/wear/companion/bluetooth/BluetoothStatusMonitor;", "getBluetoothStatusMonitor", "()Lcom/google/android/libraries/wear/companion/bluetooth/BluetoothStatusMonitor;", "setBluetoothStatusMonitor", "(Lcom/google/android/libraries/wear/companion/bluetooth/BluetoothStatusMonitor;)V", "Lcom/google/android/libraries/wear/companion/proxy/ProxyServiceManager;", "proxyServiceManager", "Lcom/google/android/libraries/wear/companion/proxy/ProxyServiceManager;", "getProxyServiceManager", "()Lcom/google/android/libraries/wear/companion/proxy/ProxyServiceManager;", "setProxyServiceManager", "(Lcom/google/android/libraries/wear/companion/proxy/ProxyServiceManager;)V", "Lcom/google/android/libraries/wear/companion/watch/impl/WatchApiImpl;", "watchApi", "Lcom/google/android/libraries/wear/companion/watch/impl/WatchApiImpl;", "getWatchApi", "()Lcom/google/android/libraries/wear/companion/watch/impl/WatchApiImpl;", "setWatchApi", "(Lcom/google/android/libraries/wear/companion/watch/impl/WatchApiImpl;)V", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "bluetoothSubscription", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "getBluetoothSubscription", "()Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "setBluetoothSubscription", "(Lcom/google/android/libraries/wear/common/stream/StreamDisposable;)V", "watchApiSubscription", "getWatchApiSubscription", "setWatchApiSubscription", "Lkotlinx/coroutines/Job;", "shutdownJob", "Lkotlinx/coroutines/Job;", "Lcom/google/android/libraries/wear/companion/bluetooth/BluetoothStatus;", "bluetoothStatus", "Lcom/google/android/libraries/wear/companion/bluetooth/BluetoothStatus;", "numPairedWatches", "I", "getNumPairedWatchesString", "()Ljava/lang/String;", "numPairedWatchesString", "setupActive", "Z", "lastStartId", "Ljava/lang/Integer;", "Lcom/google/android/libraries/wear/companion/proxy/service/WearProxyService$ProxyBinder;", "binder", "Lcom/google/android/libraries/wear/companion/proxy/service/WearProxyService$ProxyBinder;", "ProxyBinder", "Subcomponent", "Companion", "java.com.google.android.libraries.wear.companion.proxy.service_service"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"MissingPermission"})
/* loaded from: classes4.dex */
public final class WearProxyService extends Service {
    public static final zza zza = new zza(null);
    private static final String[] zzr = zzbni.zza(zzfwj.zza(), "[Service]v6.1.9-eap01");
    private static final long zzs;
    private static final zzz zzt;
    public CoroutineDispatcher zzb;
    public zzbpj zzc;
    public zzbzb zzd;
    public zzfse zze;
    public zzbr zzf;
    public StreamDisposable zzg;
    public StreamDisposable zzh;
    public zzdrl zzi;
    private zzdbp zzj;
    private Job zzl;
    private zzbza zzm;
    private boolean zzo;
    private Integer zzp;
    private final zzbmy zzk = new zzbmy("Proxy State History", 0, true, new Function1() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzu
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Object invoke(Object obj) {
            return WearProxyService.zzg(this.zza, (zzbnl) obj);
        }
    }, 2, null);
    private int zzn = -1;
    private final zzb zzq = new zzb(this);

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzs = DurationKt.toDuration(5, DurationUnit.MINUTES);
        zzt = new zzz();
    }

    public static /* synthetic */ Unit zzg(WearProxyService wearProxyService, final zzbnl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        zzdbp zzdbpVar = wearProxyService.zzj;
        if (zzdbpVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("log");
            zzdbpVar = null;
        }
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzi
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zza zzaVar = WearProxyService.zza;
                return "Proxy state: ".concat(String.valueOf(event.zzb()));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzh(final WearProxyService wearProxyService, Result result) {
        Object zza2 = result.getZza();
        zzdbp zzdbpVar = null;
        if (Result.m4803isSuccessimpl(zza2)) {
            final List list = (List) zza2;
            zzdbp zzdbpVar2 = wearProxyService.zzj;
            if (zzdbpVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("log");
                zzdbpVar2 = null;
            }
            zzdbpVar2.zzi(new Function0() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzj
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return WearProxyService.zzl(this.zza, list);
                }
            });
            wearProxyService.zzn = list.size();
            wearProxyService.zzm();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
        if (objM4798errorOrNullimpl != null) {
            final WatchApi.PairedWatchesError pairedWatchesError = (WatchApi.PairedWatchesError) objM4798errorOrNullimpl;
            zzdbp zzdbpVar3 = wearProxyService.zzj;
            if (zzdbpVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("log");
            } else {
                zzdbpVar = zzdbpVar3;
            }
            zzdbpVar.zze(new Function0() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzk
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zza zzaVar = WearProxyService.zza;
                    WatchApi.PairedWatchesError pairedWatchesError2 = pairedWatchesError;
                    new StringBuilder(pairedWatchesError2.toString().length() + 29);
                    pairedWatchesError2.toString();
                    return "Couldn't get watches, error: ".concat(pairedWatchesError2.toString());
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String zzj(WearProxyService wearProxyService, boolean z) {
        boolean z2 = wearProxyService.zzo;
        StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 32 + String.valueOf(z).length());
        sb.append("Setup active status changed ");
        sb.append(z2);
        sb.append(" -> ");
        sb.append(z);
        return sb.toString();
    }

    public static /* synthetic */ String zzl(WearProxyService wearProxyService, List list) {
        int i = wearProxyService.zzn;
        int size = list.size();
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26 + String.valueOf(size).length());
        sb.append("Paired watches change ");
        sb.append(i);
        sb.append(" -> ");
        sb.append(size);
        return sb.toString();
    }

    private final void zzm() {
        String str;
        int i;
        boolean z = false;
        if (this.zzo) {
            zzn();
            str = "setup active";
        } else {
            int i2 = this.zzn;
            if (i2 == -1) {
                return;
            }
            if (i2 == 0) {
                zzbmz.zza(this.zzk, "WILL STOP - no paired watches");
                Job job = this.zzl;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
                this.zzl = completableJobJob$default;
                CoroutineDispatcher coroutineDispatcher = this.zzb;
                if (coroutineDispatcher == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
                    coroutineDispatcher = null;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(completableJobJob$default)), null, null, new zzx(this, null), 3, null);
                str = null;
                z = true;
            } else {
                zzn();
                str = "there are paired watches";
            }
        }
        zzbza zzbzaVar = this.zzm;
        if (zzbzaVar == null || (i = zzv.zza[zzbzaVar.ordinal()]) == -1) {
            return;
        }
        if (i != 1) {
            zzbmz.zza(this.zzk, "STOPPED - bluetooth disabled");
            zzb().zzb();
        } else {
            if (z) {
                return;
            }
            zzbmz.zza(this.zzk, "STARTED - ".concat(String.valueOf(str)));
            zzb().zza();
        }
    }

    private final void zzn() {
        if (this.zzl == null) {
            return;
        }
        zzdbp zzdbpVar = this.zzj;
        if (zzdbpVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("log");
            zzdbpVar = null;
        }
        zzdbpVar.zzi(zzf.zza);
        Job job = this.zzl;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzl = null;
    }

    private final void zzo(final zzcom zzcomVar) {
        zzdbp zzdbpVar = this.zzj;
        if (zzdbpVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("log");
            zzdbpVar = null;
        }
        zzdbpVar.zzi(new Function0() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzg
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zza zzaVar = WearProxyService.zza;
                zzcom zzcomVar2 = zzcomVar;
                new StringBuilder(String.valueOf(zzcomVar2).length() + 15);
                Objects.toString(zzcomVar2);
                return "Proxy started: ".concat(String.valueOf(zzcomVar2));
            }
        });
        if (this.zzc != null) {
            zzbpj.zzb(zza(), zzcomVar, null, 0L, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzp(WearProxyService wearProxyService, zzbza it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String[] strArr = zzr;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            zzbza zzbzaVar = wearProxyService.zzm;
            StringBuilder sb = new StringBuilder(String.valueOf(zzbzaVar).length() + 27 + String.valueOf(it).length());
            sb.append("Bluetooth state change ");
            sb.append(zzbzaVar);
            sb.append(" -> ");
            sb.append(it);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        wearProxyService.zzm = it;
        wearProxyService.zzm();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzq(String[] strArr) {
        String strJoinToString$default = ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        StringBuilder sb = new StringBuilder(String.valueOf(strJoinToString$default).length() + 6);
        sb.append("dump(");
        sb.append(strJoinToString$default);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fd, PrintWriter writer, final String[] args) throws IOException {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(args, "args");
        zzdbp zzdbpVar = this.zzj;
        if (zzdbpVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("log");
            zzdbpVar = null;
        }
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzh
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return WearProxyService.zzq(args);
            }
        });
        zzbnc zzbncVar = new zzbnc(writer, null, 0, 100, 6, null);
        zzbncVar.println("========== WearProxyService ==========");
        zzdtu.zza(zzbncVar);
        zzbza zzbzaVar = this.zzm;
        StringBuilder sb = new StringBuilder(String.valueOf(zzbzaVar).length() + 18);
        sb.append("bluetoothStatus=");
        sb.append(zzbzaVar);
        sb.append(Consistents.SPLIT_DOS);
        zzbncVar.print(sb.toString());
        int i = this.zzn;
        String strValueOf = i == -1 ? "UNINITIALIZED" : String.valueOf(i);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 19);
        sb2.append("numPairedWatches=");
        sb2.append(strValueOf);
        sb2.append(Consistents.SPLIT_DOS);
        zzbncVar.print(sb2.toString());
        boolean z = this.zzo;
        StringBuilder sb3 = new StringBuilder(String.valueOf(z).length() + 14);
        sb3.append("setupActive=");
        sb3.append(z);
        sb3.append(Consistents.SPLIT_DOS);
        zzbncVar.print(sb3.toString());
        boolean z2 = this.zzl != null;
        StringBuilder sb4 = new StringBuilder(String.valueOf(z2).length() + 21);
        sb4.append("shutdownJobScheduled=");
        sb4.append(z2);
        zzbncVar.println(sb4.toString());
        zzbncVar.write(10);
        zzbncVar.zzb(zzbncVar.zza() + 1);
        try {
            this.zzk.zzb(zzbncVar);
            zzbncVar.write(10);
            zzb().zzc(zzbncVar);
        } finally {
            zzbncVar.zzb(zzbncVar.zza() - 1);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        zzdbp zzdbpVar = this.zzj;
        if (zzdbpVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("log");
            zzdbpVar = null;
        }
        zzdbpVar.zzg(zzr.zza);
        if (this.zzp == null) {
            this.zzp = -1;
            zzo(zzcom.zzd);
        }
        zzm();
        zza.zza(this, zza(), zzcom.zzd);
        return this.zzq;
    }

    @Override // android.app.Service
    public final void onCreate() {
        zzdss zzdssVar;
        String[] logger = zzr;
        Intrinsics.checkNotNullParameter(logger, "logger");
        zzdbp zzdbpVar = new zzdbp(logger[0], logger[1]);
        this.zzj = zzdbpVar;
        zzdbpVar.zzg(zze.zza);
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(WearProxyService.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        zzbpj.zzb(zza(), zzcom.zza, null, 0L, 6, null);
        zzbzb zzbzbVar = null;
        if (zzcje.zza()) {
            zzdbp zzdbpVar2 = this.zzj;
            if (zzdbpVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("log");
                zzdbpVar2 = null;
            }
            zzdbpVar2.zza("[Service]v6.1.9-eap01:".concat(String.valueOf(zzdtv.zza.zza())));
            zzdbp zzdbpVar3 = this.zzj;
            if (zzdbpVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("log");
                zzdbpVar3 = null;
            }
            zzdbpVar3.zzc(zzn.zza);
            zzbmz.zza(this.zzk, "WORK PROFILE - we're running in the work profile!");
            zzbpj.zzb(zza(), zzcom.zzb, null, 0L, 6, null);
        }
        zzbmz.zza(this.zzk, "INITIALIZING");
        zzbr zzbrVar = this.zzf;
        if (zzbrVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchApi");
            zzbrVar = null;
        }
        StreamDisposable streamDisposableSubscribe = zzbrVar.getPairedWatches().subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzl
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return WearProxyService.zzh(this.zza, (Result) obj);
            }
        });
        Intrinsics.checkNotNullParameter(streamDisposableSubscribe, "<set-?>");
        this.zzh = streamDisposableSubscribe;
        zzbzb zzbzbVar2 = this.zzd;
        if (zzbzbVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bluetoothStatusMonitor");
        } else {
            zzbzbVar = zzbzbVar2;
        }
        StreamDisposable streamDisposableSubscribe2 = zzbzbVar.zza().subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzm
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return WearProxyService.zzp(this.zza, (zzbza) obj);
            }
        });
        Intrinsics.checkNotNullParameter(streamDisposableSubscribe2, "<set-?>");
        this.zzg = streamDisposableSubscribe2;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        zzdbp zzdbpVar = this.zzj;
        StreamDisposable streamDisposable = null;
        if (zzdbpVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("log");
            zzdbpVar = null;
        }
        zzdbpVar.zzg(zzo.zza);
        StreamDisposable streamDisposable2 = this.zzg;
        if (streamDisposable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bluetoothSubscription");
            streamDisposable2 = null;
        }
        streamDisposable2.dispose();
        StreamDisposable streamDisposable3 = this.zzh;
        if (streamDisposable3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchApiSubscription");
        } else {
            streamDisposable = streamDisposable3;
        }
        streamDisposable.dispose();
        zzb().zzb();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        zzdbp zzdbpVar = this.zzj;
        if (zzdbpVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("log");
            zzdbpVar = null;
        }
        zzdbpVar.zzg(zzt.zza);
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int flags, int startId) {
        final zzcom zzcomVar;
        Object serializable;
        String[] strArr = zzr;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            Integer num = this.zzp;
            StringBuilder sb = new StringBuilder(String.valueOf(startId).length() + 19 + String.valueOf(num).length());
            sb.append("onStartCommand: ");
            sb.append(startId);
            sb.append(" / ");
            sb.append(num);
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        zzdbp zzdbpVar = null;
        if (intent == null) {
            zzcomVar = zzcom.zzg;
        } else {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                zzcomVar = null;
            } else if (intent.hasExtra("SETUP_ACTIVE")) {
                final boolean z = extras.getBoolean("SETUP_ACTIVE");
                zzdbp zzdbpVar2 = this.zzj;
                if (zzdbpVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("log");
                    zzdbpVar2 = null;
                }
                zzdbpVar2.zzg(new Function0() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzp
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return WearProxyService.zzj(this.zza, z);
                    }
                });
                this.zzo = z;
                zzcomVar = zzcom.zze;
            } else {
                if (Build.VERSION.SDK_INT >= 34) {
                    serializable = extras.getSerializable("START_COUNTER", zzcom.class);
                } else {
                    Object serializable2 = extras.getSerializable("START_COUNTER");
                    if (true != (serializable2 instanceof zzcom)) {
                        serializable2 = null;
                    }
                    serializable = (zzcom) serializable2;
                }
                zzcomVar = (zzcom) serializable;
            }
        }
        if (zzcomVar == null) {
            zzcomVar = zzcom.zzi;
        }
        if (this.zzp == null) {
            zzo(zzcomVar);
        } else {
            zzdbp zzdbpVar3 = this.zzj;
            if (zzdbpVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("log");
            } else {
                zzdbpVar = zzdbpVar3;
            }
            zzdbpVar.zzj(new Function0() { // from class: com.google.android.libraries.wear.companion.proxy.service.zzq
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zza zzaVar = WearProxyService.zza;
                    zzcom zzcomVar2 = zzcomVar;
                    new StringBuilder(String.valueOf(zzcomVar2).length() + 23);
                    Objects.toString(zzcomVar2);
                    return "Proxy already running: ".concat(String.valueOf(zzcomVar2));
                }
            });
        }
        this.zzp = Integer.valueOf(startId);
        if (this.zzi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureFlags");
        }
        String str4 = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
            for (String str5 : StringsKt.chunked("Watchdog disabled. Not starting.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str6 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb3.append(str6);
                sb3.append(" ");
                sb3.append(str5);
                Log.d(strArr[0], sb3.toString());
            }
        }
        zzm();
        return 1;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        zzdbp zzdbpVar = this.zzj;
        if (zzdbpVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("log");
            zzdbpVar = null;
        }
        zzdbpVar.zzg(zzs.zza);
        return true;
    }

    public final zzbpj zza() {
        zzbpj zzbpjVar = this.zzc;
        if (zzbpjVar != null) {
            return zzbpjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventLogger");
        return null;
    }

    public final zzfse zzb() {
        zzfse zzfseVar = this.zze;
        if (zzfseVar != null) {
            return zzfseVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("proxyServiceManager");
        return null;
    }
}
