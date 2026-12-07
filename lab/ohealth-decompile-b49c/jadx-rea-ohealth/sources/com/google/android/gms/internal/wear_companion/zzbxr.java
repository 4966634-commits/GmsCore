package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.companion.battery.BatteryModel;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzbxr implements zzbxy {
    private final CoroutineDispatcher zza;
    private final zzbxx zzb;
    private final String zzc;
    private final String[] zzd;
    private Job zze;
    private zzbxw zzf;
    private final AtomicInteger zzg;
    private long zzh;

    public zzbxr(CoroutineDispatcher mainDispatcher, zzbxx batteryStatisticsMessageSender, String nodeId) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(batteryStatisticsMessageSender, "batteryStatisticsMessageSender");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zza = mainDispatcher;
        this.zzb = batteryStatisticsMessageSender;
        this.zzc = nodeId;
        String strZza = zzbxz.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 23);
        sb.append("[StatsUpdateHandler] (");
        sb.append(nodeId);
        sb.append(")");
        this.zzd = zzbni.zza(strZza, sb.toString());
        this.zzg = new AtomicInteger(0);
        this.zzh = BatteryModel.INSTANCE.zza();
    }

    @MainThread
    private final void zzj() {
        long j = this.zzh;
        zzl(j);
        String[] strArr = this.zzd;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 34);
            sb.append("schedulePeriodicRefresh(interval=");
            sb.append(j);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zze = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zza), null, null, new zzbxq(this, j, null), 3, null);
    }

    @MainThread
    private final void zzk() {
        String[] strArr = this.zzd;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            long j = this.zzh;
            Job job = this.zze;
            Boolean boolValueOf = job != null ? Boolean.valueOf(job.isActive()) : null;
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 40 + String.valueOf(boolValueOf).length() + 1);
            sb.append("cancelPeriodicRefresh(interval=");
            sb.append(j);
            sb.append(", active=");
            sb.append(boolValueOf);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        Job job2 = this.zze;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.zze = null;
    }

    private final long zzl(long j) {
        BatteryModel.Companion companion = BatteryModel.INSTANCE;
        if (j >= companion.zzb()) {
            return j;
        }
        long jZzb = companion.zzb();
        StringBuilder sb = new StringBuilder(String.valueOf(jZzb).length() + 52 + String.valueOf(j).length());
        sb.append("Minimum battery data poll interval is ");
        sb.append(jZzb);
        sb.append("ms. Provided: ");
        sb.append(j);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbxy
    @MainThread
    public final void zza(long j) {
        String[] strArr = this.zzd;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            long j2 = this.zzh;
            StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + 26 + String.valueOf(j).length());
            sb.append("updateIntervalMillis: ");
            sb.append(j2);
            sb.append(" -> ");
            sb.append(j);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        if (j == this.zzh) {
            return;
        }
        zzl(j);
        this.zzh = j;
        Job job = this.zze;
        if (job == null || !job.isActive()) {
            return;
        }
        if (Log.isLoggable(strArr[0], 4)) {
            int length2 = (4063 - strArr[1].length()) - strArr[0].length();
            long j3 = this.zzh;
            StringBuilder sb3 = new StringBuilder(String.valueOf(j3).length() + 40);
            sb3.append("Rescheduling polling with new interval: ");
            sb3.append(j3);
            for (String str3 : StringsKt.chunked(sb3.toString(), length2)) {
                String str4 = strArr[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb4.append(str4);
                sb4.append(" ");
                sb4.append(str3);
                Log.i(strArr[0], sb4.toString());
            }
        }
        zzk();
        zzj();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbxy
    @MainThread
    public final void zzb(zzbxw version) {
        Intrinsics.checkNotNullParameter(version, "version");
        String str = this.zzc;
        String strZza = version.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(strZza).length());
        sb.append("[StatsUpdateHandler] (");
        sb.append(str);
        sb.append(")");
        sb.append(strZza);
        String string = sb.toString();
        String[] strArr = this.zzd;
        zzbng.zzb(strArr, string);
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("start polling", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.i(strArr[0], sb2.toString());
            }
        }
        this.zzf = version;
        zzk();
        zzj();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbxy
    @MainThread
    public final void zzc() {
        String[] strArr = this.zzd;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Stop polling request received", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzk();
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str3 : StringsKt.chunked("Stopped polling", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr[0], sb2.toString());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbxy
    public final void zzd() {
        this.zzg.set(0);
    }

    @VisibleForTesting
    public final void zze(String nodeId, zzbxw version) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(version, "version");
        String[] strArr = this.zzd;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Battery refresh requested, sending message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzb.zza(nodeId, version);
    }
}
