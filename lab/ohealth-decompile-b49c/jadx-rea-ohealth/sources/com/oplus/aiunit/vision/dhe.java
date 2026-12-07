package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.cast.notification.SportCastNotificationChannelLocalizer;
import com.heytap.sports.cast.phone.PhoneNotificationStyle;
import com.heytap.sports.cast.phone.PhoneSportCastManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b \u0010\u001fJ!\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/dhe;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/fge;", "data", "Lcom/heytap/health/sport/model/MovingGoal;", "movingGoal", "Landroid/app/Notification;", "b", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/fge;Lcom/heytap/health/sport/model/MovingGoal;)Landroid/app/Notification;", "c", "(Landroid/content/Context;Lcom/heytap/health/sport/model/MovingGoal;)Landroid/app/Notification;", "", "iconRes", "Landroid/graphics/Bitmap;", "e", "(Landroid/content/Context;I)Landroid/graphics/Bitmap;", "", "f", "(Landroid/content/Context;)V", "g", "", Constants.EXTRA_INTENT_ACTION, "requestCode", "Landroid/app/PendingIntent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;I)Landroid/app/PendingIntent;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Lcom/heytap/health/sport/model/MovingGoal;)Landroid/app/PendingIntent;", "j", "Landroid/content/Intent;", "intent", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Intent;Lcom/heytap/health/sport/model/MovingGoal;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportLiveNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportLiveNotificationBuilder.kt\ncom/heytap/sports/cast/phone/PhoneSportLiveNotificationBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,292:1\n1#2:293\n*E\n"})
/* loaded from: classes7.dex */
public final class dhe {

    @NotNull
    public static final dhe a = new dhe();

    public static /* synthetic */ Notification d(dhe dheVar, Context context, MovingGoal movingGoal, int i, Object obj) {
        if ((i & 2) != 0) {
            movingGoal = null;
        }
        return dheVar.c(context, movingGoal);
    }

    public final PendingIntent a(Context context, String action, int requestCode) {
        PendingIntent broadcast = PendingIntent.getBroadcast(context, requestCode, new Intent(action).setPackage(context.getPackageName()), 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    @NotNull
    public final Notification b(@NotNull Context context, @NotNull PhoneSportDisplayData data, @Nullable MovingGoal movingGoal) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        f(context);
        i8k i8kVar = i8k.a;
        String strB = i8k.b(i8kVar, context, data.getSportMode(), null, 4, null);
        fhe fheVar = fhe.a;
        String distanceText = data.getDistanceText();
        e13 e13Var = e13.a;
        String strB2 = e13Var.b();
        String caloriesText = data.getCaloriesText();
        Integer intOrNull = StringsKt.toIntOrNull(data.getCaloriesText());
        String strC = fheVar.c(distanceText, strB2, caloriesText, e13Var.a(intOrNull != null ? intOrNull.intValue() : 0));
        int i = Build.VERSION.SDK_INT;
        e5k e5kVar = e5k.a;
        PhoneNotificationStyle phoneNotificationStyleD = fheVar.d(i, e5kVar.a(), l5d.f(), e5kVar.c());
        PhoneNotificationContent phoneNotificationContentA = fheVar.a(phoneNotificationStyleD, strB, data.getDurationText(), strC);
        boolean zQ0 = PhoneSportCastManager.a.q0(phoneNotificationContentA.getAttachCustomCard());
        String string = context.getString(data.getIsPaused() ? com.heytap.sports.sportcast.R$string.sport_cast_watch_notification_action_resume : com.heytap.sports.sportcast.R$string.sport_cast_watch_notification_action_pause);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_notification_action_change_float);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        PendingIntent pendingIntentJ = j(context, movingGoal);
        PendingIntent pendingIntentH = h(context, movingGoal);
        PendingIntent pendingIntentA = a(context, "com.heytap.sports.phone.ACTION_PAUSE_RESUME", 561501);
        NotificationCompat.Builder contentIntent = new NotificationCompat.Builder(context, "com.heytap.watch.sport.live").setOngoing(true).setOnlyAlertOnce(true).setSound(null).setVibrate(new long[]{0}).setContentTitle(phoneNotificationContentA.getTitle()).setContentIntent(pendingIntentH);
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        contentIntent.addAction(new NotificationCompat.Action.Builder((IconCompat) null, string, pendingIntentA).setAuthenticationRequired(true).build());
        contentIntent.addAction(new NotificationCompat.Action.Builder((IconCompat) null, string2, pendingIntentJ).build());
        String contentText = phoneNotificationContentA.getContentText();
        if (contentText != null) {
            contentIntent.setContentText(contentText);
        }
        String subText = phoneNotificationContentA.getSubText();
        if (subText != null) {
            contentIntent.setSubText(subText);
        }
        if (phoneNotificationStyleD == PhoneNotificationStyle.LEGACY_BIG_TEXT) {
            contentIntent.setStyle(new NotificationCompat.BigTextStyle().bigText(phoneNotificationContentA.getContentText()));
        }
        if (phoneNotificationContentA.getShowWhen()) {
            contentIntent.setShowWhen(true);
            contentIntent.setWhen(System.currentTimeMillis());
        }
        Bitmap bitmapE = e(context, i8kVar.e(data.getSportMode()));
        if (phoneNotificationContentA.getUseLargeSportIcon()) {
            contentIntent.setLargeIcon(bitmapE);
            contentIntent.setSmallIcon(com.heytap.sports.sportcast.R$drawable.sport_cast_ic_health);
        } else {
            contentIntent.setSmallIcon(IconCompat.createWithBitmap(bitmapE));
        }
        Notification notificationBuild = contentIntent.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        if (phoneNotificationContentA.getRequestPromoted()) {
            notificationBuild.extras.putBoolean("android.requestPromotedOngoing", true);
            notificationBuild.extras.putString("android.shortCriticalText", data.getDurationText());
        }
        if (phoneNotificationContentA.getAttachCustomCard()) {
            String string3 = context.getString(com.heytap.sports.sportcast.R$string.sport_cast_watch_notification_paused);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            che cheVar = che.a;
            String durationText = data.getDurationText();
            String distanceText2 = data.getDistanceText();
            String strB3 = e13Var.b();
            String caloriesText2 = data.getCaloriesText();
            Integer intOrNull2 = StringsKt.toIntOrNull(data.getCaloriesText());
            String strA = e13Var.a(intOrNull2 != null ? intOrNull2.intValue() : 0);
            Icon iconCreateWithBitmap = Icon.createWithBitmap(bitmapE);
            Intrinsics.checkNotNullExpressionValue(iconCreateWithBitmap, "createWithBitmap(...)");
            cheVar.a(context, notificationBuild, strB, durationText, distanceText2, strB3, caloriesText2, strA, iconCreateWithBitmap, data.getIsPaused(), data.getSportMode(), string, string2, string3, pendingIntentA, pendingIntentJ, zQ0);
        }
        return notificationBuild;
    }

