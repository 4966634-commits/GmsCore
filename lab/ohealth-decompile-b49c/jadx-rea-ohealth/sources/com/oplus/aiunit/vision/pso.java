package com.oplus.aiunit.vision;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.wearable.PutDataRequest;
import com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService;
import com.heytap.health.ntf.proto.DismissNotificationProto;
import com.heytap.health.ntf.proto.ParsedNotificationActionProto;
import com.heytap.health.ntf.proto.ReSyncNotificationProto;
import com.heytap.health.ntf.proto.SimpleNotificationProto;
import com.heytap.health.watch.notification.HealthNotificationBean;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\fJ!\u0010\u0015\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/pso;", "Lcom/oplus/aiunit/vision/wsn;", "<init>", "()V", "", "commandId", "", "data", "", "d", "(I[B)V", "e", "([B)V", "", "key", "b", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "", PutDataRequest.WEAR_URI_SCHEME, "x", "([BZ)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatch4ProtocolTransceiverConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Watch4ProtocolTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/Watch4ProtocolTransceiverConvert\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n6191#2,2:144\n1869#3,2:146\n*S KotlinDebug\n*F\n+ 1 Watch4ProtocolTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/Watch4ProtocolTransceiverConvert\n*L\n120#1:144,2\n138#1:146,2\n*E\n"})
/* loaded from: classes2.dex */
public class pso extends wsn {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 Watch4ProtocolTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/Watch4ProtocolTransceiverConvert\n*L\n1#1,328:1\n120#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((StatusBarNotification) t2).getPostTime()), Long.valueOf(((StatusBarNotification) t).getPostTime()));
        }
    }

    public static final void w(pso psoVar, byte[] bArr, Integer num) {
        if (num != null && num.intValue() == 1) {
            psoVar.x(bArr, true);
        } else {
            f2b.v("NTF_Converter", "onNotificationReSync: not wear, will drop new notification");
            psoVar.x(bArr, false);
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void a(@Nullable byte[] data) throws NumberFormatException {
        ParsedNotificationActionProto parsedNotificationActionProtoA = lzc.a.a(data);
        if (parsedNotificationActionProtoA == null) {
            return;
        }
        f2b.c("NTF_Converter", "actionReply: " + parsedNotificationActionProtoA);
        String intentId = parsedNotificationActionProtoA.getIntentId();
        Intrinsics.checkNotNullExpressionValue(intentId, "getIntentId(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) intentId, new String[]{"^~^"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            f2b.v("NTF_Converter", "onNotificationReply2: intent id is illegal");
            return;
        }
        HealthNotificationBean healthNotificationBeanP = mxc.a.p((String) listSplit$default.get(0));
        if (healthNotificationBeanP != null) {
            Object origin = healthNotificationBeanP.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            StatusBarNotification statusBarNotification = (StatusBarNotification) origin;
            String str = (String) listSplit$default.get(1);
            String reply = parsedNotificationActionProtoA.getReply();
            int i = Integer.parseInt(str);
            Notification.Action action = i >= 100 ? new Notification.WearableExtender(statusBarNotification.getNotification()).getActions().get(i - 100) : statusBarNotification.getNotification().actions[i];
            if (reply == null || reply.length() == 0) {
                r(action.actionIntent);
                return;
            }
            if (!Intrinsics.areEqual("com.tencent.mm", healthNotificationBeanP.getPackageName())) {
                Intrinsics.checkNotNull(action);
                m(action, reply);
            } else {
                Notification notification = statusBarNotification.getNotification();
                Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
                o(notification, reply);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        s(key);
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void c(@Nullable final byte[] data) {
        kwc kwcVarI;
        if (com.heytap.health.watch.notification.impl.whitelist.a.a.l("wrist_off_push") || (kwcVarI = i()) == null || !kwcVarI.L3()) {
            x(data, true);
            return;
        }
        Object objNavigation = u1.c().a("/wearing/watch/DeviceWearStatusService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService");
        ((IDeviceWearStatusService) objNavigation).n0(new ci3() { // from class: com.oplus.aiunit.vision.oso
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                pso.w(this.a, data, (Integer) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void d(int commandId, @Nullable byte[] data) {
        DismissNotificationProto dismissNotificationProtoC = lzc.a.c(data);
        if (dismissNotificationProtoC != null) {
            for (SimpleNotificationProto simpleNotificationProto : dismissNotificationProtoC.getNtfsList()) {
                mxc mxcVar = mxc.a;
                String key = simpleNotificationProto.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                mxcVar.D(key);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void e(@Nullable byte[] data) {
    }

    public final void x(byte[] data, boolean wear) {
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
        if (statusBarNotificationArrF != null) {
            if (statusBarNotificationArrF.length > 1) {
                ArraysKt.sortWith(statusBarNotificationArrF, new a());
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            if (!(statusBarNotificationArrF.length == 0)) {
                for (int length = statusBarNotificationArrF.length - 1; -1 < length; length--) {
                    StatusBarNotification statusBarNotification = statusBarNotificationArrF[length];
                    String key3 = statusBarNotification.getKey();
                    Intrinsics.checkNotNullExpressionValue(key3, "getKey(...)");
                    linkedHashSet2.add(key3);
                    if (!linkedHashSet.contains(statusBarNotification.getKey()) && statusBarNotification.getPostTime() > jMax && wear) {
                        HealthNotificationBean healthNotificationBeanA = HealthNotificationBean.INSTANCE.a(statusBarNotification);
                        healthNotificationBeanA.setFlags(healthNotificationBeanA.getFlags() | 268435456);
                        mxc.a.s(healthNotificationBeanA);
                    }
                }
            }
            linkedHashSet.removeAll(linkedHashSet2);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                mxc.a.w(new HealthNotificationBean(0, 0, 0, 0, 0, 0L, 0L, (String) it.next(), null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, null, null, null, null, 2147483519, null));
            }
        }
    }
}
