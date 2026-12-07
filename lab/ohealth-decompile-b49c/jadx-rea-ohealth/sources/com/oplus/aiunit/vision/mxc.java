package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.commonnotification.HeytapNotificationListenerService;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watch.notification.impl.module.NotificationModule;
import com.oplus.aiunit.vision.i38;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.mxc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0003J\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001aJ\u0015\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010 \u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u0003R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010)R\"\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/mxc;", "Lcom/oplus/aiunit/vision/es9;", "<init>", "()V", "Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;", "listenerService", "", "b", "(Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;)V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "c", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)V", CmcdData.STREAMING_FORMAT_SS, "u", "d", "Landroid/os/Bundle;", "watchPush", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Landroid/os/Bundle;)V", "e", "w", "onDestroy", "", "macAddress", "G", "(Ljava/lang/String;)V", "C", "key", "D", "packageName", ExifInterface.LONGITUDE_EAST, TtmlNode.TAG_P, "(Ljava/lang/String;)Lcom/heytap/health/watch/notification/HealthNotificationBean;", UserInfo.SEX_FEMALE, "Lcom/oplus/aiunit/vision/ryc;", "Lcom/oplus/aiunit/vision/ryc;", "mIntercept", "Lcom/oplus/aiunit/vision/bxc;", "Lcom/oplus/aiunit/vision/bxc;", "mEventConverter", "Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;", "mListenerService", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "mSbnCache", "Lcom/oplus/aiunit/vision/y5a;", "f", "Lcom/oplus/aiunit/vision/y5a;", "mIncomingProgression", "Lcom/oplus/aiunit/vision/hg8;", "g", "Lcom/oplus/aiunit/vision/hg8;", "mGmailController", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class mxc implements es9 {

    @NotNull
    public static final mxc a;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ryc mIntercept;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final bxc mEventConverter;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static HeytapNotificationListenerService mListenerService;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static ConcurrentHashMap<String, HealthNotificationBean> mSbnCache;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final y5a mIncomingProgression;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final hg8 mGmailController;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/mxc$a", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements jp4.b {
        public final /* synthetic */ HealthNotificationBean a;

        public a(HealthNotificationBean healthNotificationBean) {
            this.a = healthNotificationBean;
        }

        public static final void c(HealthNotificationBean healthNotificationBean) {
            mxc.mSbnCache.put(healthNotificationBean.getKey(), healthNotificationBean);
            f2b.o("NTF_EventManager", "onForceSendResult: cache sbn " + healthNotificationBean.getKey());
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            if (success) {
                NotificationModule notificationModule = NotificationModule.a;
                final HealthNotificationBean healthNotificationBean = this.a;
                notificationModule.n(new Runnable() { // from class: com.oplus.aiunit.vision.lxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        mxc.a.c(healthNotificationBean);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/mxc$b", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements jp4.b {
        public final /* synthetic */ HealthNotificationBean a;

        public b(HealthNotificationBean healthNotificationBean) {
            this.a = healthNotificationBean;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(HealthNotificationBean healthNotificationBean) {
            mxc.mSbnCache.remove(healthNotificationBean.getKey());
            f2b.o("NTF_EventManager", "onSendResult: force remove sbn cache " + healthNotificationBean.getKey());
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            if (success) {
                NotificationModule notificationModule = NotificationModule.a;
                final HealthNotificationBean healthNotificationBean = this.a;
                notificationModule.n(new Runnable() { // from class: com.oplus.aiunit.vision.nxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        mxc.b.c(healthNotificationBean);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/mxc$c", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements jp4.b {
        public final /* synthetic */ HealthNotificationBean a;

        public c(HealthNotificationBean healthNotificationBean) {
            this.a = healthNotificationBean;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(HealthNotificationBean healthNotificationBean) {
            mxc.mSbnCache.put(healthNotificationBean.getKey(), healthNotificationBean);
            f2b.o("NTF_EventManager", "onSendResult: cache sbn " + healthNotificationBean.getKey());
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            if (success) {
                NotificationModule notificationModule = NotificationModule.a;
                final HealthNotificationBean healthNotificationBean = this.a;
                notificationModule.n(new Runnable() { // from class: com.oplus.aiunit.vision.oxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        mxc.c.c(healthNotificationBean);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/mxc$d", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements jp4.b {
        public final /* synthetic */ HealthNotificationBean a;

        public d(HealthNotificationBean healthNotificationBean) {
            this.a = healthNotificationBean;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(HealthNotificationBean healthNotificationBean) {
            mxc.mSbnCache.remove(healthNotificationBean.getKey());
            f2b.o("NTF_EventManager", "onSendResult: remove sbn " + healthNotificationBean.getKey());
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            if (success) {
                NotificationModule notificationModule = NotificationModule.a;
                final HealthNotificationBean healthNotificationBean = this.a;
                notificationModule.n(new Runnable() { // from class: com.oplus.aiunit.vision.pxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        mxc.d.c(healthNotificationBean);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/mxc$e", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements jp4.b {
        public final /* synthetic */ HealthNotificationBean a;

        public e(HealthNotificationBean healthNotificationBean) {
            this.a = healthNotificationBean;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(HealthNotificationBean healthNotificationBean) {
            mxc.mSbnCache.put(healthNotificationBean.getKey(), healthNotificationBean);
            f2b.o("NTF_EventManager", "onSendResult: cache sbn " + healthNotificationBean.getKey());
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            if (success) {
                NotificationModule notificationModule = NotificationModule.a;
                final HealthNotificationBean healthNotificationBean = this.a;
                notificationModule.n(new Runnable() { // from class: com.oplus.aiunit.vision.qxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        mxc.e.c(healthNotificationBean);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/mxc$f", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements jp4.b {
        public final /* synthetic */ HealthNotificationBean a;

        public f(HealthNotificationBean healthNotificationBean) {
            this.a = healthNotificationBean;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(HealthNotificationBean healthNotificationBean) {
            mxc.mSbnCache.remove(healthNotificationBean.getKey());
            f2b.o("NTF_EventManager", "onSendResult: remove sbn cache " + healthNotificationBean.getKey());
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            if (success) {
                NotificationModule notificationModule = NotificationModule.a;
                final HealthNotificationBean healthNotificationBean = this.a;
                notificationModule.n(new Runnable() { // from class: com.oplus.aiunit.vision.rxc
                    @Override // java.lang.Runnable
                    public final void run() {
                        mxc.f.c(healthNotificationBean);
                    }
                });
            }
        }
    }

    static {
        mxc mxcVar = new mxc();
        a = mxcVar;
        mIntercept = new ryc();
        mEventConverter = new bxc();
        mSbnCache = new ConcurrentHashMap<>();
        mIncomingProgression = new y5a();
        mGmailController = new hg8(mxcVar);
    }

    public static final void A(HealthNotificationBean healthNotificationBean) {
        MessageEvent messageEventC;
        qyc qycVar = qyc.a;
        if (qycVar.d()) {
            f2b.v("NTF_Intercept", "parent mode");
            return;
        }
        if (healthNotificationBean.getOrigin() instanceof StatusBarNotification) {
            i38.Companion aVar = i38.INSTANCE;
            Object origin = healthNotificationBean.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            aVar.a((StatusBarNotification) origin);
        }
        if (qycVar.f(healthNotificationBean.getPackageName())) {
            f2b.v("NTF_Intercept", "ignore package");
            return;
        }
        if (Intrinsics.areEqual(healthNotificationBean.getPackageName(), "com.google.android.gm")) {
            if (lo4.managerApi.isCurrentConnected()) {
                mGmailController.d(healthNotificationBean);
                return;
            } else {
                f2b.v("NTF_Intercept", "node is null");
                return;
            }
        }
        y5a y5aVar = mIncomingProgression;
        bxc bxcVar = mEventConverter;
        y5aVar.b(healthNotificationBean, bxcVar);
        if (mIntercept.c(healthNotificationBean, false) || (messageEventC = bxcVar.c(healthNotificationBean)) == null) {
            return;
        }
        lo4.deviceMultiple.messageApi.i(lo4.managerApi.m(), messageEventC, new e(healthNotificationBean));
    }

    public static final void B(HealthNotificationBean healthNotificationBean) {
        if (qyc.a.f(healthNotificationBean.getPackageName())) {
            f2b.v("NTF_Intercept", "ignore package");
            return;
        }
        if (Intrinsics.areEqual(healthNotificationBean.getPackageName(), "com.google.android.gm")) {
            mGmailController.f(healthNotificationBean);
            return;
        }
        MessageEvent messageEventD = mEventConverter.d(healthNotificationBean, false);
        if (messageEventD != null) {
            lo4.deviceMultiple.messageApi.i(lo4.managerApi.m(), messageEventD, new f(healthNotificationBean));
        }
    }

    public static final void q() {
        com.heytap.health.watch.notification.impl.whitelist.a.a.w();
    }

    public static final void r() {
        com.heytap.health.watch.notification.impl.whitelist.a.a.w();
    }

    public static final void t(HealthNotificationBean healthNotificationBean) {
        if (qyc.a.d()) {
            f2b.v("NTF_Intercept", "parent mode");
        } else {
            if (mIntercept.c(healthNotificationBean, true)) {
                return;
            }
            a.u(healthNotificationBean);
        }
    }

    public static final void v(HealthNotificationBean healthNotificationBean) {
        if (qyc.a.f(healthNotificationBean.getPackageName())) {
            f2b.v("NTF_Intercept", "ignore package");
            return;
        }
        MessageEvent messageEventC = mEventConverter.c(healthNotificationBean);
        if (messageEventC != null) {
            ip4 ip4Var = lo4.managerApi;
            if (ip4Var.getActiveNodeId() != null) {
                lo4.deviceMultiple.messageApi.i(ip4Var.m(), messageEventC, new a(healthNotificationBean));
            }
        }
    }

    public static final void x(HealthNotificationBean healthNotificationBean) {
        if (qyc.a.f(healthNotificationBean.getPackageName())) {
            f2b.v("NTF_Intercept", "ignore package");
            return;
        }
        MessageEvent messageEventD = mEventConverter.d(healthNotificationBean, true);
        if (messageEventD != null) {
            lo4.deviceMultiple.messageApi.i(lo4.managerApi.m(), messageEventD, new b(healthNotificationBean));
        }
    }

    public static final void y(HealthNotificationBean healthNotificationBean, Bundle bundle) {
        MessageEvent messageEventA = mEventConverter.a(healthNotificationBean, bundle);
        if (messageEventA != null) {
            lo4.devicePrimary.messageApi.d(messageEventA, new c(healthNotificationBean));
        }
    }

    public static final void z(HealthNotificationBean healthNotificationBean) {
        MessageEvent messageEventB = mEventConverter.b(healthNotificationBean);
        if (messageEventB != null) {
            lo4.devicePrimary.messageApi.d(messageEventB, new d(healthNotificationBean));
        }
    }

    public final void C() {
        try {
            f2b.o("NTF_EventManager", "removeAll: clear");
            mSbnCache.clear();
            HeytapNotificationListenerService heytapNotificationListenerService = mListenerService;
            if (heytapNotificationListenerService != null) {
                heytapNotificationListenerService.cancelAllNotifications();
            }
        } catch (Exception e2) {
            NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            boolean zG = companion.g(contextA);
            f2b.v("NTF_EventManager", "removeAllSbn: " + e2.getMessage() + ", enable=" + zG);
        }
    }

    public final void D(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            f2b.o("NTF_EventManager", "removeSbn: " + key);
            mSbnCache.remove(key);
            HeytapNotificationListenerService heytapNotificationListenerService = mListenerService;
            if (heytapNotificationListenerService != null) {
                heytapNotificationListenerService.cancelNotification(key);
            }
        } catch (Exception e2) {
            NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            boolean zG = companion.g(contextA);
            f2b.v("NTF_EventManager", "removeSbn: " + e2.getMessage() + ", enable=" + zG);
        }
    }

    public final void E(@NotNull String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        f2b.o("NTF_EventManager", "removeSbnByPackage: packageName=" + packageName);
        Enumeration<String> enumerationKeys = mSbnCache.keys();
        Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
        Iterator it = CollectionsKt.iterator(enumerationKeys);
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.checkNotNull(str);
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) packageName, false, 2, (Object) null)) {
                mSbnCache.remove(str);
                f2b.o("NTF_EventManager", "removeSbnByPackage: key=" + str);
            }
        }
    }

    public final void F() {
        mEventConverter.f();
    }

    public final void G(@NotNull String macAddress) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        mIntercept.d(macAddress);
        mEventConverter.g(macAddress);
    }

    @Override // com.oplus.aiunit.vision.es9
    public void a(@NotNull final HealthNotificationBean hnb, @NotNull final Bundle watchPush) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(watchPush, "watchPush");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.kxc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.y(hnb, watchPush);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.es9
    public void b(@NotNull HeytapNotificationListenerService listenerService) {
        Intrinsics.checkNotNullParameter(listenerService, "listenerService");
        f2b.o("NTF_EventManager", "onCreate:" + listenerService);
        mListenerService = listenerService;
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.fxc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.q();
            }
        }, BasicTooltipDefaults.TooltipDuration);
    }

    @Override // com.oplus.aiunit.vision.es9
    public void c(@NotNull final HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.hxc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.A(hnb);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.es9
    public void d(@NotNull final HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.dxc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.B(hnb);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.es9
    public void e(@NotNull final HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.ixc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.z(hnb);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.es9
    public void onDestroy() {
        f2b.c("NTF_EventManager", "onDestroy: " + this);
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.cxc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.r();
            }
        }, BasicTooltipDefaults.TooltipDuration);
        mSbnCache.clear();
    }

    @Nullable
    public final HealthNotificationBean p(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return mSbnCache.get(key);
    }

    public final void s(@NotNull final HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.exc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.t(hnb);
            }
        });
    }

    public final void u(@NotNull final HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.jxc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.v(hnb);
            }
        });
    }

    public final void w(@NotNull final HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.gxc
            @Override // java.lang.Runnable
            public final void run() {
                mxc.x(hnb);
            }
        });
    }
}
