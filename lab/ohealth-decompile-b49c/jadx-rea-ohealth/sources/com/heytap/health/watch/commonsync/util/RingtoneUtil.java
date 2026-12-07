package com.heytap.health.watch.commonsync.util;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.Ringtone;
import android.media.RingtoneManager;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.R$string;
import com.heytap.health.watch.commonsync.util.RingtoneUtil;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.p75;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b \u0010!R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$¨\u0006'"}, d2 = {"Lcom/heytap/health/watch/commonsync/util/RingtoneUtil;", "", "<init>", "()V", "", "r", CmcdData.STREAMING_FORMAT_SS, "e", TtmlNode.TAG_P, "k", "q", "f", "Landroid/app/NotificationManager;", "b", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroid/app/NotificationManager;", "mNotificationManager", "Landroid/media/AudioManager;", "c", "g", "()Landroid/media/AudioManager;", "mAudioManager", "Landroid/media/Ringtone;", "d", "Landroid/media/Ringtone;", "mCurRingtone", "Landroid/content/IntentFilter;", CmcdData.STREAMING_FORMAT_HLS, "()Landroid/content/IntentFilter;", "mIntentFilter", "Lcom/heytap/health/watch/commonsync/util/RingtoneUtil$StopRingtoneReceiver;", "j", "()Lcom/heytap/health/watch/commonsync/util/RingtoneUtil$StopRingtoneReceiver;", "mReceiver", "", "I", "mCurAlarmVolume", "StopRingtoneReceiver", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RingtoneUtil {

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static Ringtone mCurRingtone;

    @NotNull
    public static final RingtoneUtil a = new RingtoneUtil();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mNotificationManager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.s4h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RingtoneUtil.n();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mAudioManager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t4h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RingtoneUtil.l();
        }
    });

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mIntentFilter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u4h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RingtoneUtil.m();
        }
    });

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mReceiver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.v4h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RingtoneUtil.o();
        }
    });

    /* renamed from: g, reason: from kotlin metadata */
    public static int mCurAlarmVolume = -1;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/heytap/health/watch/commonsync/util/RingtoneUtil$StopRingtoneReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StopRingtoneReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "ACTION_STOP_RINGTONE")) {
                lo4.devicePrimary.messageApi.b(new MessageEvent(1, 113, null));
                RingtoneUtil.a.s();
            }
        }
    }

    public static final AudioManager l() {
        Object systemService = jf8.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }

    public static final IntentFilter m() {
        return new IntentFilter("ACTION_STOP_RINGTONE");
    }

    public static final NotificationManager n() {
        Object systemService = jf8.a().getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    public static final StopRingtoneReceiver o() {
        return new StopRingtoneReceiver();
    }

    public final void e() {
        mCurAlarmVolume = g().getStreamVolume(4);
        int streamMaxVolume = g().getStreamMaxVolume(4);
        p75.c("RingtoneUtil", "curAlarm: " + mCurAlarmVolume + ", maxAlarm: " + streamMaxVolume);
        g().setStreamVolume(4, streamMaxVolume, 0);
    }

    public final void f() {
        i().cancel(23829);
    }

    public final AudioManager g() {
        return (AudioManager) mAudioManager.getValue();
    }

    public final IntentFilter h() {
        return (IntentFilter) mIntentFilter.getValue();
    }

    public final NotificationManager i() {
        return (NotificationManager) mNotificationManager.getValue();
    }

    public final StopRingtoneReceiver j() {
        return (StopRingtoneReceiver) mReceiver.getValue();
    }

    public final void k() {
        if (i().getNotificationChannel("com.heytap.health.international.findphone.ringtone") != null) {
            return;
        }
        String string = jf8.a().getString(R$string.lib_base_default_notification_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        NotificationChannel notificationChannel = new NotificationChannel("com.heytap.health.international.findphone.ringtone", string, 4);
        notificationChannel.setLockscreenVisibility(1);
        i().createNotificationChannel(notificationChannel);
    }

    @SuppressLint({"LaunchActivityFromNotification"})
    public final void p() {
        k();
        Context contextA = jf8.a();
        Intent intent = new Intent();
        intent.setAction("ACTION_STOP_RINGTONE");
        intent.setPackage(contextA.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(contextA, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        NotificationCompat.Builder builder = new NotificationCompat.Builder(contextA, "com.heytap.health.international.findphone.ringtone");
        builder.setSmallIcon(R$mipmap.icon_notifycation).setContentTitle(jf8.a().getString(com.heytap.health.watch.commonsync.R$string.watch_interconnection_find_my_device)).setContentText(jf8.a().getString(com.heytap.health.watch.commonsync.R$string.watch_interconnection_ringing)).setOngoing(true).setAutoCancel(true).setContentIntent(broadcast);
        i().notify(23829, builder.build());
    }

    public final void q() {
        p75.a("RingtoneUtil", "restoreVolume: " + mCurAlarmVolume);
        if (mCurAlarmVolume != -1) {
            g().setStreamVolume(4, mCurAlarmVolume, 0);
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void r() throws IllegalArgumentException {
        if (mCurRingtone == null) {
            Ringtone ringtone = RingtoneManager.getRingtone(jf8.a(), RingtoneManager.getDefaultUri(1));
            ringtone.setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(4).build());
            ringtone.setLooping(true);
            mCurRingtone = ringtone;
        }
        Ringtone ringtone2 = mCurRingtone;
        if (ringtone2 == null) {
            return;
        }
        if (ringtone2 != null && ringtone2.isPlaying()) {
            p75.c("RingtoneUtil", "startRingtone isPlaying, return");
            return;
        }
        e();
        Ringtone ringtone3 = mCurRingtone;
        if (ringtone3 != null) {
            ringtone3.play();
        }
        p();
        ContextCompat.registerReceiver(jf8.a(), j(), h(), 4);
    }

    public final void s() {
        Ringtone ringtone;
        Ringtone ringtone2 = mCurRingtone;
        if (ringtone2 != null && ringtone2.isPlaying() && (ringtone = mCurRingtone) != null) {
            ringtone.stop();
        }
        mCurRingtone = null;
        q();
        f();
        try {
            jf8.a().unregisterReceiver(j());
        } catch (Exception unused) {
        }
    }
}
