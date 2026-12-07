package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.SettingsModel;
import com.google.android.libraries.wear.companion.settings.activeunlock.ActiveUnlockModel;
import com.google.android.libraries.wear.companion.settings.backup.BackupSettingsModel;
import com.google.android.libraries.wear.companion.settings.lockscreen.LockScreenModel;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzfzk implements SettingsModel {
    private final NotificationFilteringModel zza;
    private final LockScreenModel zzb;
    private final ActiveUnlockModel zzc;
    private final zzfzy zzd;
    private final zzfzi zze;
    private final zzdrl zzf;

    public zzfzk(String nodeId, a settingManager, zzbuo auditRecording, CoroutineDispatcher mainDispatcher, NotificationFilteringModel notificationFilteringModel, LockScreenModel lockScreenModel, ActiveUnlockModel activeUnlockModel, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(notificationFilteringModel, "notificationFilteringModel");
        Intrinsics.checkNotNullParameter(lockScreenModel, "lockScreenModel");
        Intrinsics.checkNotNullParameter(activeUnlockModel, "activeUnlockModel");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = notificationFilteringModel;
        this.zzb = lockScreenModel;
        this.zzc = activeUnlockModel;
        this.zzf = featureFlags;
        this.zzd = new zzfzy(nodeId, settingManager, auditRecording, mainDispatcher);
        this.zze = new zzfzi(nodeId, mainDispatcher, featureFlags);
    }

    @Override // com.google.android.libraries.wear.companion.settings.SettingsModel
    public final ActiveUnlockModel getActiveUnlockModel() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.settings.SettingsModel
    public final /* synthetic */ BackupSettingsModel getBackupSettingsModel() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.settings.SettingsModel
    public final LockScreenModel getLockScreenModel() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.settings.SettingsModel
    public final NotificationFilteringModel getNotificationFilteringModel() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.settings.SettingsModel
    public final /* synthetic */ WatchSettingsModel getWatchSettingsModel() {
        return this.zzd;
    }
}
