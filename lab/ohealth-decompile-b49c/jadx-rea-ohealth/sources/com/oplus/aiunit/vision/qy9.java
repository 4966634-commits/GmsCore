package com.oplus.aiunit.vision;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.protobuf.ByteString;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.health.ntf.proto.IWatchActionProto;
import com.heytap.health.ntf.proto.IWatchNotificationProto;
import com.heytap.health.ntf.proto.MsgPictureProto;
import com.heytap.health.ntf.proto.NotificationStyleProto;
import com.heytap.health.ntf.proto.ParsedNotificationProto;
import com.heytap.health.ntf.proto.ParsedRemoteInputProto;
import com.heytap.health.ntf.proto.StandardStyleProto;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.MessageStyle;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J'\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010 R\u0014\u0010$\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/qy9;", "Lcom/oplus/aiunit/vision/sh1;", "<init>", "()V", "Lcom/heytap/health/watch/notification/HealthNotificationBean;", "hnb", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/heytap/health/ntf/proto/NotificationStyleProto;", "r", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Lcom/heytap/health/ntf/proto/NotificationStyleProto;", "Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;", "build", "", TtmlNode.TAG_P, "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/heytap/health/ntf/proto/ParsedNotificationProto$Builder;)V", CmcdData.OBJECT_TYPE_MANIFEST, "", "cacheKey", "Lcom/oplus/aiunit/vision/z74;", "callback", "K", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Ljava/lang/String;Lcom/oplus/aiunit/vision/z74;)V", "Lcom/heytap/health/ntf/proto/IWatchNotificationProto$Builder;", "N", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Ljava/lang/String;Lcom/heytap/health/ntf/proto/IWatchNotificationProto$Builder;)V", "J", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;Lcom/heytap/health/ntf/proto/IWatchNotificationProto$Builder;)V", "", "Lcom/heytap/health/ntf/proto/IWatchActionProto;", "M", "(Lcom/heytap/health/watch/notification/HealthNotificationBean;)Ljava/util/List;", "L", "d", "Ljava/lang/String;", "tag", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIWatchConverterWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IWatchConverterWorker.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/IWatchConverterWorker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,282:1\n1878#2,2:283\n1880#2:288\n13537#3,3:285\n13537#3,2:289\n13537#3,3:291\n13539#3:294\n6181#3,2:295\n13472#3,2:297\n*S KotlinDebug\n*F\n+ 1 IWatchConverterWorker.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/IWatchConverterWorker\n*L\n196#1:283,2\n196#1:288\n206#1:285,3\n232#1:289,2\n242#1:291,3\n232#1:294\n270#1:295,2\n272#1:297,2\n*E\n"})
/* loaded from: classes2.dex */
public final class qy9 extends sh1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String tag = "NTF_IWatch";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 IWatchConverterWorker.kt\ncom/heytap/health/watch/notification/impl/transceiver/convert/IWatchConverterWorker\n*L\n1#1,328:1\n270#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((StatusBarNotification) t).getPostTime()), Long.valueOf(((StatusBarNotification) t2).getPostTime()));
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/oplus/aiunit/vision/qy9$b", "Lcom/oplus/aiunit/vision/z74;", "", "bytes", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([BII)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements z74 {
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.z74
        public void a(byte[] bytes, int width, int height) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            f2b.o(qy9.this.tag, "getIcon onResult: " + bytes.length + Consistents.SPLIT_DOS + width + Consistents.SPLIT_DOS + height);
            qy9.this.C(bytes, this.b, "_large", height, width, 202);
        }
    }

    public final void J(HealthNotificationBean hnb, IWatchNotificationProto.Builder build) {
        if (qyc.a.e(hnb.getPackageName())) {
            f2b.o(this.tag, "convertActions: call notification ignore");
            return;
        }
        List<IWatchActionProto> listM = M(hnb);
        if (!listM.isEmpty()) {
            build.addAllActions(listM);
            return;
        }
        List<IWatchActionProto> listL = L(hnb);
        if (listL.isEmpty()) {
            return;
        }
        build.addAllActions(listL);
    }

    public final void K(HealthNotificationBean hnb, String cacheKey, z74 callback) throws PackageManager.NameNotFoundException {
        if (hy9.a.a(true, hnb.getPackageName())) {
            f2b.o(this.tag, "getNotificationIcon: cache icon");
            return;
        }
        a1d a1dVar = a1d.a;
        if (a1dVar.h(cacheKey, 86400000) != null) {
            return;
        }
        Bitmap bitmapE = a1dVar.e(hnb.getPackageName());
        if (bitmapE == null) {
            Drawable drawable = ContextCompat.getDrawable(jf8.a().getApplicationContext(), com.heytap.health.watch.notification.impl.R$drawable.notification_app_default);
            Intrinsics.checkNotNull(drawable);
            bitmapE = DrawableKt.toBitmap(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), null);
        }
        kwc kwcVarC = a84.INSTANCE.c();
        byte[] bArrJ6 = kwcVarC != null ? kwcVarC.j6(bitmapE) : null;
        if (bArrJ6 != null) {
            callback.a(bArrJ6, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE);
            ByteString byteStringCopyFrom = ByteString.copyFrom(bArrJ6);
            Intrinsics.checkNotNull(byteStringCopyFrom);
            a1dVar.o(cacheKey, byteStringCopyFrom);
        }
    }

    public final List<IWatchActionProto> L(HealthNotificationBean hnb) {
        RemoteInput remoteInput;
        ArrayList arrayList = new ArrayList();
        if (hnb.getOrigin() instanceof StatusBarNotification) {
            Object origin = hnb.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            Notification.Action[] actionArr = ((StatusBarNotification) origin).getNotification().actions;
            if (actionArr != null) {
                int length = actionArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    Notification.Action action = actionArr[i];
                    int i3 = i2 + 1;
                    RemoteInput[] remoteInputs = action.getRemoteInputs();
                    if (remoteInputs != null) {
                        if ((!(remoteInputs.length == 0)) && (remoteInput = remoteInputs[remoteInputs.length - 1]) != null) {
                            ParsedRemoteInputProto.Builder builderNewBuilder = ParsedRemoteInputProto.newBuilder();
                            CharSequence label = remoteInput.getLabel();
                            builderNewBuilder.setLabel((label == null || label.length() != 0) ? remoteInput.getLabel().toString() : "");
                            builderNewBuilder.setResultKey(remoteInput.getResultKey());
                            ArrayList arrayList2 = new ArrayList();
                            CharSequence[] choices = remoteInput.getChoices();
                            if (choices != null) {
                                int length2 = choices.length;
                                int i4 = 0;
                                int i5 = 0;
                                while (i4 < length2) {
                                    arrayList2.add(i5, choices[i4].toString());
                                    i4++;
                                    i5++;
                                }
                            }
                            builderNewBuilder.addAllChoices(arrayList2);
                            builderNewBuilder.setAllowFreeFormInput(remoteInput.getAllowFreeFormInput());
                            IWatchActionProto.Builder builderNewBuilder2 = IWatchActionProto.newBuilder();
                            CharSequence charSequence = action.title;
                            builderNewBuilder2.setTitle((charSequence == null || charSequence.length() != 0) ? action.title.toString() : "");
                            builderNewBuilder2.setIntentId(hnb.getKey() + "^~^" + i2);
                            builderNewBuilder2.setAllowGeneratedReplies(action.getAllowGeneratedReplies());
                            builderNewBuilder2.setRemoteInputs((ParsedRemoteInputProto) builderNewBuilder.build());
                            IWatchActionProto iWatchActionProtoBuild = builderNewBuilder2.build();
                            Intrinsics.checkNotNullExpressionValue(iWatchActionProtoBuild, "build(...)");
                            arrayList.add(iWatchActionProtoBuild);
                        }
                    }
                    i++;
                    i2 = i3;
                }
            }
        }
        return arrayList;
    }

    public final List<IWatchActionProto> M(HealthNotificationBean hnb) {
        ArrayList parcelableArrayList;
        RemoteInput remoteInput;
        ArrayList arrayList = new ArrayList();
        if (hnb.getOrigin() instanceof StatusBarNotification) {
            Object origin = hnb.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            Bundle bundle = ((StatusBarNotification) origin).getNotification().extras.getBundle("android.wearable.EXTENSIONS");
            if (bundle != null && (parcelableArrayList = bundle.getParcelableArrayList(DBWristTemperatureStat.ACTIONS)) != null) {
                int i = 0;
                for (Object obj : parcelableArrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Notification.Action action = (Notification.Action) obj;
                    RemoteInput[] remoteInputs = action.getRemoteInputs();
                    if (remoteInputs != null) {
                        if ((!(remoteInputs.length == 0)) && (remoteInput = remoteInputs[remoteInputs.length - 1]) != null) {
                            ParsedRemoteInputProto.Builder builderNewBuilder = ParsedRemoteInputProto.newBuilder();
                            CharSequence label = remoteInput.getLabel();
                            builderNewBuilder.setLabel((label == null || label.length() != 0) ? remoteInput.getLabel().toString() : "");
                            builderNewBuilder.setResultKey(remoteInput.getResultKey());
                            ArrayList arrayList2 = new ArrayList();
                            CharSequence[] choices = remoteInput.getChoices();
                            if (choices != null) {
                                int length = choices.length;
                                int i3 = 0;
                                int i4 = 0;
                                while (i3 < length) {
                                    arrayList2.add(i4, choices[i3].toString());
                                    i3++;
                                    i4++;
                                }
                            }
                            builderNewBuilder.addAllChoices(arrayList2);
                            builderNewBuilder.setAllowFreeFormInput(remoteInput.getAllowFreeFormInput());
                            IWatchActionProto.Builder builderNewBuilder2 = IWatchActionProto.newBuilder();
                            CharSequence charSequence = action.title;
                            builderNewBuilder2.setTitle((charSequence == null || charSequence.length() != 0) ? action.title.toString() : "");
                            builderNewBuilder2.setIntentId(hnb.getKey() + "^~^" + i);
                            builderNewBuilder2.setAllowGeneratedReplies(action.getAllowGeneratedReplies());
                            builderNewBuilder2.setRemoteInputs((ParsedRemoteInputProto) builderNewBuilder.build());
                            IWatchActionProto iWatchActionProtoBuild = builderNewBuilder2.build();
                            Intrinsics.checkNotNullExpressionValue(iWatchActionProtoBuild, "build(...)");
                            arrayList.add(iWatchActionProtoBuild);
                        }
                    }
                    i = i2;
                }
            }
        }
        return arrayList;
    }

    public final void N(HealthNotificationBean hnb, String cacheKey, IWatchNotificationProto.Builder build) throws PackageManager.NameNotFoundException {
        K(hnb, cacheKey, new b(cacheKey));
        build.setLargeIconBitmap(MsgPictureProto.newBuilder().setPicKey(cacheKey).setPicType("_large").build());
    }

    @Override // com.oplus.aiunit.vision.sh1, com.oplus.aiunit.vision.lq9
    @NotNull
    public MessageEvent a(@NotNull HealthNotificationBean hnb) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        IWatchNotificationProto.Builder builderNewBuilder = IWatchNotificationProto.newBuilder();
        String str = a1d.a.g(hnb) + "_large";
        Intrinsics.checkNotNull(builderNewBuilder);
        N(hnb, str, builderNewBuilder);
        builderNewBuilder.setId(hnb.getId()).setFlags(hnb.getFlags()).setTag(hnb.getTag()).setKey(hnb.getKey()).setGroup(hnb.getGroup()).setGroupKey(hnb.getGroupKey()).setPackageName(hnb.getPackageName()).setSubText(hnb.getSubText()).setAppName(f(hnb)).setBridgeTag(hnb.getBridgeTag()).setPostTimeMillis(hnb.getPostTimeMillis()).setWhenTimeMillis(hnb.getWhenTimeMillis()).setTitle(a84.INSTANCE.b(hnb)).setIsWorkProfile(hnb.isWorkProfile()).setGroupAlertBehavior(hnb.getGroupAlertBehavior()).setIsEmergency(hnb.isEmergency()).setShouldOnlyAlertOnce(hnb.getShouldOnlyAlertOnce());
        if (hnb.getOrigin() instanceof StatusBarNotification) {
            Object origin = hnb.getOrigin();
            Intrinsics.checkNotNull(origin, "null cannot be cast to non-null type android.service.notification.StatusBarNotification");
            builderNewBuilder.setIsGroupSummary(NotificationCompat.isGroupSummary(((StatusBarNotification) origin).getNotification()));
            builderNewBuilder.setIsInterruptible(true);
        } else if (Intrinsics.areEqual(hnb.getPackageName(), "com.whatsapp") && Intrinsics.areEqual(hnb.getGroup(), "call_notification_group")) {
            builderNewBuilder.setIsGroupSummary(false);
            builderNewBuilder.setIsInterruptible(true);
        } else {
            builderNewBuilder.setIsGroupSummary(hnb.isGroupSummary());
            builderNewBuilder.setIsInterruptible(hnb.isInterruptible());
        }
        builderNewBuilder.setContentIntentId(hnb.getContentIntentId());
        builderNewBuilder.setStyle(r(hnb));
        J(hnb, builderNewBuilder);
        IWatchNotificationProto iWatchNotificationProtoBuild = builderNewBuilder.build();
        f2b.c(this.tag, "IWatchConverterWorker convertPost: " + iWatchNotificationProtoBuild);
        return new MessageEvent(2, 200, iWatchNotificationProtoBuild.toByteArray());
    }

    @Override // com.oplus.aiunit.vision.a84
    public void m() {
        long jCurrentTimeMillis = System.currentTimeMillis() - 60000;
        f2b.o(this.tag, "IWatch resync --> from " + jCurrentTimeMillis);
        StatusBarNotification[] statusBarNotificationArrF = com.heytap.health.watch.notification.a.a.f();
        if (statusBarNotificationArrF != null && statusBarNotificationArrF.length > 1) {
            ArraysKt.sortWith(statusBarNotificationArrF, new a());
        }
        if (statusBarNotificationArrF != null) {
            if (!(statusBarNotificationArrF.length == 0)) {
                for (StatusBarNotification statusBarNotification : statusBarNotificationArrF) {
                    if (statusBarNotification.getPostTime() > jCurrentTimeMillis) {
                        HealthNotificationBean healthNotificationBeanA = HealthNotificationBean.INSTANCE.a(statusBarNotification);
                        healthNotificationBeanA.setFlags(healthNotificationBeanA.getFlags() | 268435456);
                        mxc.a.s(healthNotificationBeanA);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.sh1
    public void p(@NotNull HealthNotificationBean hnb, @NotNull ParsedNotificationProto.Builder build) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        Intrinsics.checkNotNullParameter(build, "build");
    }

    @Override // com.oplus.aiunit.vision.sh1
    @NotNull
    public NotificationStyleProto r(@NotNull HealthNotificationBean hnb) {
        Intrinsics.checkNotNullParameter(hnb, "hnb");
        NotificationStyleProto.Builder builderNewBuilder = NotificationStyleProto.newBuilder();
        builderNewBuilder.setStyleType(String.valueOf(MessageStyle.STYLE_STANDARD.getValue()));
        builderNewBuilder.setStandardStyle(StandardStyleProto.newBuilder().setBody(a84.INSTANCE.a(hnb)).build());
        NotificationStyleProto notificationStyleProtoBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(notificationStyleProtoBuild, "build(...)");
        return notificationStyleProtoBuild;
    }
}
