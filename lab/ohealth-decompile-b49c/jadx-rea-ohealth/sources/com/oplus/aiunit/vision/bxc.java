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

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\rJ\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0003R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/bxc;", "", "<init>", "()V", "", "macAddress", "", "g", "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "", StravaActivity.FORCE, "d", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Z)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Landroid/os/Bundle;", "watchPush", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Landroid/os/Bundle;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "Lcom/oplus/aiunit/vision/no2;", DBTableConstants.BreathRateTable.CONFIG, "e", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/oplus/aiunit/vision/no2;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "f", "Lcom/oplus/aiunit/vision/a84;", "Lcom/oplus/aiunit/vision/a84;", "worker", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class bxc {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public a84 worker;

    @Nullable
    public final MessageEvent a(@NotNull HealthNotificationBean hnb, @NotNull Bundle watchPush) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(watchPush, "watchPush");
        a84 a84Var = this.worker;
        if (a84Var != null) {
            return a84Var.h(hnb, watchPush);
        }
        return null;
    }

    @Nullable
    public final MessageEvent b(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        a84 a84Var = this.worker;
        if (a84Var != null) {
            return a84Var.i(hnb);
        }
        return null;
    }

    @Nullable
    public final MessageEvent c(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        a84 a84Var = this.worker;
        if (a84Var != null) {
            return a84Var.a(hnb);
        }
        return null;
    }

    @Nullable
    public final MessageEvent d(@NotNull HealthNotificationBean hnb, boolean force) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        a84 a84Var = this.worker;
        if (a84Var != null) {
            return a84Var.c(hnb, force);
        }
        return null;
    }

    @Nullable
    public final MessageEvent e(@NotNull HealthNotificationBean hnb, @NotNull CallConfig config) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(config, "config");
        a84 a84Var = this.worker;
        if (a84Var != null) {
            return a84Var.b(hnb, config);
        }
        return null;
    }

    public final void f() {
        a84 a84Var = this.worker;
        if (a84Var != null) {
            a84Var.m();
        }
    }

    public final void g(@NotNull String macAddress) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        boolean z = this.worker instanceof a0q;
        a84 a84VarE = a84.INSTANCE.e(macAddress);
        this.worker = a84VarE;
        if (z && (a84VarE instanceof nso)) {
            nso.INSTANCE.a();
        }
    }
}
