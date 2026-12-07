package com.heytap.sports.cast.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import android.service.notification.StatusBarNotification;
import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.vision.eyj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.orf;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\u001f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/sports/cast/notification/SportCastNotificationChannelLocalizer;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "c", "(Landroid/content/Context;)V", "d", "b", "", "resId", "", "f", "(Landroid/content/Context;I)Ljava/lang/String;", "Landroid/app/NotificationManager;", "nm", "channelId", "name", "g", "(Landroid/app/NotificationManager;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/NotificationChannel;", AppConfig.CHANNEL, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;Ljava/lang/String;Ljava/lang/String;)V", "e", "(Landroid/content/Context;Landroid/app/NotificationManager;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "installed", "com/heytap/sports/cast/notification/SportCastNotificationChannelLocalizer$localeReceiver$1", "Lcom/heytap/sports/cast/notification/SportCastNotificationChannelLocalizer$localeReceiver$1;", "localeReceiver", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastNotificationChannelLocalizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastNotificationChannelLocalizer.kt\ncom/heytap/sports/cast/notification/SportCastNotificationChannelLocalizer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,145:1\n12637#2,2:146\n*S KotlinDebug\n*F\n+ 1 SportCastNotificationChannelLocalizer.kt\ncom/heytap/sports/cast/notification/SportCastNotificationChannelLocalizer\n*L\n102#1:146,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportCastNotificationChannelLocalizer {

    @NotNull
    public static final SportCastNotificationChannelLocalizer a = new SportCastNotificationChannelLocalizer();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean installed = new AtomicBoolean(false);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final SportCastNotificationChannelLocalizer$localeReceiver$1 localeReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.cast.notification.SportCastNotificationChannelLocalizer$localeReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Context applicationContext;
            if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.LOCALE_CHANGED") || context == null || (applicationContext = context.getApplicationContext()) == null) {
                return;
            }
            f2b.o("SportCastChannelName", "LOCALE_CHANGED, refresh existing channel names");
            SportCastNotificationChannelLocalizer.a.d(applicationContext);
        }
    };
    public static final int d = 8;

    public final void a(@NotNull NotificationManager nm, @NotNull NotificationChannel channel, @NotNull String name, @NotNull String channelId) {
        Intrinsics.checkNotNullParameter(nm, "nm");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        CharSequence name2 = channel.getName();
        String string = name2 != null ? name2.toString() : null;
        if (string == null) {
            string = "";
        }
        if (Intrinsics.areEqual(string, name)) {
            return;
        }
        channel.setName(name);
        nm.createNotificationChannel(channel);
        f2b.o("SportCastChannelName", "update channel name id=" + channelId + " from=" + string + " to=" + name);
    }

    public final void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (notificationManager == null) {
            return;
        }
        String strF = f(context, eyj.a.a());
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.heytap.watch.sport.live");
        if (notificationChannel != null) {
            a(notificationManager, notificationChannel, strF, "com.heytap.watch.sport.live");
            return;
        }
        NotificationChannel notificationChannel2 = new NotificationChannel("com.heytap.watch.sport.live", strF, 3);
        notificationChannel2.enableLights(false);
        notificationChannel2.enableVibration(false);
        notificationChannel2.setVibrationPattern(new long[]{0});
        notificationChannel2.setSound(null, null);
        notificationChannel2.setLockscreenVisibility(1);
        notificationChannel2.setShowBadge(false);
        notificationManager.createNotificationChannel(notificationChannel2);
        f2b.o("SportCastChannelName", "create sport channel id=com.heytap.watch.sport.live name=" + strF);
    }

    public final void c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        d(applicationContext);
        if (installed.compareAndSet(false, true)) {
            orf.a(applicationContext, localeReceiver, new IntentFilter("android.intent.action.LOCALE_CHANGED"), 2);
        }
    }

    public final void d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (notificationManager == null) {
            return;
        }
        g(notificationManager, "com.heytap.watch.sport.live", f(context, eyj.a.a()));
        g(notificationManager, "com.heytap.sports.phone.float_surface", f(context, R$string.sport_cast_phone_float_surface_notification));
        e(context, notificationManager);
    }

    public final void e(Context context, NotificationManager nm) {
        int i;
        if (nm.getNotificationChannel("com.heytap.sports.phone.live") == null) {
            return;
        }
        try {
            StatusBarNotification[] activeNotifications = nm.getActiveNotifications();
            Intrinsics.checkNotNullExpressionValue(activeNotifications, "getActiveNotifications(...)");
        } catch (Throwable th) {
            f2b.v("SportCastChannelName", "activeNotifications failed: " + th.getMessage());
        }
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            if (Intrinsics.areEqual(statusBarNotification.getNotification().getChannelId(), "com.heytap.sports.phone.live")) {
                f2b.o("SportCastChannelName", "skip delete legacy channel id=com.heytap.sports.phone.live, notification still posted");
                return;
            }
        }
        if (nm.getNotificationChannel("com.heytap.watch.sport.live") == null) {
            b(context);
        }
        nm.deleteNotificationChannel("com.heytap.sports.phone.live");
        f2b.o("SportCastChannelName", "deleted legacy phone channel id=com.heytap.sports.phone.live");
    }

    @NotNull
    public final String f(@NotNull Context context, @StringRes int resId) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
        Intrinsics.checkNotNullExpressionValue(locales, "getLocales(...)");
        if (locales.isEmpty()) {
            String string = context.getString(resId);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocales(locales);
        String string2 = context.createConfigurationContext(configuration).getString(resId);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final void g(@NotNull NotificationManager nm, @NotNull String channelId, @NotNull String name) {
        NotificationChannel notificationChannel;
        Intrinsics.checkNotNullParameter(nm, "nm");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() == 0 || (notificationChannel = nm.getNotificationChannel(channelId)) == null) {
            return;
        }
        a(nm, notificationChannel, name, channelId);
    }
}
