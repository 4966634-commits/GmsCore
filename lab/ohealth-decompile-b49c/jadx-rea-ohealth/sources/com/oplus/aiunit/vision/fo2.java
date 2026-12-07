package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.call.CallException;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/fo2;", "Lcom/oplus/aiunit/vision/eo2;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "request", "Lcom/oplus/aiunit/vision/h2h;", "rspType", "", "timeOut", "", "retry", "g", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/h2h;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/a5c;", "rspCallback", "", "d", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/a5c;Lcom/oplus/aiunit/vision/h2h;JI)V", "f", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/a5c;Lcom/oplus/aiunit/vision/h2h;JI)V", "b", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/h2h;JI)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "Lcom/oplus/aiunit/vision/ao2;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/h2h;JI)Lcom/oplus/aiunit/vision/ao2;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class fo2 implements eo2 {
    @Override // com.oplus.aiunit.vision.eo2
    @Nullable
    public MessageEvent b(@NotNull String mac, @NotNull MessageEvent request, @NotNull h2h rspType, long timeOut, int retry) throws CallException {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        return h(mac, request, rspType, timeOut, retry).l();
    }

    @Override // com.oplus.aiunit.vision.eo2
    public void d(@NotNull String mac, @NotNull MessageEvent request, @NotNull a5c rspCallback, @NotNull h2h rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspCallback, "rspCallback");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        h(mac, request, rspType, timeOut, retry).j(rspCallback);
    }

    @Override // com.oplus.aiunit.vision.eo2
    public void f(@NotNull MessageEvent request, @NotNull a5c rspCallback, @NotNull h2h rspType, long timeOut, int retry) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(rspCallback, "rspCallback");
        Intrinsics.checkNotNullParameter(rspType, "rspType");
        String activeNodeId = yc9.NodeApi.getActiveNodeId();
        if (activeNodeId == null) {
            return;
        }
        h(activeNodeId, request, rspType, timeOut, retry).j(rspCallback);
    }

    @Override // com.oplus.aiunit.vision.eo2
    @Nullable
    public Object g(@NotNull String str, @NotNull MessageEvent messageEvent, @NotNull h2h h2hVar, long j, int i, @NotNull Continuation<? super MessageEvent> continuation) throws CallException {
        return h(str, messageEvent, h2hVar, j, i).k(continuation);
    }

    public final ao2 h(String mac, MessageEvent event, h2h rspType, long timeOut, int retry) {
        return new ao2(mac, event, rspType, timeOut, retry);
    }
}
