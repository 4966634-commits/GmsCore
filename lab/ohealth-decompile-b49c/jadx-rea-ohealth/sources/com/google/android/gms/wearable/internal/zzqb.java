package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.WearBackupClient;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzqb implements twa.b {
    final /* synthetic */ zzne zza;

    public zzqb(zzne zzneVar) {
        this.zza = zzneVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((WearBackupClient.RestoreCompletedListener) obj).onRestoreCompleted(this.zza);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
