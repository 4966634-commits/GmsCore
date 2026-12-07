package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$mipmap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\n\u0010\u000bJA\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001a\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/j1d;", "", "<init>", "()V", "", "titleStr", "contentStr", "Ljava/lang/Class;", "gotoCls", "Landroid/app/Notification;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Landroid/app/Notification;", "", "ongoing", "Lkotlin/Pair;", "Landroid/app/NotificationManager;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;Z)Lkotlin/Pair;", "", "I", "SLEEP_NOTIFY_ID_DEFAULT", "c", "SLEEP_NOTIFY_ID_FOREGROUND", "d", "SLEEP_AUDIO_NOTIFY_ID_FOREGROUND", "e", "SLEEP_AUDIO_NOTIFY_ID_AUTOMATIC", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class j1d {

    @NotNull
    public static final j1d a = new j1d();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int SLEEP_NOTIFY_ID_DEFAULT = com.heytap.health.sleep.R$id.health_sleep_notify_id_default;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    public static int SLEEP_NOTIFY_ID_FOREGROUND = com.heytap.health.sleep.R$id.health_sleep_notify_id_foreground;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public static int SLEEP_AUDIO_NOTIFY_ID_FOREGROUND = com.heytap.health.sleep.R$id.health_sleep_audio_notify_id_foreground;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public static int SLEEP_AUDIO_NOTIFY_ID_AUTOMATIC = com.heytap.health.sleep.R$id.health_sleep_audio_notify_id_automatic;
    public static final int f = 8;

    @NotNull
    public final Notification a(@NotNull String titleStr, @NotNull String contentStr, @NotNull Class<?> gotoCls) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        Intrinsics.checkNotNullParameter(contentStr, "contentStr");
        Intrinsics.checkNotNullParameter(gotoCls, "gotoCls");
        return b(titleStr, contentStr, gotoCls, true).getFirst();
    }

    public final Pair<Notification, NotificationManager> b(String titleStr, String contentStr, Class<?> gotoCls, boolean ongoing) {
        Context contextA = jf8.a();
        PendingIntent activity = PendingIntent.getActivity(contextA, 10011, new Intent(contextA, gotoCls), Build.VERSION.SDK_INT >= 31 ? 301989888 : 268435456);
        zwc zwcVar = zwc.a;
        NotificationChannel notificationChannel = new NotificationChannel(zwcVar.h().getChannelId(), zwcVar.h().getChannelName(), 3);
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
        NotificationCompat.Builder autoCancel = new NotificationCompat.Builder(contextA, zwcVar.h().getChannelId()).setSmallIcon(R$mipmap.lib_base_ic_launcher).setOngoing(ongoing).setContentTitle(titleStr).setContentText(contentStr).setContentIntent(activity).setPriority(0).setAutoCancel(true);
        Intrinsics.checkNotNullExpressionValue(autoCancel, "setAutoCancel(...)");
        return new Pair<>(autoCancel.build(), notificationManager);
    }
}
