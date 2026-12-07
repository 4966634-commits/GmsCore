package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzdpw implements FlowCollector {
    final /* synthetic */ CoroutineScope zza;
    final /* synthetic */ zzdpz zzb;

    public zzdpw(CoroutineScope coroutineScope, zzdpz zzdpzVar) {
        this.zza = coroutineScope;
        this.zzb = zzdpzVar;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        CoroutineScope coroutineScope = this.zza;
        String str = (String) obj;
        JobKt.ensureActive(coroutineScope.getCoroutineContext());
        if (str.length() == 0) {
            this.zzb.zzi(QrScannerSetupStep.Status.SCANNING);
        } else {
            zzdpz zzdpzVar = this.zzb;
            if (zzdpzVar.zzd.zza(str)) {
                zzdpzVar.zzj(str, zzdpzVar.zzd.zzb(str));
                zzdpzVar.zzi(QrScannerSetupStep.Status.VALID_CODE_SCANNED);
                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
            } else {
                zzdpzVar.zzi(QrScannerSetupStep.Status.INVALID_CODE_SCANNED);
            }
        }
        return Unit.INSTANCE;
    }
}
