package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep;
import com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzhka implements RestoreSetupStep.WifiConnectionManager {
    final /* synthetic */ zzhks zza;
    private final zzimw zzb;

    public zzhka(zzhks zzhksVar) {
        this.zza = zzhksVar;
        zzhxk zzhxkVar = zzhksVar.zzi;
        if (zzhxkVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            zzhxkVar = null;
        }
        this.zzb = zzhxkVar.zzb();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep.WifiConnectionManager
    public final /* synthetic */ WifiConnectionModel getWifiConnectionModel() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep.WifiConnectionManager
    public final void resumeRestore() {
        zzhks zzhksVar = this.zza;
        if (zzhksVar.zzb() instanceof RestoreSetupStep.Status.PausedForWifi) {
            if (!this.zzb.zze()) {
                throw new IllegalStateException("Can't resume the restore without wifi connectivity");
            }
            zzhksVar.zzd(true);
        } else {
            RestoreSetupStep.Status statusZzb = zzhksVar.zzb();
            new StringBuilder(String.valueOf(statusZzb).length() + 43);
            Objects.toString(statusZzb);
            throw new IllegalStateException("Can't resume restore when it's not paused: ".concat(String.valueOf(statusZzb)));
        }
    }
}
