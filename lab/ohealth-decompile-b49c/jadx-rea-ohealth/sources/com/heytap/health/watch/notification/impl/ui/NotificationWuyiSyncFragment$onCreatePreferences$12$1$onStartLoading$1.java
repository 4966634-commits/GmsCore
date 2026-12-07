package com.heytap.health.watch.notification.impl.ui;

import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.google.android.clockwork.api.common.settings.IncomingCallSettingsApi;
import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment$onCreatePreferences$12$1$onStartLoading$1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$onCreatePreferences$12$1$onStartLoading$1", "Lcom/heytap/health/watch/notification/INotificationBooleanCallback$Stub;", "onResult", "", "result", "", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationWuyiSyncFragment$onCreatePreferences$12$1$onStartLoading$1 extends INotificationBooleanCallback.Stub {
    final /* synthetic */ COUISwitchLoadingPreference $blockSilent;
    final /* synthetic */ COUISwitchLoadingPreference $it;
    final /* synthetic */ COUISwitchLoadingPreference $notificationsMute;
    final /* synthetic */ boolean $origin;
    final /* synthetic */ COUIJumpPreference $phoneList;
    final /* synthetic */ COUISwitchLoadingPreference $phoneMute;
    final /* synthetic */ COUISwitchLoadingPreference $screenOnPush;
    final /* synthetic */ COUISwitchLoadingPreference $wristOff;
    final /* synthetic */ NotificationWuyiSyncFragment this$0;

    public NotificationWuyiSyncFragment$onCreatePreferences$12$1$onStartLoading$1(boolean z, NotificationWuyiSyncFragment notificationWuyiSyncFragment, COUISwitchLoadingPreference cOUISwitchLoadingPreference, COUISwitchLoadingPreference cOUISwitchLoadingPreference2, COUISwitchLoadingPreference cOUISwitchLoadingPreference3, COUISwitchLoadingPreference cOUISwitchLoadingPreference4, COUISwitchLoadingPreference cOUISwitchLoadingPreference5, COUISwitchLoadingPreference cOUISwitchLoadingPreference6, COUIJumpPreference cOUIJumpPreference) {
        this.$origin = z;
        this.this$0 = notificationWuyiSyncFragment;
        this.$notificationsMute = cOUISwitchLoadingPreference;
        this.$phoneMute = cOUISwitchLoadingPreference2;
        this.$it = cOUISwitchLoadingPreference3;
        this.$wristOff = cOUISwitchLoadingPreference4;
        this.$screenOnPush = cOUISwitchLoadingPreference5;
        this.$blockSilent = cOUISwitchLoadingPreference6;
        this.$phoneList = cOUIJumpPreference;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResult$lambda$0(COUISwitchLoadingPreference cOUISwitchLoadingPreference, boolean z, COUISwitchLoadingPreference cOUISwitchLoadingPreference2, COUISwitchLoadingPreference cOUISwitchLoadingPreference3, COUISwitchLoadingPreference cOUISwitchLoadingPreference4, COUISwitchLoadingPreference cOUISwitchLoadingPreference5, COUISwitchLoadingPreference cOUISwitchLoadingPreference6, COUIJumpPreference cOUIJumpPreference) {
        cOUISwitchLoadingPreference.j();
        cOUISwitchLoadingPreference.setChecked(!z);
        if (cOUISwitchLoadingPreference2 != null) {
            cOUISwitchLoadingPreference2.setVisible(!z);
        }
        if (cOUISwitchLoadingPreference3 != null) {
            cOUISwitchLoadingPreference3.setVisible(!z);
        }
        if (cOUISwitchLoadingPreference4 != null) {
            cOUISwitchLoadingPreference4.setVisible(!z);
        }
        if (cOUISwitchLoadingPreference5 != null) {
            cOUISwitchLoadingPreference5.setVisible(!z);
        }
        if (cOUISwitchLoadingPreference6 != null) {
            cOUISwitchLoadingPreference6.setVisible(!z);
        }
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setVisible(!z);
        }
    }

    @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
    public void onResult(boolean result) {
        if (!result) {
            this.$it.j();
            return;
        }
        if (this.$origin) {
            WatchSettingsModel watchSettingsModel = this.this$0.settingsModel;
            if (watchSettingsModel != null) {
                SharedSetting<Boolean> sharedSetting = NotificationSettingsApi.SETTING_SILENCE_PHONE_NOTIFICATIONS_WHILE_WEARING_WATCH;
                Intrinsics.checkNotNullExpressionValue(sharedSetting, "SETTING_SILENCE_PHONE_NO…TIONS_WHILE_WEARING_WATCH");
                watchSettingsModel.set(sharedSetting, Boolean.FALSE);
            }
            WatchSettingsModel watchSettingsModel2 = this.this$0.settingsModel;
            if (watchSettingsModel2 != null) {
                SharedSetting<Boolean> SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH = IncomingCallSettingsApi.SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH;
                Intrinsics.checkNotNullExpressionValue(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH, "SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH");
                watchSettingsModel2.set(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH, Boolean.FALSE);
            }
        } else {
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.$notificationsMute;
            boolean z = false;
            boolean z2 = cOUISwitchLoadingPreference != null && cOUISwitchLoadingPreference.isChecked();
            WatchSettingsModel watchSettingsModel3 = this.this$0.settingsModel;
            if (watchSettingsModel3 != null) {
                SharedSetting<Boolean> sharedSetting2 = NotificationSettingsApi.SETTING_SILENCE_PHONE_NOTIFICATIONS_WHILE_WEARING_WATCH;
                Intrinsics.checkNotNullExpressionValue(sharedSetting2, "SETTING_SILENCE_PHONE_NO…TIONS_WHILE_WEARING_WATCH");
                watchSettingsModel3.set(sharedSetting2, Boolean.valueOf(z2));
            }
            COUISwitchLoadingPreference cOUISwitchLoadingPreference2 = this.$phoneMute;
            if (cOUISwitchLoadingPreference2 != null && cOUISwitchLoadingPreference2.isChecked()) {
                z = true;
            }
            WatchSettingsModel watchSettingsModel4 = this.this$0.settingsModel;
            if (watchSettingsModel4 != null) {
                SharedSetting<Boolean> SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH2 = IncomingCallSettingsApi.SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH;
                Intrinsics.checkNotNullExpressionValue(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH2, "SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH");
                watchSettingsModel4.set(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH2, Boolean.valueOf(z));
            }
        }
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null) {
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference3 = this.$it;
            final boolean z3 = this.$origin;
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference4 = this.$phoneMute;
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference5 = this.$notificationsMute;
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference6 = this.$wristOff;
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference7 = this.$screenOnPush;
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference8 = this.$blockSilent;
            final COUIJumpPreference cOUIJumpPreference = this.$phoneList;
            activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.h2d
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationWuyiSyncFragment$onCreatePreferences$12$1$onStartLoading$1.onResult$lambda$0(cOUISwitchLoadingPreference3, z3, cOUISwitchLoadingPreference4, cOUISwitchLoadingPreference5, cOUISwitchLoadingPreference6, cOUISwitchLoadingPreference7, cOUISwitchLoadingPreference8, cOUIJumpPreference);
                }
            });
        }
    }
}
