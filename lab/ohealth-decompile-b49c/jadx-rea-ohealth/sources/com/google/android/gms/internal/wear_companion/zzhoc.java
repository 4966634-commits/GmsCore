package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public abstract class zzhoc extends zzhnz {
    private final Context zzb;
    private final zzfkk zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhoc(Context appContext, zzgzz setupStateInternal, zzfyj rowLe, zzflr loggingConsentApi, zzcwp consentManager, zzfld cloudSyncManager, zzfkk wifiSyncManager, zzbuo auditRecording, zzdsw invisibleActivityProvider, CoroutineDispatcher mainDispatcher, ConnectionClient connectionClient, StyleConfiguration styleConfiguration, zzbib capabilityManager, zzgnx setupLogger, zzdrl featureFlags) {
        super(appContext, setupStateInternal, rowLe, loggingConsentApi, consentManager, cloudSyncManager, wifiSyncManager, auditRecording, invisibleActivityProvider, mainDispatcher, connectionClient, styleConfiguration, capabilityManager, setupLogger, featureFlags);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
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
        this.zzc = wifiSyncManager;
    }
}
