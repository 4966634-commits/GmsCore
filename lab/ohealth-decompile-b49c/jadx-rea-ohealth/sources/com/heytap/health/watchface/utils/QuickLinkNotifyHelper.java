package com.heytap.health.watchface.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.utils.QuickLinkNotifyHelper;
import com.oplus.aiunit.vision.fsp;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.zsc;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/utils/QuickLinkNotifyHelper;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/content/Context;", "context", "f", "(Landroid/content/Context;)V", "j", CmcdData.STREAM_TYPE_LIVE, "g", "Landroid/app/PendingIntent;", "d", "(Landroid/content/Context;)Landroid/app/PendingIntent;", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", CmcdData.STREAMING_FORMAT_HLS, "()Z", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "mHandler", "DismissReceiver", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class QuickLinkNotifyHelper {

    @NotNull
    public static final QuickLinkNotifyHelper a = new QuickLinkNotifyHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Handler mHandler = new Handler(Looper.getMainLooper());
    public static final int c = 8;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/heytap/health/watchface/utils/QuickLinkNotifyHelper$DismissReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DismissReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @Nullable Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.heytap.health.watchface.ACTION_DISMISS_QUICK_TRANSFER_NOTIFY")) {
                hnp.d("QuickLinkNotifyHelper", "user clicked never remind");
                QuickLinkNotifyHelper quickLinkNotifyHelper = QuickLinkNotifyHelper.a;
                quickLinkNotifyHelper.i();
                quickLinkNotifyHelper.f(context);
            }
        }
    }

    public static final boolean k(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.o9();
    }

    public static final void n() {
        a.j();
    }

    public final PendingIntent d(Context context) {
        int i = BuildCompat.isAtLeastS() ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE;
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "com.heytap.health.settings.watch.moresettings.p2p.P2PSwitchActivity");
        intent.addFlags(268435456);
        PendingIntent activity = PendingIntent.getActivity(context, 108625, intent, i);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    public final PendingIntent e(Context context) {
        int i = BuildCompat.isAtLeastS() ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE;
        Intent intent = new Intent("com.heytap.health.watchface.ACTION_DISMISS_QUICK_TRANSFER_NOTIFY");
        intent.setClass(context, DismissReceiver.class);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 108625, intent, i);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final void f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancel(108625);
        }
    }

    public final void g(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null && notificationManager.getNotificationChannel("com.heytap.health.watchface.quick_transfer") == null) {
            String string = context.getString(R$string.watch_face_quick_transfer_notify_channel);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            NotificationChannel notificationChannel = new NotificationChannel("com.heytap.health.watchface.quick_transfer", string, 4);
            notificationChannel.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    public final boolean h() {
        return zsc.b(false);
    }

    public final void i() {
        zsc.c(true);
    }

    public final void j() {
        Context contextA = jf8.a();
        if (!twc.a(contextA)) {
            hnp.d("QuickLinkNotifyHelper", "no notification permission");
            return;
        }
        if (h()) {
            hnp.d("QuickLinkNotifyHelper", "user chose never remind");
            return;
        }
        if (!((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.i7f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(QuickLinkNotifyHelper.k((uv5) obj));
            }
        })).booleanValue()) {
            hnp.d("QuickLinkNotifyHelper", "device not support p2p");
        } else if (fsp.a.a()) {
            hnp.d("QuickLinkNotifyHelper", "p2p already enabled");
        } else {
            Intrinsics.checkNotNull(contextA);
            l(contextA);
        }
    }

    public final void l(Context context) {
        g(context);
        PendingIntent pendingIntentD = d(context);
        PendingIntent pendingIntentE = e(context);
        NotificationCompat.Builder contentTitle = new NotificationCompat.Builder(context, "com.heytap.health.watchface.quick_transfer").setSmallIcon(R$mipmap.lib_base_ic_launcher).setContentTitle(context.getString(R$string.watch_face_quick_transfer_notify_title));
        int i = R$string.watch_face_quick_transfer_notify_content;
        NotificationCompat.Builder builderAddAction = contentTitle.setContentText(context.getString(i)).setStyle(new NotificationCompat.BigTextStyle().bigText(context.getString(i))).setAutoCancel(true).setContentIntent(pendingIntentD).addAction(0, context.getString(R$string.watch_face_quick_transfer_notify_no_more), pendingIntentE);
        Intrinsics.checkNotNullExpressionValue(builderAddAction, "addAction(...)");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.notify(108625, builderAddAction.build());
        }
        hnp.d("QuickLinkNotifyHelper", "notification shown");
    }

    public final void m() {
        hnp.a("QuickLinkNotifyHelper", "tryShow");
        mHandler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.h7f
            @Override // java.lang.Runnable
            public final void run() {
                QuickLinkNotifyHelper.n();
            }
        }, 5000L);
    }
}
