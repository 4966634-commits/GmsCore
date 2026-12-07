package com.heytap.device.data.sporthealth;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.sporthealth.ActionPrSender;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrData;
import com.heytap.health.protocol.workout.WorkoutProto$StrengthActionPrRecord;
import com.heytap.health.protocol.workout.WorkoutProto$StrengthPrSyncAction;
import com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPr;
import com.oplus.aiunit.vision.ActionPrRecord;
import com.oplus.aiunit.vision.ActionPrSnapshotBundle;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.r5k;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.y9k;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/device/data/sporthealth/ActionPrSender;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", "g", "source", "", "d", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/wr;", "snapshot", "Lcom/heytap/health/protocol/workout/WorkoutProto$StrengthPrSyncAction;", Constants.EXTRA_INTENT_ACTION, "updateSpOnSuccess", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/wr;Lcom/heytap/health/protocol/workout/WorkoutProto$StrengthPrSyncAction;Z)V", "f", "(Ljava/lang/String;)Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionPrSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionPrSender.kt\ncom/heytap/device/data/sporthealth/ActionPrSender\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1869#2,2:165\n*S KotlinDebug\n*F\n+ 1 ActionPrSender.kt\ncom/heytap/device/data/sporthealth/ActionPrSender\n*L\n109#1:165,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ActionPrSender {

    @NotNull
    public static final ActionPrSender a = new ActionPrSender();

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/device/data/sporthealth/ActionPrSender$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements kp4 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ ActionPrSnapshotBundle b;

        public a(boolean z, ActionPrSnapshotBundle actionPrSnapshotBundle) {
            this.a = z;
            this.b = actionPrSnapshotBundle;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                WorkoutProto$SyncStrengthActionPr from = WorkoutProto$SyncStrengthActionPr.parseFrom(response.getData());
                f2b.o("ActionPrSender", "sendSnapshot success, action=" + from.getAction() + ", resultCode=" + from.getResultCode());
                if (this.a && from.getResultCode() == 0) {
                    hnh.l().A(ActionPrSender.a.f(mac), this.b.getUpdatedAtMillis());
                }
            } catch (Exception e) {
                f2b.g("ActionPrSender", "sendSnapshot parse response error: " + e);
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g("ActionPrSender", "sendSnapshot error: " + throwable);
        }
    }

    public static final boolean e(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e9();
    }

    public final boolean d(String mac, String source) {
        if (((Boolean) ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.vr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ActionPrSender.e((uv5) obj));
            }
        })).booleanValue()) {
            f2b.o("ActionPrSender", source + ": family device, skip");
            return false;
        }
        if (y9k.a(mac).Q()) {
            return true;
        }
        f2b.o("ActionPrSender", source + ": device not support");
        return false;
    }

    public final String f(String mac) {
        String ssoid = bm.a().getSsoid();
        if (ssoid == null) {
            ssoid = "";
        }
        return "strength_action_pr_last_sent_updated_at_" + ssoid + "_" + mac;
    }

    public final void g(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        if (d(mac, "sendForRequest")) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("ActionPrSend")), null, null, new ActionPrSender$sendForRequest$1(mac, null), 3, null);
        }
    }

    public final void h(@Nullable String mac) {
        if (mac == null) {
            f2b.o("ActionPrSender", "sendIfChanged: mac is null");
        } else if (d(mac, "sendIfChanged")) {
            BuildersKt__Builders_commonKt.launch$default(r5k.j, null, null, new ActionPrSender$sendIfChanged$1(mac, null), 3, null);
        }
    }

    public final void i(String mac, ActionPrSnapshotBundle snapshot, WorkoutProto$StrengthPrSyncAction action, boolean updateSpOnSuccess) {
        WorkoutProto$StrengthActionPrData.Builder builderNewBuilder = WorkoutProto$StrengthActionPrData.newBuilder();
        for (ActionPrRecord actionPrRecord : snapshot.a()) {
            builderNewBuilder.addRecords(WorkoutProto$StrengthActionPrRecord.newBuilder().setActionId(actionPrRecord.getActionId()).setHasTrainedOnce(actionPrRecord.getHasTrainedOnce() ? 1 : 0).setBestReps(actionPrRecord.getBestReps()).setBestWeightKgX100(actionPrRecord.getBestWeightKgX100()).setBestDurationSec(actionPrRecord.getBestDurationSec()).build());
        }
        MessageEvent messageEvent = new MessageEvent(4, 88, WorkoutProto$SyncStrengthActionPr.newBuilder().setProtocolVersion(1).setUpdatedAt((int) (snapshot.getUpdatedAtMillis() / 1000)).setAction(action).setPrData(builderNewBuilder.build()).build().toByteArray());
        f2b.o("ActionPrSender", "sendSnapshot: action=" + action + ", recordCount=" + snapshot.a().size() + ", updatedAt=" + snapshot.getUpdatedAtMillis());
        nn4.m(lo4.devicePrimary.callApi, mac, messageEvent, new a(updateSpOnSuccess, snapshot), null, 0L, 0, 56, null);
    }
}
