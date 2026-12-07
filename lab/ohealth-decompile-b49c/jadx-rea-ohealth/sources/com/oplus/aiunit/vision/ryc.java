package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/ryc;", "", "<init>", "()V", "", "macAddress", "", "d", "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "sbn", "", "ignore", "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Z)Z", "Lcom/oplus/aiunit/vision/cb1;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/cb1;", "mWorker", "b", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ryc {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static boolean c;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public cb1 mWorker = new cb1();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J%\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/ryc$a;", "", "<init>", "()V", "", "nodeId", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "d", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, "", "id", "e", "(Ljava/lang/String;Ljava/lang/String;I)V", "c", "", "hasSendIntercept", "Z", "b", "()Z", "f", "(Z)V", "TAG", "Ljava/lang/String;", "PERMISSION", "INTERCEPT_ID", "I", "INTERCEPT_ID_LIGHT_ON", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ryc$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull String nodeId) {
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            hnh.l().D("NTF_Intercept_permission" + nodeId, false);
        }

        public final boolean b() {
            return ryc.c;
        }

        public final void c(@NotNull String title, @NotNull String content, int id) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Context contextA = jf8.a();
            NotificationManager notificationManager = (NotificationManager) contextA.getSystemService(NotificationManager.class);
            String string = contextA.getString(com.heytap.health.base.R$string.lib_base_default_notification_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            NotificationChannel notificationChannel = new NotificationChannel("charge_event", string, 3);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
            notificationChannel.setShowBadge(true);
            notificationChannel.setLockscreenVisibility(1);
            notificationChannel.setDescription(string);
            notificationChannel.setBypassDnd(true);
            notificationManager.createNotificationChannel(notificationChannel);
            NotificationCompat.Builder builder = new NotificationCompat.Builder(contextA, "charge_event");
            builder.setSmallIcon(R$mipmap.icon_notifycation).setContentTitle(title).setContentText(content).setStyle(new NotificationCompat.BigTextStyle().bigText(content)).setAutoCancel(true);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(contextA, "com.heytap.health.main.MainActivity"));
            intent.putExtra("jump_action", "value_jump_notification_guid");
            intent.setPackage(contextA.getPackageName());
            Notification notificationBuild = builder.setPriority(1).setCategory(NotificationCompat.CATEGORY_ALARM).setContentIntent(PendingIntent.getActivity(contextA, 0, intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE)).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            notificationManager.notify(id, notificationBuild);
        }

        public final void d() {
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            if (mwc.a(currActiveMac).t6()) {
                return;
            }
            if (hnh.l().g("NTF_Intercept_permission" + currActiveMac)) {
                return;
            }
            NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            if (companion.g(contextA)) {
                return;
            }
            Context contextA2 = jf8.a();
            int i = com.heytap.health.watch.notification.impl.R$string.notification_stub_permission;
            String string = contextA2.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = contextA2.getString(com.heytap.health.watch.notification.impl.R$string.notification_stub_permission_content_phone);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c(string, string2, 321233);
            String string3 = contextA2.getString(i);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = contextA2.getString(com.heytap.health.watch.notification.impl.R$string.notification_stub_permission_content);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            e(string3, string4, 321233);
            hnh.l().D("NTF_Intercept_permission" + currActiveMac, true);
        }

        public final void e(@NotNull String title, @NotNull String content, int id) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Context contextA = jf8.a();
            String packageName = contextA.getPackageName();
            NotificationCompat.Builder contentText = new NotificationCompat.Builder(contextA).setSmallIcon(R$mipmap.icon_notifycation).setContentTitle(title).setContentText(content);
            Intrinsics.checkNotNullExpressionValue(contentText, "setContentText(...)");
            Notification notificationBuild = contentText.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            HealthNotificationBean healthNotificationBeanA = HealthNotificationBean.INSTANCE.a(new StatusBarNotification(packageName, packageName, id, "", Process.myUid(), 0, 0, notificationBuild, Process.myUserHandle(), System.currentTimeMillis()));
            healthNotificationBeanA.setAppName(healthNotificationBeanA.getTitle());
            healthNotificationBeanA.setContentIntentId("");
            mxc.a.u(healthNotificationBeanA);
        }

        public final void f(boolean z) {
            ryc.c = z;
        }

        public Companion() {
        }
    }

    public final boolean c(@NotNull HealthNotificationBean sbn, boolean ignore) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        return this.mWorker.c(sbn, ignore);
    }

    public final void d(@NotNull String macAddress) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        this.mWorker.g(macAddress);
    }
}
