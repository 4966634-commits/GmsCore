package com.heytap.health.watch.colorconnect.client;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.m1p;
import com.oplus.aiunit.vision.m5c;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/TransportReceiveClient")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/colorconnect/client/TransportReceiveClient;", "Lcom/heytap/health/devicemanager/client/impl/arouter/DMIMessageHandler;", "<init>", "()V", "Landroid/content/Context;", "context", "", "J2", "(Landroid/content/Context;)V", "", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "e4", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "onDestroy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TransportReceiveClient extends DMIMessageHandler {
    public static final int j = 8;

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void J2(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void e4(@NotNull String nodeId, @NotNull MessageEvent messageEvent) {
        Proto.MessageEnhanceBody enhanceBody;
        Proto.WatchPullEditRequest watchPullEditRequest;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        int serviceId = messageEvent.getServiceId();
        int commandId = messageEvent.getCommandId();
        if (serviceId == 13 && commandId == 29) {
            Proto.WatchFaceMessage watchFaceMessageA = m5c.a(messageEvent);
            String wfUnique = (watchFaceMessageA == null || (enhanceBody = watchFaceMessageA.getEnhanceBody()) == null || (watchPullEditRequest = enhanceBody.getWatchPullEditRequest()) == null) ? null : watchPullEditRequest.getWfUnique();
            if (wfUnique == null) {
                wfUnique = "";
            }
            hnp.d("TransportReceiveClient", "pull-edit in transport wfUnique=" + wfUnique);
            m1p.a.d(wfUnique);
        }
    }

    @Override // com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler
    public void onDestroy() {
    }
}
