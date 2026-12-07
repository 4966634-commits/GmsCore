package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/ovc;", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "bonded", "<init>", "(Lcom/oplus/wearable/linkservice/sdk/Node;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/wearable/linkservice/sdk/Node;", "c", "()Lcom/oplus/wearable/linkservice/sdk/Node;", "f", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "b", "Z", "()Z", "d", "(Z)V", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "()Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "e", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;)V", "connectDeviceInfo", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ovc {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Node node;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean bonded;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public DMProto$ConnectDeviceInfo connectDeviceInfo;

    public ovc(@NotNull Node node, boolean z) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.node = node;
        this.bonded = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getBonded() {
        return this.bonded;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final DMProto$ConnectDeviceInfo getConnectDeviceInfo() {
        return this.connectDeviceInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Node getNode() {
        return this.node;
    }

    public final void d(boolean z) {
        this.bonded = z;
    }

    public final void e(@Nullable DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        this.connectDeviceInfo = dMProto$ConnectDeviceInfo;
    }

    public final void f(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "<set-?>");
        this.node = node;
    }
}
