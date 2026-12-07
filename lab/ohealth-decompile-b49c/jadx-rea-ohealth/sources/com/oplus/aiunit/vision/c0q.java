package com.oplus.aiunit.vision;

import android.service.notification.StatusBarNotification;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.heytap.health.ntf.proto.ActionReplyProto;
import com.heytap.health.ntf.proto.DismissNotificationProto;
import com.heytap.health.ntf.proto.ParsedNotificationActionProto;
import com.heytap.health.ntf.proto.ParsedRemoteInputProto;
import com.heytap.health.ntf.proto.ReSyncNotificationProto;
import com.heytap.health.ntf.proto.SimpleNotificationProto;
import com.heytap.health.watch.notification.HealthNotificationBean;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/c0q;", "Lcom/oplus/aiunit/vision/wsn;", "<init>", "()V", "", "commandId", "", "data", "", "d", "(I[B)V", "e", "([B)V", "", "key", "b", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWuyiTransceiverConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WuyiTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/WuyiTransceiverConvert\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n6191#2,2:95\n1869#3,2:97\n*S KotlinDebug\n*F\n+ 1 WuyiTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/WuyiTransceiverConvert\n*L\n72#1:95,2\n87#1:97,2\n*E\n"})
/* loaded from: classes2.dex */
public final class c0q extends wsn {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 WuyiTransceiverConvert.kt\ncom/heytap/health/watch/notification/impl/transceiver/transceiverconvert/WuyiTransceiverConvert\n*L\n1#1,328:1\n72#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((StatusBarNotification) t2).getPostTime()), Long.valueOf(((StatusBarNotification) t).getPostTime()));
        }
    }

    public static final Unit w(Set set, StatusBarNotification[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length > 1) {
            ArraysKt.sortWith(it, new a());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!(it.length == 0)) {
            for (int length = it.length - 1; -1 < length; length--) {
                StatusBarNotification statusBarNotification = it[length];
                String key = statusBarNotification.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                linkedHashSet.add(key);
                b2d b2dVar = b2d.a;
                String key2 = statusBarNotification.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
                b2dVar.g(key2);
            }
        }
        set.removeAll(linkedHashSet);
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            mxc.a.w(new HealthNotificationBean(0, 0, 0, 0, 0, 0L, 0L, (String) it2.next(), null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, null, null, null, null, 2147483519, null));
        }
        b2d.a.t();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void a(@Nullable byte[] data) {
        ParsedNotificationActionProto parsedNotificationActionProtoA = lzc.a.a(data);
        if (parsedNotificationActionProtoA == null) {
            return;
        }
        f2b.c("NTF_Converter", "actionReply: " + parsedNotificationActionProtoA);
        List<ParsedRemoteInputProto> remoteInputsList = parsedNotificationActionProtoA.getRemoteInputsList();
        Intrinsics.checkNotNullExpressionValue(remoteInputsList, "getRemoteInputsList(...)");
        if (remoteInputsList.isEmpty()) {
            b2d b2dVar = b2d.a;
            String intentId = parsedNotificationActionProtoA.getIntentId();
            Intrinsics.checkNotNullExpressionValue(intentId, "getIntentId(...)");
            b2dVar.m(intentId, null, null);
            return;
        }
        String reply = parsedNotificationActionProtoA.getReply();
        String resultKey = parsedNotificationActionProtoA.getRemoteInputsList().get(0).getResultKey();
        b2d b2dVar2 = b2d.a;
        String intentId2 = parsedNotificationActionProtoA.getIntentId();
        Intrinsics.checkNotNullExpressionValue(intentId2, "getIntentId(...)");
        b2dVar2.m(intentId2, resultKey, reply);
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        b2d.a.r(key);
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void c(@Nullable byte[] data) {
        ReSyncNotificationProto reSyncNotificationProtoH = lzc.a.h(data);
        if (reSyncNotificationProtoH != null) {
            f2b.c("NTF_Converter", "onNotificationReSync: " + reSyncNotificationProtoH);
            for (SimpleNotificationProto simpleNotificationProto : reSyncNotificationProtoH.getDismissList()) {
                b2d b2dVar = b2d.a;
                String key = simpleNotificationProto.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                b2dVar.p(key);
            }
        }
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (reSyncNotificationProtoH != null) {
            long jMax = 0;
            for (SimpleNotificationProto simpleNotificationProto2 : reSyncNotificationProtoH.getHaveList()) {
                String key2 = simpleNotificationProto2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
                linkedHashSet.add(key2);
                jMax = Math.max(simpleNotificationProto2.getPostTime(), jMax);
            }
            b2d.a.f(jMax);
        }
        SingleValueStream<StatusBarNotification[]> singleValueStreamH = b2d.a.h();
        if (singleValueStreamH != null) {
            singleValueStreamH.subscribe(new Function1() { // from class: com.oplus.aiunit.vision.b0q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c0q.w(linkedHashSet, (StatusBarNotification[]) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void d(int commandId, @Nullable byte[] data) {
        DismissNotificationProto dismissNotificationProtoC = lzc.a.c(data);
        if (dismissNotificationProtoC != null) {
            List<SimpleNotificationProto> ntfsList = dismissNotificationProtoC.getNtfsList();
            b2d b2dVar = b2d.a;
            Intrinsics.checkNotNull(ntfsList);
            b2dVar.q(ntfsList);
        }
    }

    @Override // com.oplus.aiunit.vision.ox9
    public void e(@Nullable byte[] data) {
        ActionReplyProto actionReplyProtoB = lzc.a.b(data);
        if (actionReplyProtoB != null) {
            b2d.a.l(actionReplyProtoB);
        }
    }
}
