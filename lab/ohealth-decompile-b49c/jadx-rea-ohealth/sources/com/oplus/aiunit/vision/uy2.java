package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.BuildCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.base.R$mipmap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010JO\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0014JG\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/uy2;", "", "<init>", "()V", "", "titleStr", "contentStr", "Ljava/lang/Class;", "gotoCls", "", "ongoing", "", "Landroid/os/Parcelable;", DBAssessmentRecord.EXTRA, "", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;ZLjava/util/Map;)V", "", "notifyId", "b", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Class;ZLjava/util/Map;)V", "Landroid/app/Notification;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;ZLjava/util/Map;)Landroid/app/Notification;", "I", "CARDIO_NOTIFY_ID_DEFAULT", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularNotifyUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularNotifyUtil.kt\ncom/heytap/health/cardiovascular/util/CardiovascularNotifyUtil\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,119:1\n216#2,2:120\n*S KotlinDebug\n*F\n+ 1 CardiovascularNotifyUtil.kt\ncom/heytap/health/cardiovascular/util/CardiovascularNotifyUtil\n*L\n85#1:120,2\n*E\n"})
/* loaded from: classes8.dex */
public final class uy2 {

    @NotNull
    public static final uy2 a = new uy2();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int CARDIO_NOTIFY_ID_DEFAULT = com.heytap.health.cardiovascular.R$id.health_cardiovascular_notify_id_default;

    @NotNull
    public final Notification a(@NotNull String titleStr, @NotNull String contentStr, @NotNull Class<?> gotoCls, boolean ongoing, @Nullable Map<String, ? extends Parcelable> extra) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        Intrinsics.checkNotNullParameter(contentStr, "contentStr");
        Intrinsics.checkNotNullParameter(gotoCls, "gotoCls");
        Context contextA = jf8.a();
        int i = BuildCompat.isAtLeastS() ? 301989888 : 268435456;
        Intent intent = new Intent(contextA, gotoCls);
        if (extra != null) {
            for (Map.Entry<String, ? extends Parcelable> entry : extra.entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
        PendingIntent activity = PendingIntent.getActivity(contextA, 10014, intent, i);
        NotificationChannel notificationChannel = new NotificationChannel("cardio_notification_id", "cardio_notification_name", 3);
        notificationChannel.enableLights(false);
        notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
        notificationChannel.setShowBadge(true);
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationChannel.setLockscreenVisibility(1);
        NotificationManager notificationManager = (NotificationManager) contextA.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
        NotificationCompat.Builder autoCancel = new NotificationCompat.Builder(contextA, "cardio_notification_id").setSmallIcon(R$mipmap.lib_base_ic_launcher).setOngoing(ongoing).setContentTitle(titleStr).setContentText(contentStr).setContentIntent(activity).setPriority(0).setAutoCancel(true);
        Intrinsics.checkNotNullExpressionValue(autoCancel, "setAutoCancel(...)");
        Notification notificationBuild = autoCancel.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final void b(int notifyId, @NotNull String titleStr, @NotNull String contentStr, @NotNull Class<?> gotoCls, boolean ongoing, @Nullable Map<String, ? extends Parcelable> extra) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        Intrinsics.checkNotNullParameter(contentStr, "contentStr");
        Intrinsics.checkNotNullParameter(gotoCls, "gotoCls");
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(jf8.a());
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        notificationManagerCompatFrom.notify(notifyId, a(titleStr, contentStr, gotoCls, ongoing, extra));
    }

    public final void c(@NotNull String titleStr, @NotNull String contentStr, @NotNull Class<?> gotoCls, boolean ongoing, @Nullable Map<String, ? extends Parcelable> extra) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        Intrinsics.checkNotNullParameter(contentStr, "contentStr");
        Intrinsics.checkNotNullParameter(gotoCls, "gotoCls");
        b(CARDIO_NOTIFY_ID_DEFAULT, titleStr, contentStr, gotoCls, ongoing, extra);
    }
}
