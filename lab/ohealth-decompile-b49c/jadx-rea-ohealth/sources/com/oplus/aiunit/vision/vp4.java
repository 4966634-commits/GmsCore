package com.oplus.aiunit.vision;

import android.util.ArraySet;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.wp4;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\f\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001bJ\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/vp4;", "Lcom/oplus/aiunit/vision/up4;", "Lcom/oplus/aiunit/vision/wp4;", "<init>", "()V", "Lcom/oplus/aiunit/vision/up4$a;", "listener", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/up4$a;)V", "e", "Lcom/oplus/aiunit/vision/up4$b;", "b", "(Lcom/oplus/aiunit/vision/up4$b;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "c", "()Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/tq5;", "role", "Lcom/oplus/aiunit/vision/wp4$a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/aiunit/vision/wp4$a;)V", "g", "Lcom/oplus/aiunit/vision/wp4$b;", "f", "(Lcom/oplus/aiunit/vision/wp4$b;)V", "d", "j", "(Lcom/oplus/aiunit/vision/tq5;)Landroidx/lifecycle/LiveData;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class vp4 implements up4, wp4 {
    public final /* synthetic */ wp4 a = lo4.deviceMultiple.nodeApi;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/vp4$a;", "Lcom/oplus/aiunit/vision/wp4$a;", "Lcom/oplus/aiunit/vision/up4$a;", "listener", "<init>", "(Lcom/oplus/aiunit/vision/up4$a;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;)V", "b", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/up4$a;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements wp4.a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final up4.a listener;

        public a(@NotNull up4.a listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
        }

        @Override // com.oplus.aiunit.vision.wp4.a
        public void a(@NotNull tq5.c role, @NotNull Node node) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(node, "node");
            this.listener.onPeerConnected(node);
        }

        @Override // com.oplus.aiunit.vision.wp4.a
        public void b(@NotNull tq5.c role, @NotNull Node node) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(node, "node");
            this.listener.onPeerDisconnected(node);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(a.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.primart.DMNodeImpl.NodeListenerWrapper");
            return Intrinsics.areEqual(this.listener, ((a) other).listener);
        }

        public int hashCode() {
            return this.listener.hashCode();
        }

        @NotNull
        public String toString() {
            return this.listener.toString();
        }
    }

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/vp4$b;", "Lcom/oplus/aiunit/vision/wp4$b;", "Lcom/oplus/aiunit/vision/up4$b;", "status", "<init>", "(Lcom/oplus/aiunit/vision/up4$b;)V", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "Lcom/oplus/aiunit/vision/tq5;", "getInterestingStatus", "(Landroid/util/ArraySet;)Lcom/oplus/aiunit/vision/tq5;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "", "onNodeStatusChanged", "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/up4$b;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements wp4.b {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final up4.b status;

        public b(@NotNull up4.b status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(b.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.primart.DMNodeImpl.NodeStatusChangedWrapper");
            return Intrinsics.areEqual(this.status, ((b) other).status);
        }

        @Override // com.oplus.aiunit.vision.wp4.b
        @NotNull
        public tq5 getInterestingStatus(@NotNull ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            this.status.getInterestingStatus(interests);
            return tq5.c.b.d;
        }

        public int hashCode() {
            return this.status.hashCode();
        }

        @Override // com.oplus.aiunit.vision.wp4.b
        public void onNodeStatusChanged(@NotNull tq5.c role, @NotNull Node node, @NotNull mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            super.onNodeStatusChanged(role, node, nodeStatus);
            this.status.J(node, nodeStatus);
        }

        @NotNull
        public String toString() {
            return this.status.toString();
        }
    }

    @Override // com.oplus.aiunit.vision.up4
    public void a(@NotNull up4.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        d(new b(listener));
    }

    @Override // com.oplus.aiunit.vision.up4
    public void b(@NotNull up4.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        f(new b(listener));
    }

    @Override // com.oplus.aiunit.vision.up4
    @NotNull
    public LiveData<OobeStatusBean> c() {
        return j(tq5.c.b.d);
    }

    @Override // com.oplus.aiunit.vision.wp4
    public void d(@NotNull wp4.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.d(listener);
    }

    @Override // com.oplus.aiunit.vision.up4
    public void e(@NotNull up4.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        g(tq5.c.b.d, new a(listener));
    }

    @Override // com.oplus.aiunit.vision.wp4
    public void f(@NotNull wp4.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.f(listener);
    }

    @Override // com.oplus.aiunit.vision.wp4
    public void g(@NotNull tq5 role, @NotNull wp4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.g(role, listener);
    }

    @Override // com.oplus.aiunit.vision.up4
    public void h(@NotNull up4.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        i(tq5.c.b.d, new a(listener));
    }

    @Override // com.oplus.aiunit.vision.wp4
    public void i(@NotNull tq5 role, @NotNull wp4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.i(role, listener);
    }

    @Override // com.oplus.aiunit.vision.wp4
    @NotNull
    public LiveData<OobeStatusBean> j(@NotNull tq5 role) {
        Intrinsics.checkNotNullParameter(role, "role");
        return this.a.j(role);
    }
}
