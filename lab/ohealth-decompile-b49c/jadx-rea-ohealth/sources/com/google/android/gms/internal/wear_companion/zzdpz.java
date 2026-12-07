package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.SurfaceHolder;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzdpz extends QrScannerSetupStep {
    public static final zzdpu zza = new zzdpu(null);
    private static final String[] zzp = zzbni.zza(zzdgx.zzd(), "[QrScannerSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final zzdpa zzc;
    private final zzdjm zzd;
    private final zzdjb zze;
    private final zzbpj zzf;
    private final zzius zzg;
    private final zzhab zzh;
    private final CoroutineScope zzi;
    private final Object zzj;
    private StepCompletionProvider zzk;
    private zzbpi zzl;
    private final Object zzm;

    @GuardedBy("statusLock")
    private final zzbpg zzn;
    private final ValueStream zzo;

    public zzdpz(zzdpa qrCamera, zzdjm esimSetupHelper, zzdjb provisioningState, zzbmi mainCoroutineDispatcher, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(qrCamera, "qrCamera");
        Intrinsics.checkNotNullParameter(esimSetupHelper, "esimSetupHelper");
        Intrinsics.checkNotNullParameter(provisioningState, "provisioningState");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = qrCamera;
        this.zzd = esimSetupHelper;
        this.zze = provisioningState;
        this.zzf = zzbpjVar;
        this.zzg = cwEsimBuilder;
        this.zzh = stepCounterFactory;
        this.zzi = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
        this.zzj = new Object();
        this.zzm = new Object();
        zzbpg zzbpgVar = new zzbpg(QrScannerSetupStep.Status.NOT_STARTED);
        this.zzn = zzbpgVar;
        this.zzo = zzbpgVar.zzc();
    }

    private final QrScannerSetupStep.Status zzh() {
        QrScannerSetupStep.Status status;
        synchronized (this.zzm) {
            status = (QrScannerSetupStep.Status) this.zzn.zza();
            if (status == null) {
                status = QrScannerSetupStep.Status.NOT_STARTED;
            }
        }
        return status;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi(QrScannerSetupStep.Status status) {
        synchronized (this.zzm) {
            try {
                String[] strArr = zzp;
                if (Log.isLoggable(strArr[0], 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(String.valueOf(status).length() + 11);
                    sb.append("setStatus: ");
                    sb.append(status);
                    for (String str : StringsKt.chunked(sb.toString(), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(str);
                        Log.i(strArr[0], sb2.toString());
                    }
                }
                this.zzn.zzb(status);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(String str, boolean z) {
        String[] strArr = zzp;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48 + String.valueOf(z).length());
            sb.append("Setting activationCode=");
            sb.append(str);
            sb.append(", confirmationCodeNeeded=");
            sb.append(z);
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        synchronized (this.zzj) {
            zzdjb zzdjbVar = this.zze;
            zzdjbVar.zzc(str);
            zzdjbVar.zza().zzd(z);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void zzk() {
        BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzdpv(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final void activationCodeScanned() {
        synchronized (this.zzm) {
            if (zzh() != QrScannerSetupStep.Status.VALID_CODE_SCANNED) {
                throw new IllegalStateException("No valid code scanned.");
            }
            Unit unit = Unit.INSTANCE;
        }
        StepCompletionProvider stepCompletionProvider = this.zzk;
        StepCompletionProvider stepCompletionProvider2 = null;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (stepCompletionProvider.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzk;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider2 = stepCompletionProvider3;
            }
            stepCompletionProvider2.finish();
            return;
        }
        String[] strArr = zzp;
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

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final void checkScannedImage(String qrCode) {
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        zzdjm zzdjmVar = this.zzd;
        if (!zzdjmVar.zza(qrCode)) {
            zzi(QrScannerSetupStep.Status.INVALID_CODE_SCANNED);
        } else {
            zzj(qrCode, zzdjmVar.zzb(qrCode));
            zzi(QrScannerSetupStep.Status.VALID_CODE_SCANNED);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        zzk();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final String extractQRCodeFromImage(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.zzc.zze(bitmap);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final ValueStream<QrScannerSetupStep.Status> getStatus() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        boolean zZzd;
        synchronized (this.zzj) {
            zZzd = this.zze.zzd();
        }
        return zZzd;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final boolean navigateBack() {
        StepCompletionProvider stepCompletionProvider = this.zzk;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        return stepCompletionProvider.navigateBack();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzk = stepCompletionProvider;
        zzbpj zzbpjVar = this.zzf;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzl = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzj, this.zzb.zza()) : null;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzbpj zzbpjVar = this.zzf;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, this.zzb.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzl;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
        zzk();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final void setScanRegion(Rect region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.zzc.zzd(region);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final void skipToManualActivationCodeEntry() {
        zzj("", false);
        StepCompletionProvider stepCompletionProvider = this.zzk;
        StepCompletionProvider stepCompletionProvider2 = null;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        if (stepCompletionProvider.isValid()) {
            StepCompletionProvider stepCompletionProvider3 = this.zzk;
            if (stepCompletionProvider3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider2 = stepCompletionProvider3;
            }
            stepCompletionProvider2.finish();
            return;
        }
        String[] strArr = zzp;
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

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final void startPreview(Point viewSize, SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(viewSize, "viewSize");
        Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
        BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzdpx(this, viewSize, surfaceHolder, null), 3, null);
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        QrScannerSetupStep.Status statusZzh = zzh();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 38 + String.valueOf(statusZzh).length() + 1);
        sb.append("QrScannerSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(statusZzh);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep
    public final void toggleFlash(boolean z) {
        synchronized (this.zzm) {
            if (CollectionsKt.listOf((Object[]) new QrScannerSetupStep.Status[]{QrScannerSetupStep.Status.NOT_STARTED, QrScannerSetupStep.Status.CAMERA_FAILURE}).contains(zzh())) {
                throw new IllegalStateException("Camera not available.");
            }
            Unit unit = Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzdpy(this, z, null), 3, null);
    }
}
