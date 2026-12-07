package com.oplus.aiunit.vision;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$mipmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/nyc;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "message", "Landroid/app/PendingIntent;", "contentIntent", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Landroid/app/PendingIntent;)V", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class nyc {

    @NotNull
    public static final nyc a = new nyc();

    public final void a(@NotNull String title, @NotNull String message, @Nullable PendingIntent contentIntent) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        Object systemService = contextA.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.createNotificationChannel(new NotificationChannel("common_channel", contextA.getString(com.heytap.health.base.R$string.lib_base_default_notification_name), 3));
        NotificationCompat.Builder when = new NotificationCompat.Builder(contextA, "common_channel").setContentIntent(contentIntent).setSmallIcon(R$mipmap.icon_notifycation).setAutoCancel(true).setWhen(System.currentTimeMillis());
        Intrinsics.checkNotNullExpressionValue(when, "setWhen(...)");
        if (!TextUtils.isEmpty(message)) {
            when.setContentText(message);
        }
        if (!TextUtils.isEmpty(title)) {
            when.setContentTitle(title);
        }
        notificationManager.notify(1, when.build());
    }
}
