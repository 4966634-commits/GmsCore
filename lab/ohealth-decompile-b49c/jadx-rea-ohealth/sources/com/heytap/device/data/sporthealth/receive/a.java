package com.heytap.device.data.sporthealth.receive;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.location.LocationProto$AGPSRequest;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.n1e;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/a;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "pbType", "d", "(I)I", "Lcom/heytap/health/protocol/location/LocationProto$AGPSRequest;", "request", "b", "(Ljava/lang/String;Lcom/heytap/health/protocol/location/LocationProto$AGPSRequest;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/device/data/sporthealth/receive/AGPSTransferTask;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/concurrent/ConcurrentHashMap;", "taskMap", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class a implements o {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<Integer, AGPSTransferTask> taskMap = new ConcurrentHashMap<>();

    public static final Unit c(int i, a aVar) {
        f2b.o("AGPSDownload", "Remove AGPS download task when complete, type=" + i);
        aVar.taskMap.remove(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        o.a aVarA = o.a.a(25, 5);
        Intrinsics.checkNotNullExpressionValue(aVarA, "create(...)");
        o.a aVarA2 = o.a.a(25, 8);
        Intrinsics.checkNotNullExpressionValue(aVarA2, "create(...)");
        return CollectionsKt.mutableListOf(aVarA, aVarA2);
    }

    public final void b(String mac, LocationProto$AGPSRequest request) {
        final int iD = d(request.getCombo());
        if (iD < 0) {
            f2b.o("AGPSDownload", "AGPS file type not support, type=" + request.getCombo());
            return;
        }
        if (this.taskMap.get(Integer.valueOf(iD)) == null) {
            AGPSTransferTask aGPSTransferTask = new AGPSTransferTask(iD, request.getCombo(), mac, new Function0() { // from class: com.oplus.aiunit.vision.u0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.device.data.sporthealth.receive.a.c(iD, this);
                }
            });
            this.taskMap.put(Integer.valueOf(iD), aGPSTransferTask);
            aGPSTransferTask.e();
        } else {
            f2b.o("AGPSDownload", "AGPS is downloading, type=" + iD);
        }
    }

    public final int d(int pbType) {
        switch (pbType) {
            case 2:
                return 5;
            case 3:
            default:
                return pbType;
            case 4:
                return 6;
            case 5:
                return 300;
            case 6:
                return 301;
            case 7:
                return 302;
            case 8:
                return 303;
            case 9:
                return 4;
            case 10:
                return 304;
        }
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        f2b.o("AGPSDownload", "Receive AGPS msg=" + event);
        if (event.getCommandId() != 5) {
            if (event.getCommandId() == 8) {
                f2b.c("MsgProcessor", "On device receive AGPS file result");
                return;
            }
            return;
        }
        try {
            LocationProto$AGPSRequest from = LocationProto$AGPSRequest.parseFrom(event.getData());
            Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
            f2b.o("MsgProcessor", "Receive AGPS request=" + n1e.a(from));
            b(mac, from);
        } catch (InvalidProtocolBufferException e) {
            f2b.g("MsgProcessor", "Request AGPS parse error=" + e.getMessage());
        }
    }
}
