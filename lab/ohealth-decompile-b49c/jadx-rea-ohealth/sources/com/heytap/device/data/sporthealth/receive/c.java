package com.heytap.device.data.sporthealth.receive;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.sporthealth.ActionPrSender;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.workout.WorkoutProto$StrengthPrSyncAction;
import com.heytap.health.protocol.workout.WorkoutProto$SyncStrengthActionPr;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/c;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class c implements o {
    public static final boolean b(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e9();
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        return CollectionsKt.listOf(o.a.a(4, 88));
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        if (((Boolean) ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.ur
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.device.data.sporthealth.receive.c.b((uv5) obj));
            }
        })).booleanValue()) {
            f2b.o("ActionPrRequestProc", "onMessageReceived: family device, skip");
            return;
        }
        try {
            WorkoutProto$StrengthPrSyncAction action = WorkoutProto$SyncStrengthActionPr.parseFrom(event.getData()).getAction();
            f2b.o("ActionPrRequestProc", "onMessageReceived: action=" + action + ", mac=" + d7b.a(mac));
            if (action == WorkoutProto$StrengthPrSyncAction.STRENGTH_PR_SYNC_ACTION_REQUEST) {
                ActionPrSender.a.g(mac);
            }
        } catch (Exception e) {
            f2b.g("ActionPrRequestProc", "onMessageReceived parse error: " + e);
        }
    }
}
