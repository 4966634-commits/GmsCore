package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.call.CallException;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.hxk;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u001d\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u001b\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/zzj;", "", "<init>", "()V", "", "k", "g", "", "nodeIdHint", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/zzj$a;", "exchange", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/zzj$a;)V", "value", "j", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/hxk;", "b", "Lcom/oplus/aiunit/vision/hxk;", "commandClient", "", "c", "Z", "started", "d", "Lcom/oplus/aiunit/vision/zzj$a;", "inFlight", "com/oplus/aiunit/vision/zzj$b", "e", "Lcom/oplus/aiunit/vision/zzj$b;", "nodeListener", "Lcom/oplus/aiunit/vision/n0k;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/n0k;", "state", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastCapabilitySynchronizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastCapabilitySynchronizer.kt\ncom/heytap/sports/cast/watch/protocol/SportCastCapabilitySynchronizer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,300:1\n1#2:301\n*E\n"})
/* loaded from: classes7.dex */
public final class zzj {

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean started;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static InFlight inFlight;

    @NotNull
    public static final zzj a = new zzj();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final hxk commandClient = new hxk();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final b nodeListener = new b();
    public static final int f = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/zzj$a;", "", "Lcom/oplus/aiunit/vision/hxk$a;", TypedValues.AttributesType.S_TARGET, "", "generation", "<init>", "(Lcom/oplus/aiunit/vision/hxk$a;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/hxk$a;", "b", "()Lcom/oplus/aiunit/vision/hxk$a;", "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.zzj$a, reason: from toString */
    public static final /* data */ class InFlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final hxk.ActiveNodeTarget target;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long generation;

        public InFlight(@NotNull hxk.ActiveNodeTarget target, long j) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
            this.generation = j;
        }

        /* renamed from: a, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final hxk.ActiveNodeTarget getTarget() {
            return this.target;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InFlight)) {
                return false;
            }
            InFlight inFlight = (InFlight) other;
            return Intrinsics.areEqual(this.target, inFlight.target) && this.generation == inFlight.generation;
        }

        public int hashCode() {
            return (this.target.hashCode() * 31) + Long.hashCode(this.generation);
        }

        @NotNull
        public String toString() {
            return "InFlight(target=" + this.target + ", generation=" + this.generation + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/zzj$b", "Lcom/oplus/aiunit/vision/huc$a;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements huc.a {
        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerConnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            if (!zzj.commandClient.e(node)) {
                zzj zzjVar = zzj.a;
                String nodeId = node.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
                f2b.o("SportCastCapabilitySync", "[1.1] ignore non-active peer connected: node=" + zzjVar.j(nodeId));
                return;
            }
            zzj zzjVar2 = zzj.a;
            String nodeId2 = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId2, "getNodeId(...)");
            f2b.o("SportCastCapabilitySync", "[1.1] active peer connected: node=" + zzjVar2.j(nodeId2) + ", retry capability sync");
            zzjVar2.l(node.getNodeId());
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerDisconnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            zzj zzjVar = zzj.a;
            n0k n0kVarI = zzjVar.i();
            String nodeId = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            if (n0kVarI.h(nodeId)) {
                synchronized (zzjVar) {
                    zzj.inFlight = null;
                    Unit unit = Unit.INSTANCE;
                }
                n0k n0kVarI2 = zzjVar.i();
                String nodeId2 = node.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId2, "getNodeId(...)");
                n0kVarI2.e(nodeId2);
                String nodeId3 = node.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId3, "getNodeId(...)");
                f2b.o("SportCastCapabilitySync", "clear capability: disconnected node=" + zzjVar.j(nodeId3));
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/zzj$c", "Lcom/oplus/aiunit/vision/a5c;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/connect/rawapi/call/CallException;", "throwable", "b", "(Lcom/heytap/health/connect/rawapi/call/CallException;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements a5c {
        public final /* synthetic */ hxk.ActiveNodeTarget a;
        public final /* synthetic */ InFlight b;

        public c(hxk.ActiveNodeTarget activeNodeTarget, InFlight inFlight) {
            this.a = activeNodeTarget;
            this.b = inFlight;
        }

