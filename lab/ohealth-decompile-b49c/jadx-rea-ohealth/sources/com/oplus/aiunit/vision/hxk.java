package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.s4c;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/hxk;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/huc$a;", "listener", "", "d", "(Lcom/oplus/aiunit/vision/huc$a;)V", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "e", "(Lcom/oplus/wearable/linkservice/sdk/Node;)Z", "", "nodeId", "Lcom/oplus/aiunit/vision/hxk$a;", TypedValues.AttributesType.S_TARGET, "f", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/hxk$a;)Z", "", "serviceId", "commandId", "Lcom/oplus/aiunit/vision/s4c$a;", "c", "(IILcom/oplus/aiunit/vision/s4c$a;)V", "g", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "request", "Lcom/oplus/aiunit/vision/a5c;", "callback", "", "timeoutMs", "j", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/a5c;J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "b", "()Lcom/oplus/aiunit/vision/hxk$a;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportWatchCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportWatchCommandClient.kt\ncom/heytap/sports/cast/watch/protocol/SportWatchCommandClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
/* loaded from: classes7.dex */
public final class hxk {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/hxk$a;", "", "", "transportId", "nodeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/hxk$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.hxk$a, reason: from toString */
    public static final /* data */ class ActiveNodeTarget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String transportId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String nodeId;

        public ActiveNodeTarget(@NotNull String transportId, @NotNull String nodeId) {
            Intrinsics.checkNotNullParameter(transportId, "transportId");
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            this.transportId = transportId;
            this.nodeId = nodeId;
        }

        public static /* synthetic */ ActiveNodeTarget b(ActiveNodeTarget activeNodeTarget, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = activeNodeTarget.transportId;
            }
            if ((i & 2) != 0) {
                str2 = activeNodeTarget.nodeId;
            }
            return activeNodeTarget.a(str, str2);
        }

        @NotNull
        public final ActiveNodeTarget a(@NotNull String transportId, @NotNull String nodeId) {
            Intrinsics.checkNotNullParameter(transportId, "transportId");
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            return new ActiveNodeTarget(transportId, nodeId);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getNodeId() {
            return this.nodeId;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTransportId() {
            return this.transportId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActiveNodeTarget)) {
                return false;
            }
            ActiveNodeTarget activeNodeTarget = (ActiveNodeTarget) other;
            return Intrinsics.areEqual(this.transportId, activeNodeTarget.transportId) && Intrinsics.areEqual(this.nodeId, activeNodeTarget.nodeId);
        }

        public int hashCode() {
            return (this.transportId.hashCode() * 31) + this.nodeId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActiveNodeTarget(transportId=" + this.transportId + ", nodeId=" + this.nodeId + ")";
        }
    }

    @Nullable
    public final String a() {
        huc hucVar = yc9.NodeApi;
        String activeNodeId = hucVar.getActiveNodeId();
        if (activeNodeId != null) {
            if (activeNodeId.length() <= 0) {
                activeNodeId = null;
            }
            if (activeNodeId != null) {
                return activeNodeId;
            }
        }
        String currentConnectId = hucVar.getCurrentConnectId();
        if (currentConnectId == null || currentConnectId.length() <= 0) {
            return null;
        }
        return currentConnectId;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActiveNodeTarget b() {
        String str;
        String nodeId;
        String strA = a();
        if (strA == null) {
            return null;
        }
        Node nodeByMac = yc9.NodeApi.getNodeByMac(strA);
        if (nodeByMac == null || (nodeId = nodeByMac.getNodeId()) == null) {
            str = strA;
        } else {
            str = nodeId.length() > 0 ? nodeId : null;
            if (str == null) {
            }
        }
        return new ActiveNodeTarget(strA, str);
    }

    public final void c(int serviceId, int commandId, @NotNull s4c.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.MessageApi.c(serviceId, commandId, listener);
    }

    public final void d(@NotNull huc.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.NodeApi.d(listener);
    }

    public final boolean e(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return f(node.getNodeId(), b());
    }

    public final boolean f(@Nullable String nodeId, @Nullable ActiveNodeTarget target) {
        if (nodeId == null || nodeId.length() == 0 || target == null) {
            return false;
        }
        return Intrinsics.areEqual(nodeId, target.getNodeId()) || Intrinsics.areEqual(nodeId, target.getTransportId());
    }

    public final void g(int serviceId, int commandId, @NotNull s4c.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.MessageApi.e(serviceId, commandId, listener);
    }

    public final void h(@NotNull huc.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.NodeApi.e(listener);
    }

    public final boolean i(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        return yc9.MessageApi.a(mac, event);
    }

    public final void j(@NotNull String mac, @NotNull MessageEvent request, @NotNull a5c callback, long timeoutMs) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        eo2.c(yc9.CallApi, mac, request, callback, null, timeoutMs, 0, 40, null);
    }
}
