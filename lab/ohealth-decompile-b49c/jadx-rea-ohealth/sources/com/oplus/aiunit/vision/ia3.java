package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.ArraySet;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.wearable.clock.ClockMsg;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ia3;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "n", "()Z", "Lcom/oplus/aiunit/vision/uz;", "b", "Lkotlin/Lazy;", "f", "()Lcom/oplus/aiunit/vision/uz;", "mAlarmDataController", "Lcom/oplus/aiunit/vision/kf8;", "c", "g", "()Lcom/oplus/aiunit/vision/kf8;", "mGlobalClockDataController", "Lcom/oplus/aiunit/vision/fbn;", "d", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/fbn;", "mThirdWorldClockDataController", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ia3 {

    @NotNull
    public static final ia3 a = new ia3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mAlarmDataController = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fa3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ia3.j();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mGlobalClockDataController = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ga3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ia3.k();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mThirdWorldClockDataController = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ha3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ia3.l();
        }
    });

    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/oplus/aiunit/vision/ia3$a", "Lcom/oplus/aiunit/vision/wp4$b;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "nodeStatus", "", "onNodeStatusChanged", "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "Landroid/util/ArraySet;", "interests", "Lcom/oplus/aiunit/vision/tq5;", "getInterestingStatus", "(Landroid/util/ArraySet;)Lcom/oplus/aiunit/vision/tq5;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements wp4.b {
        public final /* synthetic */ boolean i;

        public a(boolean z) {
            this.i = z;
        }

        @Override // com.oplus.aiunit.vision.wp4.b
        public tq5 getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.a.e);
            return tq5.a.c;
        }

        @Override // com.oplus.aiunit.vision.wp4.b
        public void onNodeStatusChanged(tq5.c role, Node node, mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            if (this.i || ia3.a.n()) {
                o75.c("ClockLinkManager", "[onRealConnect] --> notifyPhoneSendClockVersion");
                ia3.a.g().l(20);
            }
        }
    }

    public static final uz j() {
        return new uz(jf8.a());
    }

    public static final kf8 k() {
        return new kf8(jf8.a());
    }

    public static final fbn l() {
        return new fbn(jf8.a());
    }

    public final uz f() {
        return (uz) mAlarmDataController.getValue();
    }

    public final kf8 g() {
        return (kf8) mGlobalClockDataController.getValue();
    }

    public final fbn h() {
        return (fbn) mThirdWorldClockDataController.getValue();
    }

    public final void i() {
        Context contextA = jf8.a();
        boolean zY = xim.y();
        boolean zC = nf8.c(contextA);
        o75.c("ClockLinkManager", "[init] --> isLinkageRom = " + zY + " isClockVersion7_2 = " + zC);
        boolean z = zY && zC;
        if (z) {
            o75.c("ClockLinkManager", "[init] --> mAlarmDataController finish -> " + f());
        }
        lo4.deviceMultiple.nodeApi.f(new a(z));
    }

    public final void m(@Nullable MessageEvent messageEvent) {
        if (messageEvent == null) {
            o75.b("ClockLinkManager", "[onMessageReceived] --> messageEvent==null");
            return;
        }
        if (messageEvent.getServiceId() != 10) {
            o75.b("ClockLinkManager", "[onMessageReceived] --> some other service data no need to execute");
            return;
        }
        int commandId = messageEvent.getCommandId();
        o75.c("ClockLinkManager", "[onMessageReceived] --> commandId=" + commandId);
        if (9 == commandId || 24 == commandId) {
            f().f();
            return;
        }
        if (10 == commandId || 25 == commandId) {
            f().g();
            return;
        }
        if (17 == commandId) {
            if (n()) {
                h().g(commandId, messageEvent);
                return;
            }
            try {
                g().s(ClockMsg.ClockCityListResponse.parseFrom(messageEvent.getData()));
                return;
            } catch (InvalidProtocolBufferException e) {
                o75.b("ClockLinkManager", "[onMessageReceived] --> " + e.getMessage());
                return;
            }
        }
        if (12 == commandId || 18 == commandId) {
            return;
        }
        if (13 == commandId) {
            if (n()) {
                h().g(commandId, messageEvent);
                return;
            }
            try {
                ClockMsg.ClockCityListResponse.ClockCityInfo from = ClockMsg.ClockCityListResponse.ClockCityInfo.parseFrom(messageEvent.getData());
                if (from == null) {
                    o75.b("ClockLinkManager", "[deleteClock] --> ClockCityInfo is null");
                    return;
                } else {
                    g().h(from);
                    return;
                }
            } catch (Exception e2) {
                o75.b("ClockLinkManager", "[onMessageReceived] --> " + e2.getMessage());
                return;
            }
        }
        if (14 == commandId) {
            if (n()) {
                h().g(commandId, messageEvent);
                return;
            }
            try {
                ClockMsg.ClockCityListResponse.ClockCityInfo from2 = ClockMsg.ClockCityListResponse.ClockCityInfo.parseFrom(messageEvent.getData());
                if (from2 == null) {
                    o75.b("ClockLinkManager", "[addClock] --> ClockCityInfo is null");
                    return;
                } else {
                    g().f(from2);
                    return;
                }
            } catch (Exception e3) {
                o75.b("ClockLinkManager", "[onMessageReceived] --> " + e3.getMessage());
                return;
            }
        }
        if (15 != commandId) {
            if (19 == commandId) {
                g().l(20);
                return;
            } else {
                if (21 == commandId) {
                    g().r();
                    return;
                }
                return;
            }
        }
        if (n()) {
            h().g(commandId, messageEvent);
            return;
        }
        try {
            long time = ClockMsg.ClockCommand.parseFrom(messageEvent.getData()).getTime();
            long jA = pa3.a(jf8.a());
            o75.c("ClockLinkManager", "[onMessageReceived] --> watch time=" + time + " ,phone time=" + jA);
            if (time <= jA) {
                g().r();
            } else {
                g().m();
            }
        } catch (InvalidProtocolBufferException e4) {
            o75.b("ClockLinkManager", "[onMessageReceived] --> " + e4.getMessage());
        }
    }

    public final boolean n() {
        return da3.a(lo4.managerApi.p(tq5.a.c)).W3();
    }
}
