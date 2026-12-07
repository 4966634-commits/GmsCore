package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothServerSocket;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

@SuppressLint({"MissingPermission"})
/* loaded from: classes3.dex */
public final class zzftd {
    private static final zzfso zza = new zzfso(null);
    private static final String[] zzu = zzbni.zza(zzfwj.zza(), "[BTConnMgr]");
    private static final UUID zzv;
    private static final List zzw;
    private final BluetoothAdapter zzb;
    private final zzbmh zzc;
    private final Channel zzd;
    private final Channel zze;
    private final zzfsd zzf;
    private final zzfsg zzg;
    private final zzbib zzh;
    private final ISdkConfiguration zzi;
    private final zzbmy zzj;
    private final Map zzk;
    private final Channel zzl;
    private final ConcurrentHashMap zzm;
    private Job zzn;
    private Job zzo;
    private Job zzp;
    private Job zzq;
    private Job zzr;
    private final zzchb zzs;
    private final UUID zzt;

    static {
        UUID uuidFromString = UUID.fromString("fafbdd20-83f0-4389-addf-917ac9dae5b2");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        zzv = uuidFromString;
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.MINUTES;
        Duration durationM6211boximpl = Duration.m6211boximpl(DurationKt.toDuration(1, durationUnit));
        Duration durationM6211boximpl2 = Duration.m6211boximpl(DurationKt.toDuration(10, durationUnit));
        DurationUnit durationUnit2 = DurationUnit.HOURS;
        zzw = CollectionsKt.listOf((Object[]) new Duration[]{durationM6211boximpl, durationM6211boximpl2, Duration.m6211boximpl(DurationKt.toDuration(1, durationUnit2)), Duration.m6211boximpl(DurationKt.toDuration(24, durationUnit2)), Duration.m6211boximpl(Duration.INSTANCE.m6302getINFINITEUwyO8pc())});
    }

