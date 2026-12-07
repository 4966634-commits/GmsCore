package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzhod extends zzhoc {
    private final Context zzb;
    private final zzgzz zzc;
    private final zzfkk zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhod(Context appContext, zzgzz setupState, zzfyj rowLe, zzflr loggingConsentApi, zzcwp consentManager, zzfld cloudSyncManager, zzfkk wifiSyncManager, zzbuo auditRecording, zzdsw invisibleActivityProvider, CoroutineDispatcher mainDispatcher, ConnectionClient connectionClient, StyleConfiguration styleConfiguration, zzbib capabilityManager, zzgnx setupLogger, zzdrl featureFlags) {
        super(appContext, setupState, rowLe, loggingConsentApi, consentManager, cloudSyncManager, wifiSyncManager, auditRecording, invisibleActivityProvider, mainDispatcher, connectionClient, styleConfiguration, capabilityManager, setupLogger, featureFlags);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        Intrinsics.checkNotNullParameter(loggingConsentApi, "loggingConsentApi");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        Intrinsics.checkNotNullParameter(wifiSyncManager, "wifiSyncManager");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = appContext;
        this.zzc = setupState;
        this.zzd = wifiSyncManager;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        if (getStatus().getCurrentValue() instanceof TermsOfServiceSetupStep.Status.TermsAccepted) {
            return false;
        }
        zzgzz zzgzzVar = this.zzc;
        return zzgzzVar.zzN() && !zzgzzVar.isPhoneSwitching();
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        Object objZza = super.zzd().zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 52 + String.valueOf(objZza).length() + 1);
        sb.append("SecondaryTermsOfServiceSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
