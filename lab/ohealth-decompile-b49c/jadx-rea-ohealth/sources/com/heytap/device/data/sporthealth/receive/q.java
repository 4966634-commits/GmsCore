package com.heytap.device.data.sporthealth.receive;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.device.data.sporthealth.receive.r;
import com.heytap.health.protocol.location.LocationProto$MotionStateRequest;
import com.heytap.health.protocol.location.LocationProto$MotionStateResponse;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.n1e;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0014\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/q;", "Lcom/heytap/device/data/sporthealth/receive/o;", "Lcom/heytap/device/data/sporthealth/receive/r$d;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", "state", "", "onResult", "(I)V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "responseId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILjava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "Lcom/heytap/device/data/sporthealth/receive/r;", "j", "Lcom/heytap/device/data/sporthealth/receive/r;", "repository", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class q implements o, r.d {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public volatile String responseId = "";

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public r repository;

    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        o.a aVarA = o.a.a(25, 10);
        Intrinsics.checkNotNullExpressionValue(aVarA, "create(...)");
        return CollectionsKt.mutableListOf(aVarA);
    }

    public final void a(int state, String responseId) {
        LocationProto$MotionStateResponse.Builder builderNewBuilder = LocationProto$MotionStateResponse.newBuilder();
        builderNewBuilder.setState(state);
        if (responseId != null) {
            builderNewBuilder.setResponseId(responseId);
        }
        MessageEvent messageEvent = new MessageEvent(25, 10, builderNewBuilder.build().toByteArray());
        f2b.g("MotionCheck", "Send phone motion state= " + state + ", responseId=" + responseId);
        jz0.n().z(messageEvent);
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        LocationProto$MotionStateRequest from = LocationProto$MotionStateRequest.parseFrom(event.getData());
        f2b.g("MotionCheck", "On receive phone motion request, param=" + n1e.a(from));
        r rVar = this.repository;
        if (rVar != null) {
            rVar.e();
        }
        if (from.getDuration() <= 0) {
            f2b.g("MotionCheck", "Phone motion request param error, duration=" + from.getDuration());
            return;
        }
        String requestId = from.getRequestId();
        Intrinsics.checkNotNullExpressionValue(requestId, "getRequestId(...)");
        this.responseId = requestId;
        if (this.repository == null) {
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            this.repository = new r(contextA);
        }
        r rVar2 = this.repository;
        if (rVar2 != null) {
            rVar2.c(this, from.getDuration());
        }
    }

    @Override // com.heytap.device.data.sporthealth.receive.r.d
    public void onResult(int state) {
        a(state, this.responseId);
    }
}
