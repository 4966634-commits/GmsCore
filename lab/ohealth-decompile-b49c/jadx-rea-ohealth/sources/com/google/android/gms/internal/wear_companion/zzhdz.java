package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep;
import com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzhdz implements DayZeroOtaSetupStep.WifiConnectionManager {
    final /* synthetic */ zzhep zza;
    private final zzimw zzb;

    public zzhdz(zzhep zzhepVar) {
        this.zza = zzhepVar;
        zzhxk zzhxkVar = zzhepVar.zzk;
        if (zzhxkVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            zzhxkVar = null;
        }
        this.zzb = zzhxkVar.zzb();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep.WifiConnectionManager
    public final /* synthetic */ WifiConnectionModel getWifiConnectionModel() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep.WifiConnectionManager
    public final void resumeDayZeroOta() {
        this.zza.requestUpdate();
    }
}
