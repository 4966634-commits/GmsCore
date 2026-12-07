package com.heytap.health.watch.notification.impl.ui;

import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.impl.ui.NotificationWuyiSyncFragment$onCreatePreferences$8$1$onStartLoading$1;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationWuyiSyncFragment$onCreatePreferences$8$1$onStartLoading$1", "Lcom/heytap/health/watch/notification/INotificationBooleanCallback$Stub;", "onResult", "", "result", "", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationWuyiSyncFragment$onCreatePreferences$8$1$onStartLoading$1 extends INotificationBooleanCallback.Stub {
    final /* synthetic */ COUISwitchLoadingPreference $it;
    final /* synthetic */ boolean $origin;
    final /* synthetic */ NotificationWuyiSyncFragment this$0;

    public NotificationWuyiSyncFragment$onCreatePreferences$8$1$onStartLoading$1(NotificationWuyiSyncFragment notificationWuyiSyncFragment, COUISwitchLoadingPreference cOUISwitchLoadingPreference, boolean z) {
        this.this$0 = notificationWuyiSyncFragment;
        this.$it = cOUISwitchLoadingPreference;
        this.$origin = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResult$lambda$0(COUISwitchLoadingPreference cOUISwitchLoadingPreference, boolean z) {
        cOUISwitchLoadingPreference.j();
        cOUISwitchLoadingPreference.setChecked(!z);
    }

    @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
    public void onResult(boolean result) {
        if (!result) {
            this.$it.j();
            return;
        }
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null) {
            final COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.$it;
            final boolean z = this.$origin;
            activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.o2d
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationWuyiSyncFragment$onCreatePreferences$8$1$onStartLoading$1.onResult$lambda$0(cOUISwitchLoadingPreference, z);
                }
            });
        }
    }
}