    @NotNull
    public final Notification c(@NotNull Context context, @Nullable MovingGoal movingGoal) {
        Intrinsics.checkNotNullParameter(context, "context");
        g(context);
        Notification notificationBuild = new NotificationCompat.Builder(context, "com.heytap.sports.phone.float_surface").setSmallIcon(R$mipmap.lib_base_ic_launcher).setOngoing(true).setOnlyAlertOnce(true).setSilent(true).setSound(null).setVibrate(new long[]{0}).setContentTitle(context.getString(com.heytap.sports.sportcast.R$string.sport_cast_phone_float_surface_notification)).setContentIntent(h(context, movingGoal)).setPriority(-2).setCategory(NotificationCompat.CATEGORY_SERVICE).setVisibility(-1).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        notificationBuild.extras.putBoolean("android.requestPromotedOngoing", false);
        notificationBuild.extras.remove("android.shortCriticalText");
        return notificationBuild;
    }

    public final Bitmap e(Context context, int iconRes) {
        return a3k.b(a3k.a, context, iconRes, new SportIconBackgroundSpec(-14162584, null, null, 6, null), 24.0f, ViewCompat.MEASURED_STATE_MASK, 0.0f, -14162584, 32, null);
    }

    public final void f(Context context) {
        SportCastNotificationChannelLocalizer.a.b(context);
    }

    public final void g(Context context) {
        Object systemService = context.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        if (notificationManager == null) {
            return;
        }
        SportCastNotificationChannelLocalizer sportCastNotificationChannelLocalizer = SportCastNotificationChannelLocalizer.a;
        String strF = sportCastNotificationChannelLocalizer.f(context, com.heytap.sports.sportcast.R$string.sport_cast_phone_float_surface_notification);
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.heytap.sports.phone.float_surface");
        if (notificationChannel != null) {
            sportCastNotificationChannelLocalizer.a(notificationManager, notificationChannel, strF, "com.heytap.sports.phone.float_surface");
            return;
        }
        NotificationChannel notificationChannel2 = new NotificationChannel("com.heytap.sports.phone.float_surface", strF, 2);
        notificationChannel2.enableLights(false);
        notificationChannel2.enableVibration(false);
        notificationChannel2.setVibrationPattern(new long[]{0});
        notificationChannel2.setSound(null, null);
        notificationChannel2.setLockscreenVisibility(-1);
        notificationChannel2.setShowBadge(false);
        notificationManager.createNotificationChannel(notificationChannel2);
    }

    public final PendingIntent h(Context context, MovingGoal movingGoal) {
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "com.heytap.sports.move.moving.MovingActivity");
        intent.addFlags(805306368);
        a.i(intent, movingGoal);
        intent.setData(Uri.parse("phone_sport://open_moving"));
        PendingIntent activity = PendingIntent.getActivity(context, 561499, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    public final void i(Intent intent, MovingGoal movingGoal) {
        if (movingGoal == null && (movingGoal = ehe.a.a()) == null) {
            return;
        }
        intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", movingGoal);
    }

    public final PendingIntent j(Context context, MovingGoal movingGoal) {
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "com.heytap.sports.move.moving.MovingActivity");
        intent.putExtra("extra_phone_sport_switch_to_float", true);
        a.i(intent, movingGoal);
        intent.addFlags(805306368);
        intent.setData(Uri.parse("phone_sport://switch_float"));
        PendingIntent activity = PendingIntent.getActivity(context, 561503, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }
}
