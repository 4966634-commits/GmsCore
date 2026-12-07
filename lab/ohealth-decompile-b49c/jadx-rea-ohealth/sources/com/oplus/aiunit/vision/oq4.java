package com.oplus.aiunit.vision;

import android.util.ArraySet;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.oq4;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/oq4;", "Lcom/oplus/aiunit/vision/mq4;", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "reason", "", "e", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;)V", "disconnectNode", "Lcom/oplus/aiunit/vision/up4$b;", "listener", "b", "(Lcom/oplus/aiunit/vision/up4$b;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "f", "()Ljava/lang/String;", "", "c", "()Z", IDeviceEvent.FLAG_MAC, "Lcom/oplus/aiunit/vision/mvc;", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/mvc;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class oq4 implements mq4 {

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/oq4$a;", "Lcom/oplus/aiunit/vision/huc$b;", "Lcom/oplus/aiunit/vision/up4$b;", "listener", "<init>", "(Lcom/oplus/aiunit/vision/oq4;Lcom/oplus/aiunit/vision/up4$b;)V", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/up4$b;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a implements huc.b {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final up4.b listener;
        public final /* synthetic */ oq4 j;

        public a(@NotNull oq4 oq4Var, up4.b listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.j = oq4Var;
            this.listener = listener;
        }

        public static final Unit b(a aVar, Node node, mvc mvcVar) {
            aVar.listener.J(node, mvcVar);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.huc.b
        public void J(@NotNull final Node node, @NotNull final mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            super.J(node, nodeStatus);
            kn4.a("NodeStatus dispatch " + nodeStatus, this.listener, new Function0() { // from class: com.oplus.aiunit.vision.nq4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return oq4.a.b(this.i, node, nodeStatus);
                }
            });
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(a.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.primart.DMWearOsNodeImpl.NodeStatusChangedWrapper");
            return Intrinsics.areEqual(this.listener, ((a) other).listener);
        }

        @Override // com.oplus.aiunit.vision.huc.b
        public void getInterestingStatus(@NotNull ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            this.listener.getInterestingStatus(interests);
        }

        public int hashCode() {
            return this.listener.hashCode();
        }
    }

    @Override // com.oplus.aiunit.vision.mq4
    public void a(@NotNull up4.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.WearOsNodeApi.h(new a(this, listener));
    }

    @Override // com.oplus.aiunit.vision.mq4
    public void b(@NotNull up4.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.WearOsNodeApi.g(new a(this, listener));
    }

    @Override // com.oplus.aiunit.vision.mq4
    public boolean c() {
        return yc9.WearOsNodeApi.f();
    }

    @Override // com.oplus.aiunit.vision.mq4
    @NotNull
    public mvc d(@Nullable String mac) {
        return yc9.WearOsNodeApi.e(mac);
    }

    @Override // com.oplus.aiunit.vision.mq4
    public void disconnectNode(@NotNull Node node, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        yc9.WearOsNodeApi.b(node, reason);
    }

    @Override // com.oplus.aiunit.vision.mq4
    public void e(@NotNull Node node, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        yc9.WearOsNodeApi.a(node, reason);
    }

    @Override // com.oplus.aiunit.vision.mq4
    @Nullable
    public String f() {
        return yc9.WearOsNodeApi.c();
    }
}
