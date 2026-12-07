package com.heytap.health.connect.rawapi;

import com.oplus.aiunit.vision.k13;
import com.oplus.aiunit.vision.qma;
import com.oplus.aiunit.vision.sd7;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/connect/rawapi/OlinkListener;", "Lcom/oplus/wearable/linkservice/sdk/IWearableListener$Stub;", "<init>", "()V", "onMessageReceived", "", "macAddress", "", "messageEvent", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "onPeerConnected", "node", "Lcom/oplus/wearable/linkservice/sdk/Node;", "onPeerDisconnected", "onTransferRequested", "task", "Lcom/oplus/wearable/linkservice/sdk/internal/file/FileTransferTask;", "onTransferProgress", "onTransferComplete", "checkFileInfo", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OlinkListener extends IWearableListener.Stub {

    @NotNull
    public static final OlinkListener INSTANCE = new OlinkListener();

    private OlinkListener() {
    }

    @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
    public void checkFileInfo(@NotNull FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        sd7.a(task);
    }

    @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
    public void onMessageReceived(@NotNull String macAddress, @NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        qma.x(k13.i, macAddress, messageEvent, false, 4, null);
    }

    @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        k13.i.m(node);
    }

    @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        k13.i.n(node);
    }

    @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
    public void onTransferComplete(@NotNull FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        k13.i.E(task);
    }

    @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
    public void onTransferProgress(@NotNull FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        k13.i.G(task);
    }

    @Override // com.oplus.wearable.linkservice.sdk.IWearableListener
    public void onTransferRequested(@NotNull FileTransferTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        k13.i.I(task);
    }
}
