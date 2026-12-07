package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes3.dex */
public final class zzftv implements zzfse {
    private static final zzfto zza = new zzfto(null);
    private static final String[] zzm = zzbni.zza(zzfwj.zza(), "[Manager]");
    private static final long zzn;
    private final zzftd zzb;
    private final zzftm zzc;
    private final zzbmc zzd;
    private final zzbmy zze;
    private final zzchb zzf;
    private final zzcha zzg;
    private CompletableJob zzh;
    private Job zzi;
    private Job zzj;
    private final Object zzk;
    private zzftp zzl;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzn = DurationKt.toDuration(10, DurationUnit.MINUTES);
    }

    public zzftv(zzftd bluetoothConnectionManager, zzftm networkConnectionManager, zzbmc defaultCoroutineDispatcher, zzbhg clock) {
        Intrinsics.checkNotNullParameter(bluetoothConnectionManager, "bluetoothConnectionManager");
        Intrinsics.checkNotNullParameter(networkConnectionManager, "networkConnectionManager");
        Intrinsics.checkNotNullParameter(defaultCoroutineDispatcher, "defaultCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zzb = bluetoothConnectionManager;
        this.zzc = networkConnectionManager;
        this.zzd = defaultCoroutineDispatcher;
        this.zze = new zzbmy("State History", 0, true, null, 10, null);
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.MINUTES;
        this.zzf = new zzchb(5, DurationKt.toDuration(2, durationUnit), clock, null);
        this.zzg = new zzcha(DurationKt.toDuration(1, durationUnit), DurationKt.toDuration(75, durationUnit), 2.0d, null);
        this.zzk = new Object();
        this.zzl = zzftp.zza;
    }

    public static final /* synthetic */ void zzk(zzftv zzftvVar, long j) {
        Job job = zzftvVar.zzi;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        zzftvVar.zzi = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzftvVar.zzd.zza().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null))), null, null, new zzfts(j, zzftvVar, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzn(zzftp zzftpVar) {
        this.zzl = zzftpVar;
        zzbmz.zza(this.zze, zzftpVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:5:0x0008, B:12:0x0027, B:13:0x002c, B:16:0x0030, B:18:0x003a, B:21:0x0045, B:22:0x005e, B:24:0x0064, B:25:0x007e, B:41:0x012e, B:19:0x003f, B:26:0x0083, B:28:0x008e, B:29:0x00c0, B:31:0x00c6, B:32:0x00e0, B:34:0x00ea, B:37:0x00f5, B:38:0x010e, B:40:0x0114, B:35:0x00ef), top: B:46:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzo(Throwable th) {
        String[] strArr;
        synchronized (this.zzk) {
            try {
                this.zzh = null;
                zzftp zzftpVar = this.zzl;
                zzn(zzftp.zza);
                int i = zzftq.zza[zzftpVar.ordinal()];
                if (i == 1) {
                    String[] strArr2 = zzm;
                    String str = strArr2[0];
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        for (String str2 : StringsKt.chunked("...proxy stopped.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str3 = strArr2[1];
                            Log.d(strArr2[0], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                        }
                    }
                } else if (i == 2) {
                    strArr = zzm;
                    if (Log.isLoggable(strArr[0], 5)) {
                        int length = (4063 - strArr[1].length()) - strArr[0].length();
                        zzftp zzftpVar2 = this.zzl;
                        StringBuilder sb = new StringBuilder(String.valueOf(zzftpVar2).length() + 33);
                        sb.append("Unexpected state while stopping: ");
                        sb.append(zzftpVar2);
                        for (String str4 : StringsKt.chunked(sb.toString(), length)) {
                            String str5 = strArr[1];
                            Log.w(strArr[0], zzfsh.zzc(String.valueOf(str5).length(), true, str4, " ", str5));
                        }
                    }
                } else if (i == 3) {
                    String[] strArr3 = zzm;
                    String str6 = strArr3[0];
                    if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
                        for (String str7 : StringsKt.chunked("...restarting proxy...", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                            String str8 = strArr3[1];
                            Log.d(strArr3[0], zzfsh.zzc(String.valueOf(str8).length(), true, str7, " ", str8));
                        }
                    }
                    zza();
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strArr = zzm;
                    if (Log.isLoggable(strArr[0], 5)) {
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfse
    public final void zza() {
        synchronized (this.zzk) {
            try {
                int i = zzftq.zza[this.zzl.ordinal()];
                if (i == 1) {
                    String[] strArr = zzm;
                    String str = strArr[0];
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        for (String str2 : StringsKt.chunked("Triggering proxy restart...", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str3 = strArr[1];
                            Log.d(strArr[0], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                        }
                    }
                    zzn(zzftp.zzd);
                } else if (i == 2) {
                    String[] strArr2 = zzm;
                    String str4 = strArr2[0];
                    if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                        for (String str5 : StringsKt.chunked("Starting proxy...", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str6 = strArr2[1];
                            Log.d(strArr2[0], zzfsh.zzc(String.valueOf(str6).length(), true, str5, " ", str6));
                        }
                    }
                    zzn(zzftp.zzb);
                    CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
                    this.zzh = completableJobSupervisorJob$default;
                    zzftu zzftuVar = new zzftu(CoroutineExceptionHandler.INSTANCE, this, completableJobSupervisorJob$default);
                    zzbmc zzbmcVar = this.zzd;
                    CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(zzbmcVar.zza().plus(completableJobSupervisorJob$default).plus(zzftuVar));
                    completableJobSupervisorJob$default.invokeOnCompletion(new zzftt(this));
                    this.zzc.zzc(CoroutineScope);
                    this.zzb.zza(CoroutineScope);
                    Job job = this.zzj;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.zzj = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmcVar.zza().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null))), null, null, new zzftr(this, null), 3, null);
                } else if (i == 3) {
                    String[] strArr3 = zzm;
                    String str7 = strArr3[0];
                    if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                        for (String str8 : StringsKt.chunked("Waiting to restart.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                            String str9 = strArr3[1];
                            Log.d(strArr3[0], zzfsh.zzc(String.valueOf(str9).length(), true, str8, " ", str9));
                        }
                    }
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String[] strArr4 = zzm;
                    String str10 = strArr4[0];
                    if (zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
                        for (String str11 : StringsKt.chunked("Already started.", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                            String str12 = strArr4[1];
                            Log.d(strArr4[0], zzfsh.zzc(String.valueOf(str12).length(), true, str11, " ", str12));
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfse
    public final void zzb() {
        synchronized (this.zzk) {
            try {
                Job job = this.zzj;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                Job job2 = this.zzi;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                this.zzg.zzb();
                int i = zzftq.zza[this.zzl.ordinal()];
                if (i == 1) {
                    String[] strArr = zzm;
                    String str = strArr[0];
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        for (String str2 : StringsKt.chunked("Already stopping.", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str3 = strArr[1];
                            Log.d(strArr[0], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                        }
                    }
                } else if (i == 2) {
                    String[] strArr2 = zzm;
                    String str4 = strArr2[0];
                    if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                        for (String str5 : StringsKt.chunked("Already stopped.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str6 = strArr2[1];
                            Log.d(strArr2[0], zzfsh.zzc(String.valueOf(str6).length(), true, str5, " ", str6));
                        }
                    }
                } else if (i == 3) {
                    String[] strArr3 = zzm;
                    String str7 = strArr3[0];
                    if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                        for (String str8 : StringsKt.chunked("Proxy already stopping; canceling restart.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                            String str9 = strArr3[1];
                            Log.d(strArr3[0], zzfsh.zzc(String.valueOf(str9).length(), true, str8, " ", str9));
                        }
                    }
                    zzn(zzftp.zzc);
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CompletableJob completableJob = this.zzh;
                    if (completableJob == null) {
                        String[] strArr4 = zzm;
                        if (Log.isLoggable(strArr4[0], 5)) {
                            for (String str10 : StringsKt.chunked("Proxy started, but no job present! Proxy stopped.", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                                String str11 = strArr4[1];
                                Log.w(strArr4[0], zzfsh.zzc(String.valueOf(str11).length(), true, str10, " ", str11));
                            }
                        }
                        zzn(zzftp.zza);
                    } else {
                        String[] strArr5 = zzm;
                        String str12 = strArr5[0];
                        if (zzbne.zza() ? Log.isLoggable(str12, 3) : Log.isLoggable(str12, 4)) {
                            for (String str13 : StringsKt.chunked("Stopping proxy...", (4063 - strArr5[1].length()) - strArr5[0].length())) {
                                String str14 = strArr5[1];
                                Log.d(strArr5[0], zzfsh.zzc(String.valueOf(str14).length(), true, str13, " ", str14));
                            }
                        }
                        zzn(zzftp.zzc);
                        Job.DefaultImpls.cancel$default((Job) completableJob, (CancellationException) null, 1, (Object) null);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfse
    public final void zzc(zzbnc ipw) throws IOException {
        Intrinsics.checkNotNullParameter(ipw, "ipw");
        ipw.println("=== ProxyServiceManager ===");
        CompletableJob completableJob = this.zzh;
        ipw.println("proxyJob:       ".concat(String.valueOf(completableJob != null ? zzbmb.zzb(completableJob) : null)));
        Job job = this.zzi;
        ipw.println("restartJob:     ".concat(String.valueOf(job != null ? zzbmb.zzb(job) : null)));
        Job job2 = this.zzj;
        ipw.println("healthCheckJob: ".concat(String.valueOf(job2 != null ? zzbmb.zzb(job2) : null)));
        ipw.write(10);
        ipw.zzb(ipw.zza() + 1);
        try {
            this.zze.zzb(ipw);
            ipw.write(10);
            this.zzb.zzb(ipw);
            ipw.write(10);
            this.zzc.zze(ipw);
        } finally {
            ipw.zzb(ipw.zza() - 1);
        }
    }
}