        @Override // com.oplus.aiunit.vision.a5c
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                try {
                    hxk.ActiveNodeTarget activeNodeTargetB = zzj.commandClient.b();
                    if (Intrinsics.areEqual(mac, this.a.getTransportId())) {
                        int serviceId = response.getServiceId();
                        gth gthVar = gth.a;
                        if (serviceId == gthVar.b() && response.getCommandId() == gthVar.a()) {
                            if (Intrinsics.areEqual(activeNodeTargetB != null ? activeNodeTargetB.getTransportId() : null, this.a.getTransportId())) {
                                yzj yzjVar = yzj.a;
                                byte[] data = response.getData();
                                if (data == null) {
                                    data = new byte[0];
                                }
                                ScreenMirrorSportProto.DeviceCapability deviceCapabilityB = yzjVar.b(data);
                                zzj zzjVar = zzj.a;
                                boolean zC = zzjVar.i().c(this.a.getTransportId(), this.b.getGeneration(), deviceCapabilityB);
                                f2b.o("SportCastCapabilitySync", "[1.1] capability response: node=" + zzjVar.j(this.a.getNodeId()) + ", applied=" + zC + ", supportsCast=" + zzjVar.i().k() + ", model=" + deviceCapabilityB.getInfo().getDeviceModel() + ", software=" + deviceCapabilityB.getInfo().getSoftwearVersion());
                                zzjVar.h(this.b);
                                return;
                            }
                        }
                    }
                    zzj zzjVar2 = zzj.a;
                    zzjVar2.i().g(this.a.getTransportId(), this.b.getGeneration());
                    f2b.v("SportCastCapabilitySync", "[1.1] reject mismatched capability response");
                    zzjVar2.h(this.b);
                } catch (Exception e) {
                    zzj zzjVar3 = zzj.a;
                    zzjVar3.i().g(this.a.getTransportId(), this.b.getGeneration());
                    f2b.g("SportCastCapabilitySync", "[1.1] parse capability response failed: " + e.getMessage());
                    zzjVar3.h(this.b);
                }
            } catch (Throwable th) {
                zzj.a.h(this.b);
                throw th;
            }
        }

        @Override // com.oplus.aiunit.vision.a5c
        public void b(CallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            zzj zzjVar = zzj.a;
            zzjVar.i().g(this.a.getTransportId(), this.b.getGeneration());
            zzjVar.h(this.b);
            f2b.v("SportCastCapabilitySync", "[1.1] capability request failed: " + throwable.getMessage());
        }
    }

    public static /* synthetic */ void m(zzj zzjVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        zzjVar.l(str);
    }

    public final synchronized void g() {
        if (started) {
            m(this, null, 1, null);
        }
    }

    public final synchronized void h(InFlight exchange) {
        if (inFlight == exchange) {
            inFlight = null;
        }
    }

    public final n0k i() {
        return l0k.a.a();
    }

    public final String j(String value) {
        return "***" + StringsKt.takeLast(value, 4);
    }

    public final synchronized void k() {
        if (started) {
            return;
        }
        started = true;
        commandClient.d(nodeListener);
        m(this, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(String nodeIdHint) {
        hxk.ActiveNodeTarget target;
        hxk hxkVar = commandClient;
        hxk.ActiveNodeTarget activeNodeTargetB = hxkVar.b();
        if (activeNodeTargetB == null) {
            f2b.o("SportCastCapabilitySync", "[1.1] skip capability sync: active node target unavailable");
            return;
        }
        String transportId = null;
        if (nodeIdHint == null) {
            nodeIdHint = activeNodeTargetB.getNodeId();
        } else {
            if (nodeIdHint.length() <= 0) {
                nodeIdHint = null;
            }
            if (nodeIdHint == null) {
            }
        }
        hxk.ActiveNodeTarget activeNodeTargetB2 = hxk.ActiveNodeTarget.b(activeNodeTargetB, null, nodeIdHint, 1, null);
        synchronized (this) {
            try {
                InFlight inFlight2 = inFlight;
                if (inFlight2 != null && (target = inFlight2.getTarget()) != null) {
                    transportId = target.getTransportId();
                }
                if (Intrinsics.areEqual(transportId, activeNodeTargetB2.getTransportId())) {
                    a.i().a(activeNodeTargetB2.getTransportId(), inFlight2.getGeneration(), activeNodeTargetB2.getNodeId());
                    return;
                }
                zzj zzjVar = a;
                if (zzjVar.i().i(activeNodeTargetB2.getTransportId(), activeNodeTargetB2.getNodeId())) {
                    return;
                }
                InFlight inFlight3 = new InFlight(activeNodeTargetB2, zzjVar.i().b(activeNodeTargetB2.getTransportId(), activeNodeTargetB2.getNodeId()));
                inFlight = inFlight3;
                yzj yzjVar = yzj.a;
                String strH = ml0.h();
                Intrinsics.checkNotNullExpressionValue(strH, "getVersionName(...)");
                ScreenMirrorSportProto.AppCapability appCapabilityA = yzjVar.a(strH);
                gth gthVar = gth.a;
                MessageEvent messageEvent = new MessageEvent(gthVar.b(), gthVar.a(), appCapabilityA.toByteArray());
                f2b.o("SportCastCapabilitySync", "[1.1] sync capability: node=" + j(activeNodeTargetB2.getNodeId()) + ", appVersion=" + appCapabilityA.getAppVersion());
                hxkVar.j(activeNodeTargetB2.getTransportId(), messageEvent, new c(activeNodeTargetB2, inFlight3), 10000L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
