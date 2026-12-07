package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watch.notification.INotificationECDHCallback;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/hn6;", "", "<init>", "()V", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "", Constants.EXTRA_UUID, "Lcom/heytap/health/watch/notification/INotificationECDHCallback;", "callback", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IILjava/lang/String;Lcom/heytap/health/watch/notification/INotificationECDHCallback;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class hn6 {

    @NotNull
    public static final hn6 a = new hn6();

    @JvmStatic
    public static final void a(int sid, int cid, @NotNull String uuid, @NotNull INotificationECDHCallback callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
