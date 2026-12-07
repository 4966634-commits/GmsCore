package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.impl.transceiver.GmailNotification;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001 \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\u0019R0\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c0\u001bj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/hg8;", "", "Lcom/oplus/aiunit/vision/mxc;", "eventManager", "<init>", "(Lcom/oplus/aiunit/vision/mxc;)V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "", "d", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)V", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/mxc;", "e", "()Lcom/oplus/aiunit/vision/mxc;", "", "b", "Ljava/lang/String;", "mTag", "", "c", "I", "mWhat", "", "J", "mDelay", "Ljava/util/LinkedHashMap;", "Lcom/heytap/health/watch/notification/impl/transceiver/GmailNotification;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "mCache", "com/oplus/aiunit/vision/hg8$a", "Lcom/oplus/aiunit/vision/hg8$a;", "mHandler", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class hg8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final mxc eventManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String mTag;

    /* renamed from: c, reason: from kotlin metadata */
    public final int mWhat;

    /* renamed from: d, reason: from kotlin metadata */
    public final long mDelay;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, GmailNotification> mCache;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final a mHandler;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/hg8$a", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            hg8 hg8Var = hg8.this;
            synchronized (hg8Var) {
                try {
                    if (msg.what == hg8Var.mWhat) {
                        int size = hg8Var.mCache.size();
                        Iterator it = hg8Var.mCache.entrySet().iterator();
                        int i = 0;
                        int i2 = 0;
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            int count = ((GmailNotification) entry.getValue()).getCount();
                            if (count > 0) {
                                i++;
                                hg8Var.getEventManager().s(((GmailNotification) entry.getValue()).getHnb());
                            } else if (count < 0) {
                                i2++;
                                hg8Var.getEventManager().w(((GmailNotification) entry.getValue()).getHnb());
                            }
                            it.remove();
                        }
                        f2b.o(hg8Var.mTag, "handleMessage: origin=" + size + ", post=" + i + ", remove=" + i2);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public hg8(@NotNull mxc eventManager) {
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        this.eventManager = eventManager;
        this.mTag = "NTF_GmailController";
        this.mWhat = 12345;
        this.mDelay = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        this.mCache = new LinkedHashMap<>();
        this.mHandler = new a(Looper.getMainLooper());
    }

    public final void d(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        synchronized (this) {
            try {
                String key = hnb.getKey();
                GmailNotification gmailNotification = this.mCache.get(key);
                if (gmailNotification == null) {
                    this.mCache.put(key, new GmailNotification(key, 1, hnb));
                    f2b.o(this.mTag, "add: " + key + ", first init");
                } else {
                    gmailNotification.setCount(gmailNotification.getCount() + 1);
                    f2b.o(this.mTag, "add: " + key + ", count++");
                }
                this.mHandler.removeMessages(this.mWhat);
                this.mHandler.sendEmptyMessageDelayed(this.mWhat, this.mDelay);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final mxc getEventManager() {
        return this.eventManager;
    }

    public final void f(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        synchronized (this) {
            try {
                String key = hnb.getKey();
                GmailNotification gmailNotification = this.mCache.get(key);
                if (gmailNotification == null) {
                    this.mCache.put(key, new GmailNotification(key, -1, hnb));
                    f2b.o(this.mTag, "remove: " + key + ", first init");
                } else {
                    gmailNotification.setCount(gmailNotification.getCount() - 1);
                    f2b.o(this.mTag, "remove: " + key + ", count--");
                }
                this.mHandler.removeMessages(this.mWhat);
                this.mHandler.sendEmptyMessageDelayed(this.mWhat, this.mDelay);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
