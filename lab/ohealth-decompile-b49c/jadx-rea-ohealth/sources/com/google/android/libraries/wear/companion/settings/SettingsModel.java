package com.google.android.libraries.wear.companion.settings;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.settings.activeunlock.ActiveUnlockModel;
import com.google.android.libraries.wear.companion.settings.backup.BackupSettingsModel;
import com.google.android.libraries.wear.companion.settings.lockscreen.LockScreenModel;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import kotlin.Deprecated;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/SettingsModel;", "", "notificationFilteringModel", "Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;", "getNotificationFilteringModel$annotations", "()V", "getNotificationFilteringModel", "()Lcom/google/android/libraries/wear/companion/settings/notifications/NotificationFilteringModel;", "watchSettingsModel", "Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", "getWatchSettingsModel", "()Lcom/google/android/libraries/wear/companion/settings/manager/WatchSettingsModel;", "lockScreenModel", "Lcom/google/android/libraries/wear/companion/settings/lockscreen/LockScreenModel;", "getLockScreenModel", "()Lcom/google/android/libraries/wear/companion/settings/lockscreen/LockScreenModel;", "backupSettingsModel", "Lcom/google/android/libraries/wear/companion/settings/backup/BackupSettingsModel;", "getBackupSettingsModel", "()Lcom/google/android/libraries/wear/companion/settings/backup/BackupSettingsModel;", "activeUnlockModel", "Lcom/google/android/libraries/wear/companion/settings/activeunlock/ActiveUnlockModel;", "getActiveUnlockModel", "()Lcom/google/android/libraries/wear/companion/settings/activeunlock/ActiveUnlockModel;", "java.com.google.android.libraries.wear.companion.settings_settings"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SettingsModel {
    @Deprecated(message = "Moved to NotificationSettingsApi")
    static /* synthetic */ void getNotificationFilteringModel$annotations() {
    }

    ActiveUnlockModel getActiveUnlockModel();

    BackupSettingsModel getBackupSettingsModel();

    LockScreenModel getLockScreenModel();

    NotificationFilteringModel getNotificationFilteringModel();

    WatchSettingsModel getWatchSettingsModel();
}