    public zzftd(BluetoothAdapter bluetoothAdapter, zzbmh ioDispatcher, Channel bluetoothEventChannel, Channel bluetoothDisconnectChannel, zzfsd networkConnectionManager, zzfsg psmGattManager, zzbib capabilityManager, zzbhg clock, ISdkConfiguration sdkConfiguration) {
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(bluetoothEventChannel, "bluetoothEventChannel");
        Intrinsics.checkNotNullParameter(bluetoothDisconnectChannel, "bluetoothDisconnectChannel");
        Intrinsics.checkNotNullParameter(networkConnectionManager, "networkConnectionManager");
        Intrinsics.checkNotNullParameter(psmGattManager, "psmGattManager");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        this.zzb = bluetoothAdapter;
        this.zzc = ioDispatcher;
        this.zzd = bluetoothEventChannel;
        this.zze = bluetoothDisconnectChannel;
        this.zzf = networkConnectionManager;
        this.zzg = psmGattManager;
        this.zzh = capabilityManager;
        this.zzi = sdkConfiguration;
        this.zzj = new zzbmy("Bluetooth Connection History", 0, false, zzfsn.zza, 6, null);
        this.zzk = new LinkedHashMap();
        this.zzl = ChannelKt.Channel$default(1, null, null, 6, null);
        this.zzm = new ConcurrentHashMap();
        Duration.Companion companion = Duration.INSTANCE;
        this.zzs = new zzchb(2, DurationKt.toDuration(1, DurationUnit.MINUTES), clock, null);
        this.zzt = sdkConfiguration.getProxyConfiguration().getServiceUuid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzD(SendChannel sendChannel, BluetoothServerSocket bluetoothServerSocket, String str, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new zzfsu(this, sendChannel, str, bluetoothServerSocket, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(29)
    public final Object zzE(SendChannel sendChannel, BluetoothServerSocket bluetoothServerSocket, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new zzfsr(this, bluetoothServerSocket, sendChannel, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BluetoothServerSocket zzF(String str, UUID uuid) throws Exception {
        do {
            int i = 1;
            try {
                String[] strArr = zzu;
                String str2 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(str.length() + 32 + String.valueOf(uuid).length());
                    sb.append("Listen for rfcomm via service: ");
                    sb.append(str);
                    sb.append(":");
                    sb.append(uuid);
                    for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                        String str4 = strArr[1];
                        Log.d(strArr[0], zzfsh.zzc(String.valueOf(str4).length(), true, str3, " ", str4));
                    }
                }
                BluetoothServerSocket bluetoothServerSocketListenUsingRfcommWithServiceRecord = this.zzb.listenUsingRfcommWithServiceRecord(str, uuid);
                Intrinsics.checkNotNullExpressionValue(bluetoothServerSocketListenUsingRfcommWithServiceRecord, "listenUsingRfcommWithServiceRecord(...)");
                return bluetoothServerSocketListenUsingRfcommWithServiceRecord;
            } catch (Exception e) {
                if (!(e instanceof IOException)) {
                    throw e;
                }
                IOException iOException = (IOException) e;
                String[] strArr2 = zzu;
                if (Log.isLoggable(strArr2[0], 5)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                    new StringBuilder(String.valueOf(uuid).length() + 41);
                    Objects.toString(uuid);
                    for (String str5 : StringsKt.chunked("Failed to listen on rfcomm server socket ".concat(String.valueOf(uuid)), length2)) {
                        String str6 = strArr2[i];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + i + String.valueOf(str5).length());
                        sb2.append(str6);
                        sb2.append(" ");
                        sb2.append(str5);
                        Log.w(strArr2[0], sb2.toString(), iOException);
                        i = 1;
                    }
                }
            }
        } while (!this.zzs.zzb());
        throw e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(29)
    public final BluetoothServerSocket zzG() throws Exception {
        do {
            try {
                String[] strArr = zzu;
                String str = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    for (String str2 : StringsKt.chunked("Listen for l2cap channel", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        Log.d(strArr[0], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                    }
                }
                BluetoothServerSocket bluetoothServerSocketListenUsingL2capChannel = this.zzb.listenUsingL2capChannel();
                Intrinsics.checkNotNullExpressionValue(bluetoothServerSocketListenUsingL2capChannel, "listenUsingL2capChannel(...)");
                return bluetoothServerSocketListenUsingL2capChannel;
            } catch (Exception e) {
                if (!(e instanceof IOException)) {
                    throw e;
                }
                IOException iOException = (IOException) e;
                String[] strArr2 = zzu;
                if (Log.isLoggable(strArr2[0], 5)) {
                    for (String str4 : StringsKt.chunked("Failed to listen on l2cap channel", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str5 = strArr2[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb.append(str5);
                        sb.append(" ");
                        sb.append(str4);
                        Log.w(strArr2[0], sb.toString(), iOException);
                    }
                }
            }
        } while (!this.zzs.zzb());
        throw e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzH(Channel channel, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new zzfsw(channel, this, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzI(ReceiveChannel receiveChannel, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new zzfsv(receiveChannel, this, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    private final void zzJ(zzbnc zzbncVar, long j, String str, zzbnn zzbnnVar) {
        zzbncVar.printf("%-9s %,11d %,13d %,15d %,15d %,15d\n", str.concat(":"), Long.valueOf(((zzbns) zzbnnVar.zza().get(0)).zzb(j)), Long.valueOf(((zzbns) zzbnnVar.zza().get(1)).zzb(j)), Long.valueOf(((zzbns) zzbnnVar.zza().get(2)).zzb(j)), Long.valueOf(((zzbns) zzbnnVar.zza().get(3)).zzb(j)), Long.valueOf(((zzbns) zzbnnVar.zza().get(4)).zzb(j)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzK(zzbnl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String[] strArr = zzu;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked(event.zzb(), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzL(Throwable th) {
        String[] strArr = zzu;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("produceBleSocket job complete", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzM(Throwable th) {
        String[] strArr = zzu;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("produceLegacyBluetoothSocket job complete", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzN(Throwable th) {
        String[] strArr = zzu;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("produceBluetoothSocket job complete", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzO(Throwable th) {
        String[] strArr = zzu;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("receiveBluetoothSocket job complete", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzP(Throwable th) {
        String[] strArr = zzu;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("receiveBluetoothDisconnectEvent job complete", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }

    public final void zza(CoroutineScope scope) {
        CoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter(scope, "scope");
        String[] strArr = zzu;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("start(...)", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        if (Build.VERSION.SDK_INT < 35 || !this.zzi.getProxyConfiguration().getEnableBleProxy()) {
            coroutineScope = scope;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, this.zzc.zza(), null, new zzfsz(this, null), 2, null);
        } else {
            coroutineScope = scope;
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, this.zzc.zza(), null, new zzfsy(this, null), 2, null);
            jobLaunch$default.invokeOnCompletion(zzfsi.zza);
            this.zzp = jobLaunch$default;
        }
        zzbmh zzbmhVar = this.zzc;
        Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, zzbmhVar.zza(), null, new zzfta(this, null), 2, null);
        jobLaunch$default2.invokeOnCompletion(zzfsj.zza);
        this.zzo = jobLaunch$default2;
        Job jobLaunch$default3 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, zzbmhVar.zza(), null, new zzftb(this, null), 2, null);
        jobLaunch$default3.invokeOnCompletion(zzfsk.zza);
        this.zzn = jobLaunch$default3;
        Job jobLaunch$default4 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzftc(this, null), 3, null);
        jobLaunch$default4.invokeOnCompletion(zzfsl.zza);
        this.zzq = jobLaunch$default4;
        Job jobLaunch$default5 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzfsx(this, null), 3, null);
        jobLaunch$default5.invokeOnCompletion(zzfsm.zza);
        this.zzr = jobLaunch$default5;
    }

    public final void zzb(zzbnc ipw) throws Throwable {
        zzbnc zzbncVar;
        zzbnc zzbncVar2;
        Intrinsics.checkNotNullParameter(ipw, "ipw");
        ipw.println("=== BluetoothConnectionManager ===");
        UUID uuid = this.zzt;
        new StringBuilder(String.valueOf(uuid).length() + 9);
        Objects.toString(uuid);
        ipw.println("Service: ".concat(String.valueOf(uuid)));
        Job job = this.zzo;
        ipw.println("produceLegacyRfcommSocketJob: ".concat(String.valueOf(job != null ? zzbmb.zzb(job) : null)));
        Job job2 = this.zzn;
        ipw.println("produceRfcommSocketJob: ".concat(String.valueOf(job2 != null ? zzbmb.zzb(job2) : null)));
        Job job3 = this.zzq;
        ipw.println("receiveBluetoothSocketJob: ".concat(String.valueOf(job3 != null ? zzbmb.zzb(job3) : null)));
        Job job4 = this.zzr;
        ipw.println("receiveBluetoothDisconnectEventJob: ".concat(String.valueOf(job4 != null ? zzbmb.zzb(job4) : null)));
        Job job5 = this.zzp;
        if (job5 != null) {
            ipw.println("produceBleSocketJob: ".concat(zzbmb.zzb(job5)));
        }
        int size = this.zzm.size();
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 13);
        sb.append("Connections: ");
        sb.append(size);
        ipw.println(sb.toString());
        ipw.write(10);
        ipw.zzb(ipw.zza() + 1);
        try {
            this.zzj.zzb(ipw);
            ipw.zzb(ipw.zza() - 1);
            ipw.write(10);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ipw.println("Transfer stats (bytes):");
            ipw.zzb(ipw.zza() + 1);
            try {
                ipw.zzb(ipw.zza() + 1);
                try {
                    try {
                        List list = zzw;
                        ipw.printf("%-9s %11s %13s %15s %15s %15s\n", "", list.get(0), list.get(1), list.get(2), list.get(3), "Total");
                        ipw.zzb(ipw.zza() - 1);
                        for (Map.Entry entry : this.zzk.entrySet()) {
                            String str = (String) entry.getKey();
                            zzfwe zzfweVar = (zzfwe) entry.getValue();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1);
                            sb2.append(str);
                            sb2.append(":");
                            ipw.println(sb2.toString());
                            ipw.zzb(ipw.zza() + 1);
                            try {
                                zzbnn zzbnnVarZzb = zzfweVar.zzb();
                                zzbnn zzbnnVarZza = zzfweVar.zza();
                                zzftd zzftdVar = this;
                                zzbncVar2 = ipw;
                                try {
                                    zzftdVar.zzJ(zzbncVar2, jElapsedRealtime, "Upload", zzbnnVarZzb);
                                    zzftdVar.zzJ(zzbncVar2, jElapsedRealtime, "Download", zzbnnVarZza);
                                    zzbncVar2.zzb(zzbncVar2.zza() - 1);
                                    this = zzftdVar;
                                    ipw = zzbncVar2;
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    zzbncVar2.zzb(zzbncVar2.zza() - 1);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                zzbncVar2 = ipw;
                            }
                        }
                        ipw.zzb(r5.zza() - 1);
                    } finally {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    zzbncVar.zzb(zzbncVar.zza() - 1);
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                zzbncVar = ipw;
            }
        } finally {
        }
    }
}
