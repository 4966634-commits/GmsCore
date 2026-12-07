package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watch.commonnotification.BleNotificationPosted;
import com.heytap.health.watch.commonnotification.BleNotificationRemoved;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.oplus.aiunit.vision.a84;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/tn1;", "Lcom/oplus/aiunit/vision/a84;", "<init>", "()V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "", StravaActivity.FORCE, "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Z)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/no2;", DBTableConstants.BreathRateTable.CONFIG, "b", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/no2;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Landroid/os/Bundle;", "watchPush", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Landroid/os/Bundle;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "n", "()I", "", "Ljava/lang/String;", "tag", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class tn1 extends a84 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String tag = "NTF_Ble";

    @Override // com.oplus.aiunit.vision.lq9
    @NotNull
    public MessageEvent a(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        BleNotificationPosted.Builder strKey = BleNotificationPosted.newBuilder().setIntId(hnb.getId()).setStrTag(zpl.a(hnb.getTag(), 30)).setIntType(k(hnb)).setStrPackageName(zpl.a(hnb.getPackageName(), 30)).setStrKey(hnb.getKey());
        a84.Companion aVar = a84.INSTANCE;
        BleNotificationPosted bleNotificationPostedBuild = strKey.setStrTitle(zpl.a(aVar.b(hnb), 30)).setStrContent(zpl.a(aVar.a(hnb), 300)).setHasRemoteInput(l(hnb)).setPostTime((int) (hnb.getPostTimeMillis() / 1000)).setIconType(0).setStrAppName(zpl.a(f(hnb), 30)).setPhoneState(n()).build();
        f2b.c(this.tag, "BleConverterWorker convertPost: " + bleNotificationPostedBuild);
        return new MessageEvent(2, 1, bleNotificationPostedBuild.toByteArray());
    }

    @Override // com.oplus.aiunit.vision.lq9
    @Nullable
    public MessageEvent b(@NotNull HealthNotificationBean hnb, @NotNull CallConfig config) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // com.oplus.aiunit.vision.lq9
    @NotNull
    public MessageEvent c(@NotNull HealthNotificationBean hnb, boolean force) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        BleNotificationRemoved bleNotificationRemovedBuild = BleNotificationRemoved.newBuilder().setIntId(hnb.getId()).setIntType(k(hnb)).setStrTag(hnb.getTag()).setStrKey(hnb.getKey()).setStrPackageName(hnb.getPackageName()).setIsRemoveAll(0).build();
        f2b.c(this.tag, "BleConverterWorker convertRemoved: " + bleNotificationRemovedBuild);
        return new MessageEvent(2, 3, bleNotificationRemovedBuild.toByteArray());
    }

    @Override // com.oplus.aiunit.vision.a84
    @Nullable
    public MessageEvent h(@NotNull HealthNotificationBean hnb, @NotNull Bundle watchPush) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(watchPush, "watchPush");
        f2b.o(this.tag, "convertFluid: not support old device");
        return null;
    }

    @Override // com.oplus.aiunit.vision.a84
    @Nullable
    public MessageEvent i(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        f2b.o(this.tag, "convertFluidRemoved: not support old device");
        return null;
    }

    public final int n() {
        Context applicationContext = jf8.a().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return d0d.a.a(applicationContext) ? 1 : 0;
    }
}
