package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/zv6;", "Lcom/oplus/aiunit/vision/a84;", "<init>", "()V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "", StravaActivity.FORCE, "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Z)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/no2;", DBTableConstants.BreathRateTable.CONFIG, "b", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/no2;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Landroid/os/Bundle;", "watchPush", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Landroid/os/Bundle;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class zv6 extends a84 {
    @Override // com.oplus.aiunit.vision.lq9
    @Nullable
    public MessageEvent a(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        return null;
    }

    @Override // com.oplus.aiunit.vision.lq9
    @Nullable
    public MessageEvent b(@NotNull HealthNotificationBean hnb, @NotNull CallConfig config) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // com.oplus.aiunit.vision.lq9
    @Nullable
    public MessageEvent c(@NotNull HealthNotificationBean hnb, boolean force) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        return null;
    }

    @Override // com.oplus.aiunit.vision.a84
    @Nullable
    public MessageEvent h(@NotNull HealthNotificationBean hnb, @NotNull Bundle watchPush) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(watchPush, "watchPush");
        return null;
    }

    @Override // com.oplus.aiunit.vision.a84
    @Nullable
    public MessageEvent i(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        return null;
    }
}
