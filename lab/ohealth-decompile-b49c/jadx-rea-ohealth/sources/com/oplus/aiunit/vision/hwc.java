package com.oplus.aiunit.vision;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.ntf.proto.ReSyncNotificationProto;
import com.heytap.health.ntf.proto.SimpleNotificationProto;
import com.heytap.health.watch.commonnotification.NotificationRemoved;
import com.heytap.health.watch.commonnotification.NotificationReply;
import com.heytap.health.watch.notification.HealthNotificationBean;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/hwc;", "Lcom/oplus/aiunit/vision/wsn;", "<init>", "()V", "", "commandId", "", "data", "", "d", "(I[B)V", "e", "([B)V", "", "key", "b", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNormalTransceiverConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/NormalTransceiverConvert\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1#2:105\n6191#3,2:106\n1869#4,2:108\n*S KotlinDebug\n*F\n+ 1 NormalTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/NormalTransceiverConvert\n*L\n81#1:106,2\n100#1:108,2\n*E\n"})
/* loaded from: classes2.dex */
public final class hwc extends wsn {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 NormalTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/NormalTransceiverConvert\n*L\n1#1,328:1\n81#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((StatusBarNotification) t2).getPostTime()), Long.valueOf(((StatusBarNotification) t).getPostTime()));
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void a(@Nullable byte[] data) {
        f2b.c("NTF_Converter", "actionReply: old devices");
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        f2b.c("NTF_Converter", "openOnPhone: old devices");
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void c(@Nullable byte[] data) {
        ReSyncNotificationProto reSyncNotificationProtoH = lzc.a.h(data);
        if (reSyncNotificationProtoH != null) {
            f2b.c("NTF_Converter", "onNotificationReSync: " + reSyncNotificationProtoH);
            for (SimpleNotificationProto simpleNotificationProto : reSyncNotificationProtoH.getDismissList()) {
                mxc mxcVar = mxc.a;
                String key = simpleNotificationProto.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                mxcVar.D(key);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        long jMax = 0;
        if (reSyncNotificationProtoH != null) {
            for (SimpleNotificationProto simpleNotificationProto2 : reSyncNotificationProtoH.getHaveList()) {
                String key2 = simpleNotificationProto2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
                linkedHashSet.add(key2);
                jMax = Math.max(simpleNotificationProto2.getPostTime(), jMax);
            }
        }
        StatusBarNotification[] statusBarNotificationArrF = com.heytap.health.watch.notification.a.a.f();
        if (statusBarNotificationArrF != null && statusBarNotificationArrF.length > 1) {
            ArraysKt.sortWith(statusBarNotificationArrF, new a());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        if (statusBarNotificationArrF != null) {
            if (!(statusBarNotificationArrF.length == 0)) {
                for (int length = statusBarNotificationArrF.length - 1; -1 < length; length--) {
                    StatusBarNotification statusBarNotification = statusBarNotificationArrF[length];
                    String key3 = statusBarNotification.getKey();
                    Intrinsics.checkNotNullExpressionValue(key3, "getKey(...)");
                    linkedHashSet2.add(key3);
                    if (!linkedHashSet.contains(statusBarNotification.getKey()) && statusBarNotification.getPostTime() >= jMax) {
                        HealthNotificationBean healthNotificationBeanA = HealthNotificationBean.INSTANCE.a(statusBarNotification);
                        healthNotificationBeanA.setFlags(healthNotificationBeanA.getFlags() | 268435456);
                        mxc.a.s(healthNotificationBeanA);
                    }
                }
            }
        }
        linkedHashSet.removeAll(linkedHashSet2);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            mxc.a.w(new HealthNotificationBean(0, 0, 0, 0, 0, 0L, 0L, (String) it.next(), null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, null, null, null, null, 2147483519, null));
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void d(int commandId, @Nullable byte[] data) {
        String strKey;
        String strKey2;
        if (commandId == 3 || commandId == 4) {
            NotificationRemoved notificationRemovedI = lzc.a.i(data);
            f2b.c("NTF_Converter", "NormalTransceiverConvert onNotificationRemoved: " + notificationRemovedI);
            if (notificationRemovedI != null && notificationRemovedI.getIsRemoveAll()) {
                mxc.a.C();
                return;
            }
            if (commandId == 4 && notificationRemovedI != null && (strKey2 = notificationRemovedI.getStrKey()) != null) {
                s(strKey2);
            }
            if (notificationRemovedI == null || (strKey = notificationRemovedI.getStrKey()) == null) {
                return;
            }
            mxc.a.D(strKey);
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void e(@Nullable byte[] data) {
        NotificationReply notificationReplyK = lzc.a.k(data);
        f2b.c("NTF_Converter", "NormalTransceiverConvert onNotificationReply: " + notificationReplyK);
        if (notificationReplyK != null) {
            mxc mxcVar = mxc.a;
            String strKey = notificationReplyK.getStrKey();
            Intrinsics.checkNotNullExpressionValue(strKey, "getStrKey(...)");
            HealthNotificationBean healthNotificationBeanP = mxcVar.p(strKey);
            if (healthNotificationBeanP == null || !(healthNotificationBeanP.getOrigin() instanceof StatusBarNotification)) {
                return;
            }
            Object origin = healthNotificationBeanP.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            StatusBarNotification statusBarNotification = (StatusBarNotification) origin;
            if (Intrinsics.areEqual("com.tencent.mm", healthNotificationBeanP.getPackageName())) {
                Notification notification = statusBarNotification.getNotification();
                Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
                String replyText = notificationReplyK.getReplyText();
                Intrinsics.checkNotNullExpressionValue(replyText, "getReplyText(...)");
                o(notification, replyText);
                return;
            }
            Notification.Action[] actionArr = statusBarNotification.getNotification().actions;
            if (actionArr != null) {
                String replyText2 = notificationReplyK.getReplyText();
                Intrinsics.checkNotNullExpressionValue(replyText2, "getReplyText(...)");
                n(actionArr, replyText2);
            }
        }
    }
}
