package com.heytap.health.watch.notification;

import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.commonnotification.HeytapNotificationListenerService;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.oplus.aiunit.vision.es9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR$\u0010%\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u000b¨\u0006&"}, d2 = {"Lcom/heytap/health/watch/notification/a;", "Lcom/oplus/aiunit/vision/es9;", "<init>", "()V", "listener", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/es9;)V", "Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;", "listenerService", "b", "(Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;)V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)V", "d", "onDestroy", "Landroid/os/Bundle;", "watchPush", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Landroid/os/Bundle;)V", "e", "", "Landroid/service/notification/StatusBarNotification;", "f", "()[Landroid/service/notification/StatusBarNotification;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "mListeners", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mCreateStatus", "Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;", "g", "()Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;", "setMListenerService", "mListenerService", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a implements es9 {

    @NotNull
    public static final a a = new a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentLinkedQueue<es9> mListeners = new ConcurrentLinkedQueue<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean mCreateStatus = new AtomicBoolean(false);

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static HeytapNotificationListenerService mListenerService;

    @Override // com.oplus.aiunit.vision.es9
    public void a(@NotNull HealthNotificationBean hnb, @NotNull Bundle watchPush) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(watchPush, "watchPush");
        Iterator<es9> it = mListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().a(hnb, watchPush);
        }
    }

    @Override // com.oplus.aiunit.vision.es9
    public void b(@NotNull HeytapNotificationListenerService listenerService) {
        Intrinsics.checkNotNullParameter(listenerService, "listenerService");
        mListenerService = listenerService;
        mCreateStatus.set(true);
        Iterator<es9> it = mListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().b(listenerService);
        }
    }

    @Override // com.oplus.aiunit.vision.es9
    public void c(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Iterator<es9> it = mListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().c(hnb);
        }
    }

    @Override // com.oplus.aiunit.vision.es9
    public void d(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Iterator<es9> it = mListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().d(hnb);
        }
    }

    @Override // com.oplus.aiunit.vision.es9
    public void e(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Iterator<es9> it = mListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().e(hnb);
        }
    }

    @Nullable
    public final StatusBarNotification[] f() {
        HeytapNotificationListenerService heytapNotificationListenerService;
        try {
            NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            if (!companion.g(contextA) || (heytapNotificationListenerService = mListenerService) == null) {
                return null;
            }
            return heytapNotificationListenerService.getActiveNotifications();
        } catch (Exception e) {
            f2b.g("NTF_RegisterCenter", "getActiveNotifications: " + e.getMessage());
            return null;
        }
    }

    @Nullable
    public final HeytapNotificationListenerService g() {
        return mListenerService;
    }

    public final void h(@NotNull es9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        f2b.o("NTF_RegisterCenter", "register: " + listener);
        ConcurrentLinkedQueue<es9> concurrentLinkedQueue = mListeners;
        if (!concurrentLinkedQueue.contains(listener)) {
            concurrentLinkedQueue.add(listener);
        }
        HeytapNotificationListenerService heytapNotificationListenerService = mListenerService;
        if (heytapNotificationListenerService == null || !mCreateStatus.get()) {
            return;
        }
        listener.b(heytapNotificationListenerService);
    }

    @Override // com.oplus.aiunit.vision.es9
    public void onDestroy() {
        Iterator<es9> it = mListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        mCreateStatus.set(false);
    }
}
