package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.bugreport.BugReport;
import com.google.android.libraries.wear.companion.bugreport.BugReportApi;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzbzy implements BugReportApi {
    private final zzcbe zza;
    private final zzbmi zzb;
    private final ValueStream zzc;
    private final ValueStream zzd;
    private final ValueStream zze;
    private final ValueStream zzf;
    private final ValueStream zzg;

    public zzbzy(zzcbe bugReportManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(bugReportManager, "bugReportManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = bugReportManager;
        this.zzb = mainCoroutineDispatcher;
        this.zzc = bugReportManager.zzd();
        this.zzd = bugReportManager.zze();
        this.zze = bugReportManager.zzf();
        this.zzf = bugReportManager.zzg();
        this.zzg = bugReportManager.zzh();
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final SingleValueStream<List<BugReport>> getAllBugReports() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzbzu(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final ValueStream<Boolean> getLastBugreportRequest() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final ValueStream<BugReport> getLastReceivedBugReport() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final ValueStream<com.google.android.libraries.wear.companion.bugreport.zza> getLastReceivedError() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final ValueStream<File> getLastReceivedScreenRecording() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final ValueStream<File> getLastReceivedScreenshot() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final SingleValueStream<SuccessOrFailure> requestBugReport(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzbzv(zzbpeVar, this, peerId, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final SingleValueStream<SuccessOrFailure> requestBugReportWithConsentUi(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzbzw(zzbpeVar, this, peerId, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.bugreport.BugReportApi
    public final SingleValueStream<SuccessOrFailure> requestScreenshot(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzbzx(zzbpeVar, this, peerId, null), 3, null);
        return zzbpeVar.zzc();
    }
}
