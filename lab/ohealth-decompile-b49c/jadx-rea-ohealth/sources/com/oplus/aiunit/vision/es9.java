package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.commonnotification.HeytapNotificationListenerService;
import com.heytap.health.watch.notification.HealthNotificationBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/es9;", "", "Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;", "listenerService", "", "b", "(Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;)V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)V", "d", "Landroid/os/Bundle;", "watchPush", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Landroid/os/Bundle;)V", "e", "onDestroy", "()V", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface es9 {
    void a(@NotNull HealthNotificationBean hnb, @NotNull Bundle watchPush);

    void b(@NotNull HeytapNotificationListenerService listenerService);

    void c(@NotNull HealthNotificationBean hnb);

    void d(@NotNull HealthNotificationBean hnb);

    void e(@NotNull HealthNotificationBean hnb);

    void onDestroy();
}
